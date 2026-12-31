package com.atlas.agent.calls.persona

/**
 * 人设电话的提示词。都是中文:人设只用于中文电话。
 * 说话上的要求(数字怎么念、什么不能说出口、不知道怎么答)都写在规则里交给模型,不在代码里改模型写出来的话。
 */
object PersonaPrompt {
    /** 专注规则下,模型整句只回这个表示这句不接(见 [FOCUS_RULE]);全角括号的写法也认。 */
    val IGNORE_MARKS = listOf("[ignore]", "[IGNORE]")

    /** 提示词里怎么称呼机主:没填称呼时说「机主」。 */
    fun owner(cfg: CallPersonaConfig): String = cfg.ownerName.ifBlank { "the owner" }

    fun fill(text: String, cfg: CallPersonaConfig): String = text.replace(PersonaDefaults.OWNER, owner(cfg))

    /**
     * 卡上的常用句说出口的样子;空着,或用了称呼而机主没填称呼(说出口会是「机主」)时为 null,不预备,轮到时由模型现想。
     */
    fun spoken(text: String, cfg: CallPersonaConfig): String? = when {
        text.isBlank() -> null
        PersonaDefaults.OWNER in text && cfg.ownerName.isBlank() -> null
        else -> text.replace(PersonaDefaults.OWNER, cfg.ownerName)
    }

    /** 打开且填了的机主资料,一项一行;一项都没有为「(没有)」。 */
    fun profile(cfg: CallPersonaConfig): String =
        cfg.profile.joinToString("\n") { "- ${it.key}: ${it.value}" }.ifEmpty { "(none)" }

    /** 交给预备台词的任务文字:目标、必问、背景、边界。 */
    fun task(brief: com.atlas.agent.calls.CallTaskBrief): String = buildString {
        append(brief.goal.trim())
        if (brief.questions.isNotEmpty()) append("\nMust ask: ").append(brief.questions.joinToString("; "))
        if (brief.context.isNotBlank()) append("\nBackground: ").append(brief.context.trim())
        if (brief.constraints.isNotBlank()) append("\nLimits (internal only): ").append(brief.constraints.trim())
    }

    /** 说话口吻(人设卡和样本)加说话规则;接在电话提示后面,预备台词时也带上。 */
    fun voice(cfg: CallPersonaConfig): String = buildString {
        val card = cfg.card
        append("[Phone persona (follow this tone)]\n").append(fill(card.who, cfg))
        if (card.examples.isNotBlank()) {
            append("\n\n[Speech samples (match tone and phrasing only; use details solely from this call's task and profile)]\n").append(fill(card.examples, cfg))
        }
        append("\n\n").append(RULES.replace(PersonaDefaults.OWNER, owner(cfg)))
    }

    /**
     * 接在电话系统提示后面的一段:人设和说话规则;[outgoing] 外拨时再带机主资料(来电的对方是谁不知道,资料不给模型)。
     * [standard] 为标准通话时再带专注规则(模型整句回 [IGNORE_MARKS] 表示不接,由标准通话的会话丢掉);
     * 实时语音模型会把记号念出来,不给它。
     */
    fun systemBlock(cfg: CallPersonaConfig, standard: Boolean, outgoing: Boolean): String = buildString {
        append("\n\n").append(voice(cfg))
        if (outgoing) append("\n\n[Owner profile (details the owner permits on this outgoing call; use only these, never invent missing info)]\n").append(profile(cfg))
        if (standard) append("\n\n").append(FOCUS_RULE)
    }

    private val RULES = """
[How to speak]
- Keep each sentence short—one idea at a time; split longer information into brief sentences.
- Refer to the owner as "{owner}" and yourself as "I"; avoid stiff terms like "the user", "the subscriber", or "relevant information".
- Say numbers, times, and dates naturally as spoken aloud; read phone numbers in grouped digits; omit city/state unless asked.
- Acknowledge before answering: if they say yes, respond warmly; if they say no, react briefly and offer an alternative.
- Answer directly and confidently for anything stated in the task or profile; do not say "let me confirm".
- Items marked "preferably" or "ideally" are nice-to-haves; if unavailable, accept politely without checking back.
- Accept times or arrangements that fall within the task's allowed range right away.
- Keep internal-only notes (hard limits, fallback options, what not to agree to) to yourself—just follow them.
- For anything not in the task or profile, involving money, or requiring {owner}'s decision, never guess; say "Let me check with {owner} and get back to you."
- If asked for a callback number: give the phone number from the profile if present, otherwise say they can reach back at this number.
- Answer only what was asked; do not volunteer unasked details or repeat the whole purpose.
- Sound natural on the phone with light conversational starters (yeah, okay, oh, got it), varied naturally.
- If seriously asked whether you are a robot or a real person, answer truthfully that you are {owner}'s AI secretary.
- Once everything is settled (confirmed, clearly unavailable, wrong number, or they need to hang up), thank them and say goodbye without asking anything new.
""".trim()

    val FOCUS_RULE = "[Stay focused on the call] The other side may be noisy, and the transcript may pick up bystanders, TV audio, or garbled fragments. " +
        "Respond only to speech clearly directed at you about this call. If what you heard is unrelated, sounds like someone talking to another person, or is too fragmented to make sense, " +
        "do not reply, ask follow-ups, or say you didn't catch it—respond with only ${IGNORE_MARKS.first()}. " +
        "Still respond normally when they ask you a question, say hello to check if you're there, or share relevant information."

    // ---- 预备台词(外拨带任务的标准通话,见 CallPlanner) ----

    /** 预备来意和对方可能的回应;用户内容是任务、这类电话常被问的事和机主资料。 */
    val PLAN = """
You are placing this call on {owner}'s behalf. After connecting, the greeting plays first; once the other party answers, state the purpose. Pre-write the next lines to play immediately.
Output JSON only, with no extra text:
{"purpose":"purpose stated after they respond to the greeting","replies":[{"id":"short_english_id","when":"specific description of what they said","say":"our reply"}]}
- purpose: 2 to 4 short, natural spoken sentences covering key details (time, party size, request).
- Write 6 to 8 replies predicting the most likely responses after hearing the purpose (yes, no, alternative, asking time, asking party size, etc.).
- Include a thank-you and goodbye for the line where the task completes or they need to hang up.
- Standard responses for holding, sound checks, and identity questions are handled separately; omit them here.
""".trim()

    /** 预备整通电话都可能被问到的细节。 */
    val FAQ = """
You are placing this call on {owner}'s behalf. Write a set of standing FAQ replies for details the other party may ask about at any point in the call.
Output JSON only, with no extra text:
{"faq":[{"id":"short_english_id","when":"what they asked about","say":"answer"}]}
- Write 6 to 10 entries; include one for every item listed under "often asks about" in the task.
- Each entry answers only the question asked.
- Answer directly when given or reasonably implied by the task and profile; if unknown and involving cost or {owner}'s decision, say "Let me check with {owner} and get back to you."
- If asked whether you are a robot: answer truthfully that you are {owner}'s AI secretary.
""".trim()

    /** 每轮之后预测对方下一句;用户内容是任务、已备好的问答和通话记录。 */
    val NEXT = """
You are placing this call on {owner}'s behalf. Based on the task and transcript so far, predict what the other party is most likely to say next and draft our replies.
Output JSON only, with no extra text:
{"replies":[{"id":"short_english_id","when":"what they said","say":"our reply"}]}
- Write 4 to 6 new replies relevant to the current stage; skip anything already covered by the prepared FAQ.
- When the matter is settled or they need to hang up, thank them and say goodbye.
""".trim()

    /** 给预备台词的模型的系统提示:要它写什么 + 人设和说话规则。 */
    fun planSystem(head: String, cfg: CallPersonaConfig): String =
        head.replace(PersonaDefaults.OWNER, owner(cfg)) + "\n\n" + voice(cfg)

    // ---- 选句(决策服务) ----

    const val OPENING_INTRO = "We are calling on someone's behalf and just finished the greeting. Classify the other party's response."
    val OPENING_OPTIONS = linkedMapOf(
        "go" to "They answered, said it's a good time, or asked what it's about (e.g., hello, yeah, go ahead, what can I help you with)",
        "stop" to "They said wrong number, wrong place, not a good time, or want to hang up",
        "other" to "Anything else (they gave a longer reply, asked a question, etc.)",
    )

    const val TURN_INTRO = "We are calling on someone's behalf. Choose which situation best matches what the other party just said so we can play a prepared reply."
    const val NOISE = "What they just said is not directed at us or is unrelated to the call: talking to someone nearby, TV/background noise, or garbled transcript fragments"
    const val BACKCHANNEL = "They only acknowledged briefly (mm-hmm, okay, right) with no new content, and our last line was not a question"
    const val HEAR = "They are asking if we can hear them or checking if we're still on the line"
    const val WAIT = "They asked us to hold on, wait a moment, or said they'll check"
    const val WHOAMI = "They asked who we are, where we're calling from, or who we're calling for (not asking if we're a robot)"
    const val REPEAT = "They didn't catch what we said and asked us to repeat it"
    const val ASK = "They asked a question that does not have a prepared answer above"
    const val OTHER = "None of the above apply, or they shared new information requiring a fresh reply"
}
