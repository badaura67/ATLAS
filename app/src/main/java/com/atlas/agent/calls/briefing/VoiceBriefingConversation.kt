package com.atlas.agent.calls.briefing

import com.atlas.agent.calls.CallMsg
import com.atlas.agent.calls.CallText
import com.atlas.agent.calls.CallTextError

import com.atlas.agent.calls.CallPolicy
import com.atlas.agent.calls.CallTaskBrief
import com.atlas.agent.calls.RealtimeEvent

/** Control is recognized only from a complete current owner turn, never model text. */
internal object VoiceBriefingAuthorization {
    const val PHRASE = "I'm done, make the call"
    private val zhPattern = Regex("我说完了[，,、\\s]*你去打[。.!！]?")
    // 语音识别常在两句之间打句号(I'm done. Make the call.),和中文一样只放过两句之间的空白和标点。
    private val enPattern = Regex("(?i)(?:i['’]?m|i am)?\\s*done[,.!;\\s]+make the call[.!]?")
    fun matches(event: RealtimeEvent.UserTranscript): Boolean {
        if (!event.isFinal || !event.isCompleteFinal || !event.isCurrentTurn) return false
        // Ignore only ordinary whitespace and punctuation separating these two exact clauses.
        // Quotes, extra words, negation, conditional statements and quoted examples all fail closed.
        val text = event.text.trim()
        return text.matches(zhPattern) || text.matches(enPattern)
    }
}

internal class VoiceBriefingConversation(initialBrief: CallTaskBrief?) {
    private val initial = initialBrief?.validatedSnapshot()
    private val turns = mutableListOf<String>()
    private var terminal = false

    val ownerTranscript: String get() = turns.joinToString("\n")

    /** A null return means keep listening. A snapshot can be returned at most once. */
    fun accept(event: RealtimeEvent.UserTranscript): CallTaskBrief? {
        if (terminal || !event.isFinal) return null
        if (!event.isCompleteFinal) throw VoiceBriefingFailure(CallMsg.BRIEF_NOT_FULLY_RECOGNIZED())
        // The shared provider event deliberately has no turn identity/sequence. Never reorder
        // a late correction by arrival time, or silently lose it by discarding it.
        if (!event.isCurrentTurn) throw VoiceBriefingFailure(CallMsg.BRIEF_ORDER_CHANGED())
        if (VoiceBriefingAuthorization.matches(event)) {
            if (event.hasUnresolvedPriorTurn) {
                throw VoiceBriefingFailure(CallMsg.BRIEF_EARLIER_INCOMPLETE())
            }
            val brief = snapshot()
            terminal = true
            return brief
        }
        // The provider normally emits one final per item. Consecutive repeated finals add no
        // instruction and cannot consume the task capacity twice.
        if (event.text.isNotBlank() && event.text.trim() != turns.lastOrNull()) turns.add(event.text.trim())
        if (ownerTranscript.length > CallTaskBrief.MAX_CONTEXT_CHARS) {
            throw VoiceBriefingFailure(CallMsg.BRIEF_TOO_LONG())
        }
        return null
    }

    fun cancel() { terminal = true }

    private fun snapshot(): CallTaskBrief {
        if (turns.isEmpty()) return initial ?: throw VoiceBriefingFailure(CallMsg.BRIEF_NOTHING_HEARD())
        val original = initial?.let {
            buildString {
                append("Previous briefing:\nGoal: ").append(it.goal)
                if (it.questions.isNotEmpty()) append("\nMust ask:\n").append(it.questions.joinToString("\n"))
                if (it.context.isNotEmpty()) append("\nBackground: ").append(it.context)
                if (it.constraints.isNotEmpty()) append("\nConstraints: ").append(it.constraints)
                append("\nAdditional spoken instructions (later statements override conflicts):\n")
            }
        }.orEmpty()
        val full = original + ownerTranscript
        if (full.length > CallTaskBrief.MAX_CONTEXT_CHARS) {
            throw VoiceBriefingFailure(CallMsg.BRIEF_TOO_LONG())
        }
        // Keep every owner instruction verbatim, including corrections and boundaries. Model
        // clarifications never enter the task as if they were owner-confirmed facts.
        return CallTaskBrief(goal = "Handle this phone call task according to the owner's full spoken briefing", context = full).validatedSnapshot()
    }

    companion object {
        const val PROMPT = "You are phone assistant ATLAS. Right now you are only taking a pre-call briefing from the phone owner; no call has been dialed yet. " +
            "Concisely ask about the call goal, required questions, background, and things you must not commit to; ask only one truly missing question at a time. " +
            "Owner corrections override earlier statements. Label any suggestion clearly as a suggestion, and never present guesses as facts. " +
            "The owner may speak across multiple turns, pause and continue, or revise their briefing; pauses, empty recognition, understanding the task, or your own summary do not end the briefing. " +
            "Keep listening until the owner explicitly authorizes dialing; never say the briefing is finished, urge them to wrap up, or decide they are done. " +
            "Never claim you already dialed or completed anything, and perform no call control. Only saying \"I'm done, make the call\" on its own authorizes dialing; " +
            "never say it for them or accept substitute confirmation phrases. Start by saying: Please tell me what you'd like this call to accomplish. I'm listening."
        const val GREETING = "Please tell me what you'd like this call to accomplish. I'm listening."

        /** 交代对话的提示:中文界面用原中文提示;其他语言给模型英文提示,并让它用该语言说话。[greeting] 是应用播的开场白。 */
        fun promptFor(languageTag: String?, greeting: String = GREETING): String {
            if (CallPolicy.isChineseLanguage(languageTag)) return PROMPT
            val lang = java.util.Locale.forLanguageTag(languageTag!!).getDisplayLanguage(java.util.Locale.ENGLISH).ifBlank { "English" }
            return "You are phone assistant ATLAS. Right now you are only taking a pre-call briefing from the phone owner; no call has been dialed yet. " +
                "Speak concisely in $lang. Ask only one truly missing question at a time about goal, must-ask questions, context, or constraints. " +
                "Owner corrections override earlier statements. Never claim you already dialed or completed anything. " +
                "Wait until the owner says \"I'm done, make the call\" on its own to authorize dialing; never say it for them or suggest shortcuts. " +
                "Start by saying: $greeting"
        }

        /** 主人已经填好的交代,附在提示后只作本通上下文;语言同 [promptFor]。 */
        fun briefContext(brief: CallTaskBrief, languageTag: String?): String =
            if (CallPolicy.isChineseLanguage(languageTag)) {
                "\nThe owner has already filled in this briefing; use it only as context for this conversation:\nGoal: ${brief.goal}\n" +
                    "Must ask: ${brief.questions.joinToString("; ")}\nBackground: ${brief.context}\nConstraints: ${brief.constraints}"
            } else {
                "\nThe owner has already filled in this briefing; use it only as context for this conversation:\nGoal: ${brief.goal}\n" +
                    "Must ask: ${brief.questions.joinToString("; ")}\nBackground: ${brief.context}\nConstraints: ${brief.constraints}"
            }
    }
}

internal class VoiceBriefingFailure(val safeMessage: CallText) : Exception(safeMessage.model), CallTextError {
    override val text: CallText get() = safeMessage
}
