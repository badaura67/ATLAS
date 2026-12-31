package com.atlas.agent.calls

import com.atlas.agent.voice.model.CallEngine
import com.atlas.agent.voice.model.FakeVoiceOwnedAccountSource
import com.atlas.agent.voice.model.MemoryVoiceCatalogBackend
import com.atlas.agent.voice.model.RealtimeBinding
import com.atlas.agent.voice.model.RealtimeProtocol
import com.atlas.agent.voice.model.VoiceAccount
import com.atlas.agent.voice.model.VoiceAdapterRegistry
import com.atlas.agent.voice.model.VoiceCapability
import com.atlas.agent.voice.model.VoiceCredentials
import com.atlas.agent.voice.model.VoiceModel
import com.atlas.agent.voice.model.VoiceModelRef
import com.atlas.agent.voice.model.VoiceOwnedAccountSource
import com.atlas.agent.voice.model.VoiceService
import com.atlas.agent.voice.model.VoiceCatalogStore
import com.atlas.agent.voice.model.adapters.OpenAiRealtimeAdapter
import com.atlas.agent.voice.model.adapters.VolcDuplexRealtimeAdapter
import com.atlas.agent.voice.model.voiceTestEnvironment
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Records what a delegate provider received so the unified provider mapping can be pinned. */
private class RecordingRealtimeProvider : CallRealtimeProvider {
    val validated = mutableListOf<CallVoiceProfile>()
    val connected = mutableListOf<Pair<CallVoiceProfile, RealtimeCredentials>>()

    override fun validate(profile: CallVoiceProfile, systemPrompt: String, enablePhoneDtmf: Boolean) {
        validated += profile
    }

    override suspend fun connect(
        profile: CallVoiceProfile,
        credentials: RealtimeCredentials,
        systemPrompt: String,
        enablePhoneDtmf: Boolean,
        languageTag: String?,
        desk: com.atlas.agent.core.frontdesk.DeskPersona?,
    ): CallRealtimeSession {
        connected += profile to credentials
        return FakeSession
    }
}

private object FakeSession : CallRealtimeSession {
    override val events: Flow<RealtimeEvent> = emptyFlow()
    override fun sendPcm16(bytes: ByteArray, byteCount: Int): Boolean = true
    override fun sendGreeting(text: String): Boolean = true
    override fun setMuted(muted: Boolean): Boolean = true
    override fun close() {}
}

class CallRealtimeUnifiedTest {
    private val volcRef = VoiceModelRef("realtime:volc-profile", "volc-model", VoiceCapability.REALTIME)
    private val openAiRef = VoiceModelRef("realtime:openai-profile", "gpt-realtime-test", VoiceCapability.REALTIME)

    private fun controller(recording: RecordingRealtimeProvider): Pair<com.atlas.agent.voice.model.RealtimeSelectionController, RecordingRealtimeProvider> {
        val catalog = VoiceCatalogStore(MemoryVoiceCatalogBackend(), migrated = true)
        catalog.upsertService(VoiceService("realtime:volc-profile", "Volc", VoiceAccount.VoiceOwned("owned-volc")))
        catalog.upsertModel(
            VoiceModel(
                "realtime:volc-profile",
                "volc-model",
                "Volc profile",
                realtime = RealtimeBinding(RealtimeProtocol.VolcDuplex, endpoint = "wss://volc.example/ws", speaker = "speaker_a"),
            ),
        )
        catalog.upsertService(VoiceService("realtime:openai-profile", "OpenAI", VoiceAccount.VoiceOwned("owned-openai")))
        catalog.upsertModel(
            VoiceModel(
                "realtime:openai-profile",
                "gpt-realtime-test",
                "OpenAI profile",
                realtime = RealtimeBinding(RealtimeProtocol.OpenAiRealtime, endpoint = OpenAiCallProtocol.ENDPOINT, speaker = "alloy"),
            ),
        )
        val registry = VoiceAdapterRegistry(
            realtimeAdapters = listOf(
                VolcDuplexRealtimeAdapter(recording),
                OpenAiRealtimeAdapter(recording),
            ),
        )
        val owned = object : VoiceOwnedAccountSource by FakeVoiceOwnedAccountSource() {
            override fun read(secretId: String) = VoiceCredentials(apiKey = "key-$secretId")
        }
        val environment = voiceTestEnvironment(catalog, owned = owned, registry = registry)
        return environment.realtime to recording
    }

    @Test
    fun `volc duplex maps the exact endpoint model and speaker to the delegate`() {
        val (controller, recording) = controller(RecordingRealtimeProvider())
        controller.select(volcRef)

        val provider = controller.provider()
        provider.validate(CallVoiceProfile(), "hello", enablePhoneDtmf = true)

        val seen = recording.validated.single()
        assertEquals(RealtimeProtocol.VolcDuplex, seen.protocol)
        assertEquals("wss://volc.example/ws", seen.endpoint)
        assertEquals("volc-model", seen.model)
        assertEquals("speaker_a", seen.speaker)
    }

    @Test
    fun `openai realtime maps the exact endpoint model and speaker to the delegate`() {
        val (controller, recording) = controller(RecordingRealtimeProvider())
        controller.select(openAiRef)

        val provider = controller.provider()
        provider.validate(CallVoiceProfile(), "hello", enablePhoneDtmf = false)

        val seen = recording.validated.single()
        assertEquals(RealtimeProtocol.OpenAiRealtime, seen.protocol)
        assertEquals(OpenAiCallProtocol.ENDPOINT, seen.endpoint)
        assertEquals("gpt-realtime-test", seen.model)
        assertEquals("alloy", seen.speaker)
    }

    @Test
    fun `multiple profiles keep independent selections`() {
        val (controller, _) = controller(RecordingRealtimeProvider())

        controller.select(volcRef)
        assertEquals(volcRef, controller.current())
        controller.select(openAiRef)
        assertEquals(openAiRef, controller.current())
        controller.select(null)
        assertEquals(null, controller.current())
    }

    @Test
    fun `carrier calls use their own realtime credentials without a shared selection`() = kotlinx.coroutines.test.runTest {
        val (controller, recording) = controller(RecordingRealtimeProvider())
        controller.catalog.setCallStyle(engine = CallEngine.Standard)
        controller.catalog.setPhoneVoice(CallEngine.Realtime, stt = null, tts = null, ttsVoice = "")
        controller.selectForCalls(openAiRef, "verse")
        assertEquals(null, controller.current())

        val credentials = controller.callCredentials()
        controller.callProvider().connect(controller.callProfile(), credentials, "carrier", enablePhoneDtmf = true)

        val (profile, connected) = recording.connected.single()
        assertEquals(openAiRef.modelId, profile.model)
        assertEquals("verse", profile.speaker)
        assertEquals("key-owned-openai", credentials.apiKey)
        assertEquals(credentials.apiKey, connected.apiKey)
    }

    @Test
    fun `carrier credentials take precedence over a different shared account`() = kotlinx.coroutines.test.runTest {
        val (controller, recording) = controller(RecordingRealtimeProvider())
        controller.select(volcRef)
        controller.selectForCalls(openAiRef)

        val credentials = controller.callCredentials()
        controller.callProvider().connect(controller.callProfile(), credentials, "carrier", enablePhoneDtmf = true)

        val (profile, connected) = recording.connected.single()
        assertEquals(openAiRef.modelId, profile.model)
        assertEquals("key-owned-volc", controller.credentials().apiKey)
        assertEquals("key-owned-openai", credentials.apiKey)
        assertEquals(credentials.apiKey, connected.apiKey)
    }

    @Test
    fun `carrier connect and in-app resolution agree on the active profile and credentials`() = kotlinx.coroutines.test.runTest {
        val (controller, recording) = controller(RecordingRealtimeProvider())
        controller.catalog.setCallStyle(engine = CallEngine.Realtime)
        controller.select(volcRef)

        // Carrier entry point (CallRuntime) connects through the catalog-backed provider.
        val credentials = controller.callCredentials()
        controller.callProvider().connect(controller.callProfile(), credentials, "carrier", enablePhoneDtmf = true)

        // In-app entry point (VoiceCallController) resolves profile + credentials through the same
        // controller: activeProfile() -> profile(), activeCredentials() -> credentials(). It keeps
        // RealtimeDialogueClient for the connection, so the shared invariant is that both entry points
        // read identical endpoint/model/speaker and credentials for the active ref.
        val inAppProfile = controller.profile()
        val inAppCredentials = controller.credentials()

        val (carrierProfile, carrierCredentials) = recording.connected.single()
        assertEquals(inAppProfile.protocol, carrierProfile.protocol)
        assertEquals(inAppProfile.endpoint, carrierProfile.endpoint)
        assertEquals(inAppProfile.model, carrierProfile.model)
        assertEquals(inAppProfile.speaker, carrierProfile.speaker)
        assertEquals(inAppCredentials.apiKey, credentials.apiKey)
        assertEquals(inAppCredentials.apiKey, carrierCredentials.apiKey)
        assertEquals(inAppCredentials.appId, carrierCredentials.appId)
        assertEquals(inAppCredentials.accessKey, carrierCredentials.accessKey)
    }

    @Test
    fun `connect resolves credentials from the owned account through the provider`() = kotlinx.coroutines.test.runTest {
        val (controller, recording) = controller(RecordingRealtimeProvider())
        controller.select(volcRef)

        val provider = controller.provider()
        provider.connect(CallVoiceProfile(), RealtimeCredentials(), "hello", enablePhoneDtmf = true)

        val (seenProfile, seenCredentials) = recording.connected.single()
        assertEquals("wss://volc.example/ws", seenProfile.endpoint)
        assertTrue(seenCredentials.valid)
    }
}
