package com.atlas.agent.voice.ui

import com.atlas.agent.settings.Provider
import com.atlas.agent.voice.model.ProviderVoiceOffers
import com.atlas.agent.voice.model.RealtimeProtocol
import com.atlas.agent.voice.model.SttProtocol
import com.atlas.agent.voice.model.SttSelection
import com.atlas.agent.voice.model.SttSelectionController
import com.atlas.agent.voice.model.TtsProtocol
import com.atlas.agent.voice.model.TtsSelectionController
import com.atlas.agent.voice.model.VoiceAccount
import com.atlas.agent.voice.model.VoiceCapability
import com.atlas.agent.voice.model.VoiceCatalogSnapshot
import com.atlas.agent.voice.model.VoiceModel
import com.atlas.agent.voice.model.VoiceModelRef
import com.atlas.agent.voice.model.VoiceVerification
import com.atlas.agent.voice.ondevice.OnDeviceCatalog
import com.atlas.agent.settings.ui.models.use

/** What users care about when picking a voice model; never a protocol name. */
enum class VoiceTrait { Live, AfterSpeech, Free, StreamingRead, WholeRead, Interruptible, PhoneOnly }

/** Where a choice comes from, shown under its name. */
sealed interface VoiceSource {
    data object Device : VoiceSource
    /** 本机离线语音包:列表里标「本机 · 离线」。 */
    data object OnDevice : VoiceSource
    data class ChatAccount(val name: String) : VoiceSource
    data class Service(val name: String) : VoiceSource
}

/**
 * One row on a voice use page. [ref] is the catalog reference; for a chat-account offer that is not in the catalog
 * yet, [provider] and [offer] are set and picking it adopts the offer first.
 */
data class VoiceOption(
    val ref: VoiceModelRef,
    val model: VoiceModel,
    val source: VoiceSource,
    val traits: List<VoiceTrait>,
    val verified: Boolean,
    val provider: Provider? = null,
    val offer: VoiceModel? = null,
)

/** Keep guessed models visible only where they are already selected, including the displayed fallback chain. */
fun voiceOptions(
    capability: VoiceCapability, snapshot: VoiceCatalogSnapshot, providers: List<Provider>,
    selectionOverride: VoiceModelRef? = null, fallbacks: List<VoiceModelRef> = emptyList(),
): List<VoiceOption> {
    val selected = selectionOverride ?: when (capability) {
        VoiceCapability.STT -> (snapshot.selections.stt as? SttSelection.Model)?.ref
        VoiceCapability.TTS -> snapshot.selections.tts
        VoiceCapability.REALTIME -> snapshot.selections.realtime
    }
    val byProvider = providers.associateBy { it.id }
    val catalog = snapshot.models.filter { it.supports(capability) }.mapNotNull { model ->
        val ref = VoiceModelRef(model.serviceId, model.id, capability)
        if (model.guessed && ref != selected && ref !in fallbacks) return@mapNotNull null
        val service = snapshot.services.firstOrNull { it.id == model.serviceId } ?: return@mapNotNull null
        val source = when (val account = service.account) {
            is VoiceAccount.ExistingProvider -> VoiceSource.ChatAccount(byProvider[account.providerId]?.name ?: service.name)
            else -> when {
                ref == SttSelectionController.SYSTEM_STT_REF || ref == TtsSelectionController.SYSTEM_TTS_REF -> VoiceSource.Device
                OnDeviceCatalog.isOnDevice(ref) -> VoiceSource.OnDevice
                else -> VoiceSource.Service(service.name)
            }
        }
        val verified = snapshot.verifications.any { it.ref == ref && it.scope.isEmpty() && it.status == VoiceVerification.Verified }
        VoiceOption(ref, model, source, model.traits(capability), verified)
    }
    val offered = providers.flatMap { provider ->
        ProviderVoiceOffers.offers(provider).filter { offer ->
            offer.supports(capability) && catalog.none { it.ref.serviceId == offer.serviceId && it.ref.modelId == offer.id }
        }.map { offer ->
            VoiceOption(
                VoiceModelRef(offer.serviceId, offer.id, capability), offer, VoiceSource.ChatAccount(provider.name),
                offer.traits(capability), verified = false, provider = provider, offer = offer,
            )
        }
    }
    return (catalog + offered).sortedBy { if (it.source == VoiceSource.Device) 0 else 1 }
}

private fun VoiceModel.supports(capability: VoiceCapability) = capability in capabilities

internal fun VoiceModel.traits(capability: VoiceCapability): List<VoiceTrait> = when (capability) {
    VoiceCapability.STT -> when (stt?.protocol) {
        SttProtocol.AndroidSystem -> listOf(VoiceTrait.Live, VoiceTrait.Free)
        SttProtocol.DoubaoStreaming, SttProtocol.FunAsrStreaming, SttProtocol.BailianStreaming -> listOf(VoiceTrait.Live)
        SttProtocol.AudioTranscriptions, SttProtocol.ChatInputAudio, SttProtocol.GeminiInline,
        SttProtocol.ElevenLabsUpload, SttProtocol.DeepgramUpload, SttProtocol.AzureShortAudio,
        SttProtocol.TencentSentence, SttProtocol.XfyunDictation, SttProtocol.BailianQwenAsr,
        -> listOf(VoiceTrait.AfterSpeech)
        // 本机语音包:松手后整段转写,不花钱(列表里标「本机 · 离线」,见 [VoiceSource.OnDevice])
        SttProtocol.OnDevice -> listOf(VoiceTrait.AfterSpeech, VoiceTrait.Free)
        null -> emptyList()
    }
    VoiceCapability.TTS -> when (tts?.protocol) {
        TtsProtocol.AndroidSystem -> listOf(VoiceTrait.Free)
        TtsProtocol.OpenAiSpeech, TtsProtocol.OpenAiRealtimeSpeech -> listOf(VoiceTrait.StreamingRead)
        TtsProtocol.GeminiTts -> listOf(VoiceTrait.WholeRead)
        null -> emptyList()
        else -> listOf(VoiceTrait.WholeRead)
    }
    VoiceCapability.REALTIME -> when (realtime?.protocol) {
        RealtimeProtocol.VolcDuplex, RealtimeProtocol.OpenAiRealtime, RealtimeProtocol.GeminiLive -> listOf(VoiceTrait.Interruptible)
        null -> emptyList()
    }
}
