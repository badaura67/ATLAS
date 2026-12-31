package com.kora.agent.voice.model.adapters

import android.content.Context
import com.kora.agent.core.model.TtsCapabilities
import com.kora.agent.core.model.TtsModel
import com.kora.agent.i18n.AppLanguage
import com.kora.agent.voice.AndroidSystemTtsEngine
import com.kora.agent.voice.SystemTtsEngine
import com.kora.agent.voice.SystemTtsModel
import com.kora.agent.voice.model.ResolvedVoiceModel
import com.kora.agent.voice.model.TtsProtocol
import com.kora.agent.voice.model.VoiceCapability
import com.kora.agent.voice.model.VoiceModelError
import java.io.File

/**
 * 内置 Android 系统 TTS:一次合成一个完整 WAV,非流式,能力声明不交给云端或第二套播放路径。
 * 用哪个引擎看绑定里的 [com.kora.agent.voice.model.TtsBinding.engine](空 = 手机默认引擎)。
 */
class AndroidSystemTtsAdapter(
    private val engineFactory: (context: Context, enginePackage: String?) -> SystemTtsEngine =
        { context, enginePackage -> AndroidSystemTtsEngine(context, enginePackage) },
) : TtsAdapter {
    override val protocol = TtsProtocol.AndroidSystem

    override fun create(context: Context, model: ResolvedVoiceModel, capabilities: TtsCapabilities): TtsModel {
        val binding = model.model.tts ?: throw VoiceModelError.Unsupported(VoiceCapability.TTS)
        if (binding.protocol != protocol) throw VoiceModelError.Unsupported(VoiceCapability.TTS, binding.protocol.name)
        val app = context.applicationContext
        val engine = binding.engine.trim().ifEmpty { null }
        return SystemTtsModel(
            context = app,
            engineFactory = { engineFactory(it, engine) },
            resolvedLanguage = { AppLanguage.resolved(app) },
            outputDir = { File(app.cacheDir, "voice") },
            maxChars = capabilities.maxChars,
        )
    }
}
