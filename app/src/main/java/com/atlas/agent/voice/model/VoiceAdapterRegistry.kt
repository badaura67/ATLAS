package com.atlas.agent.voice.model

import com.atlas.agent.calls.CallRealtimeProvider
import com.atlas.agent.voice.model.adapters.AndroidSystemSttAdapter
import com.atlas.agent.voice.model.adapters.AndroidSystemTtsAdapter
import com.atlas.agent.voice.model.adapters.BailianSttAdapter
import com.atlas.agent.voice.model.adapters.DoubaoSttAdapter
import com.atlas.agent.voice.model.adapters.FunAsrSttAdapter
import com.atlas.agent.voice.model.adapters.GeminiTtsAdapter
import com.atlas.agent.voice.model.adapters.OpenAiRealtimeAdapter
import com.atlas.agent.voice.model.adapters.OpenAiRealtimeSpeechTtsAdapter
import com.atlas.agent.voice.model.adapters.OpenAiSpeechTtsAdapter
import com.atlas.agent.voice.model.adapters.ProviderSttAdapter
import com.atlas.agent.voice.model.adapters.RealtimeAdapter
import com.atlas.agent.voice.model.adapters.SttAdapter
import com.atlas.agent.voice.model.adapters.TtsAdapter
import com.atlas.agent.voice.model.adapters.VendorSttAdapter
import com.atlas.agent.voice.model.adapters.VendorTtsAdapter
import com.atlas.agent.voice.model.adapters.VolcDuplexRealtimeAdapter
import com.atlas.agent.voice.vendors.GeminiLiveRealtimeAdapter

class VoiceAdapterRegistry(
    sttAdapters: List<SttAdapter> = defaultSttAdapters(),
    ttsAdapters: List<TtsAdapter> = listOf(
        OpenAiSpeechTtsAdapter(),
        OpenAiRealtimeSpeechTtsAdapter(),
        GeminiTtsAdapter(),
        AndroidSystemTtsAdapter(),
    ) + VendorTtsAdapter.PROTOCOLS.map(::VendorTtsAdapter),
    realtimeAdapters: List<RealtimeAdapter> = listOf(
        VolcDuplexRealtimeAdapter(),
        OpenAiRealtimeAdapter(),
        GeminiLiveRealtimeAdapter(),
    ),
) {
    private val stt = sttAdapters.associateBy { it.protocol }
    private val tts = ttsAdapters.associateBy { it.protocol }
    private val realtime = realtimeAdapters.associateBy { it.protocol }

    fun stt(model: ResolvedVoiceModel): SttAdapter {
        val binding = model.model.stt ?: throw VoiceModelError.Unsupported(VoiceCapability.STT)
        return stt[binding.protocol] ?: throw VoiceModelError.Unsupported(VoiceCapability.STT, binding.protocol.name)
    }

    fun tts(model: ResolvedVoiceModel): TtsAdapter {
        val binding = model.model.tts ?: throw VoiceModelError.Unsupported(VoiceCapability.TTS)
        return tts[binding.protocol] ?: throw VoiceModelError.Unsupported(VoiceCapability.TTS, binding.protocol.name)
    }

    companion object {
        /**
         * 不依赖设备的识别协议。本机语音包([com.atlas.agent.voice.model.adapters.OnDeviceSttAdapter])
         * 要用 App 的文件目录和共用的模型,由 [VoiceModelEnvironment.get] 另外加上。
         */
        fun defaultSttAdapters(): List<SttAdapter> = listOf(
            AndroidSystemSttAdapter(),
            ProviderSttAdapter(SttProtocol.AudioTranscriptions),
            ProviderSttAdapter(SttProtocol.ChatInputAudio),
            ProviderSttAdapter(SttProtocol.GeminiInline),
            DoubaoSttAdapter(),
            FunAsrSttAdapter(),
            BailianSttAdapter(),
        ) + VendorSttAdapter.PROTOCOLS.map(::VendorSttAdapter)
    }

    /**
     * 一种实时协议的连接实现,不经目录里的模型:旧档案库那条路、以及要自己处理原始连接错误的调用方
     * (应用内语音通话、语音交代任务)按档案上的协议从这里取,不自己挑哪一家的客户端。
     */
    fun realtimeProvider(protocol: RealtimeProtocol): CallRealtimeProvider =
        realtime[protocol]?.provider
            ?: throw VoiceModelError.Unsupported(VoiceCapability.REALTIME, protocol.name)

    fun realtime(model: ResolvedVoiceModel): RealtimeAdapter {
        val binding = model.model.realtime ?: throw VoiceModelError.Unsupported(VoiceCapability.REALTIME)
        return realtime[binding.protocol]
            ?: throw VoiceModelError.Unsupported(VoiceCapability.REALTIME, binding.protocol.name)
    }
}
