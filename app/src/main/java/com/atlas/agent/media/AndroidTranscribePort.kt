package com.atlas.agent.media

import android.content.Context
import com.atlas.agent.cap.sandbox.SandboxDirs
import com.atlas.agent.cap.sandbox.WorkspaceKey
import com.atlas.agent.core.cap.transcribe.TranscribeError
import com.atlas.agent.core.cap.transcribe.TranscribePort
import com.atlas.agent.core.cap.transcribe.Transcript
import com.atlas.agent.core.model.ClientHeaders
import com.atlas.agent.core.model.ModelSession
import com.atlas.agent.core.workspace.SandboxPaths
import com.atlas.agent.settings.ProviderStore
import com.atlas.agent.voice.SpeechEngineSpec
import com.atlas.agent.voice.Transcriber
import com.atlas.agent.voice.model.ResolvedAccount
import com.atlas.agent.voice.model.ResolvedVoiceModel
import com.atlas.agent.voice.model.SttSelectionController
import com.atlas.agent.voice.model.VoiceModelEnvironment
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * 转写能力的手机实现:从工作区经文件闸门读音频。
 * 只使用目录里当前批量 STT 的显式协议;系统识别和流式 ASR 仍不接文件。
 */
class AndroidTranscribePort(
    private val context: Context,
    private val conversationId: String,
    private val stt: SttSelectionController = VoiceModelEnvironment.get(context).stt,
    private val readFile: (suspend (String) -> ByteArray)? = null,
    private val resolveWorkspace: (String) -> WorkspaceKey = WorkspaceKey::Conversation,
) : TranscribePort {
    private val dirs by lazy { SandboxDirs(context) }
    private val workspace: File by lazy { dirs.workspace(resolveWorkspace(conversationId)) }

    override suspend fun transcribe(path: String, language: String?): Transcript {
        val batch = stt.batchModel()
            ?: throw TranscribeError.Unsupported("the selected STT model cannot transcribe files; choose a batch speech model")
        val bytes = readFile?.invoke(path) ?: readAudio(path)
        return transcribe(batch, bytes, path, language)
    }

    private suspend fun transcribe(
        model: ResolvedVoiceModel,
        bytes: ByteArray,
        path: String,
        language: String?,
    ): Transcript {
        val spec = stt.spec(model) as? SpeechEngineSpec.Provider
            ?: throw TranscribeError.Unsupported("the selected STT model cannot transcribe files")
        val headers = (model.account as? ResolvedAccount.ExistingProvider)?.headers
            ?: ClientHeaders.of("Mika", spec.provider.sessionHeader, ModelSession.fresh())
        val transcriber = Transcriber(ProviderStore.modelHttp, headers)
        // 借用服务商密钥池的:池里这把被拒(429/401/403)就记账换下一把,每把最多一次;
        // 只发池里的一把,不把逗号/换行连起来的整串当成一把发出去
        val text = stt.accounts.withPooledKey(model) { keyed ->
            transcriber.transcribe(
                spec.provider,
                keyed.account.credentials.apiKey.ifBlank { null },
                model.model.id,
                spec.method,
                bytes,
                language,
                mimeOf(path.substringAfterLast('.', "")),
                path.substringAfterLast('/'),
            )
        }
        return Transcript(text, language)
    }

    private suspend fun readAudio(path: String): ByteArray {
        val rel = relative(path) ?: throw TranscribeError.Unsupported("the path must be under ${SandboxPaths.WORKSPACE}")
        return dirs.tree.shared {
            withContext(Dispatchers.IO) {
                dirs.gate.openRead(workspace, rel).use { g ->
                    if (g.size > MAX_AUDIO_BYTES) throw TranscribeError.TooLarge(g.size)
                    g.read(0, g.size.toInt())
                }
            }
        }
    }

    private fun relative(path: String): String? {
        val prefix = SandboxPaths.WORKSPACE + "/"
        val p = path.trim()
        if (!p.startsWith(prefix)) return null
        val rel = p.removePrefix(prefix)
        if (rel.isEmpty() || rel.split('/').any { it.isEmpty() || it == "." || it == ".." }) return null
        return rel
    }

    private fun mimeOf(ext: String): String {
        val e = ext.lowercase()
        return when (e) {
            "m4a", "mp4" -> "audio/mp4"
            "mp3" -> "audio/mpeg"
            "ogg" -> "audio/ogg"
            "opus" -> "audio/opus"
            "amr" -> "audio/amr"
            "aac" -> "audio/aac"
            "flac" -> "audio/flac"
            "webm" -> "audio/webm"
            "wav" -> "audio/wav"
            else -> Mimes.ofExtension(e)?.takeIf { it.startsWith("audio/") } ?: "audio/wav"
        }
    }

    private companion object {
        const val MAX_AUDIO_BYTES = 25L * 1024 * 1024
    }
}
