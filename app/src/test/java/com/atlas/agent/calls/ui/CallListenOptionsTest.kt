package com.atlas.agent.calls.ui

import com.atlas.agent.voice.model.SttBinding
import com.atlas.agent.voice.model.SttProtocol
import com.atlas.agent.voice.model.SttSelection
import com.atlas.agent.voice.model.SttSelectionController
import com.atlas.agent.voice.model.VoiceAccount
import com.atlas.agent.voice.model.VoiceCatalogSnapshot
import com.atlas.agent.voice.model.VoiceModel
import com.atlas.agent.voice.model.VoiceModelRef
import com.atlas.agent.voice.model.VoiceSelections
import com.atlas.agent.voice.model.VoiceService
import com.atlas.agent.voice.ondevice.OnDeviceCatalog
import com.atlas.agent.voice.ui.VoiceSource
import com.atlas.agent.voice.ui.voiceOptions
import com.atlas.agent.voice.model.VoiceCapability
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.After
import org.junit.Test

/** 通话的听写:手机自带识别和逐字生成的慢语音包不出现在通话的选择列表里;一次出整句的语音包可以用。 */
class CallListenOptionsTest {
    @After fun restore() { OnDeviceCatalog.familyOf = { null } }

    private val pack = VoiceModel(OnDeviceCatalog.SERVICE_ID, "sense", "SenseVoice Small", stt = SttBinding(SttProtocol.OnDevice, endpoint = "sense"))
    private val cloud = VoiceModel("stt-doubao", "doubao", "Doubao", stt = SttBinding(SttProtocol.DoubaoStreaming))
    private val snapshot = VoiceCatalogSnapshot(
        services = listOf(
            SttSelectionController.SYSTEM_STT_SERVICE, OnDeviceCatalog.SERVICE,
            VoiceService("stt-doubao", "Doubao", VoiceAccount.VoiceOwned("s")),
        ),
        models = listOf(SttSelectionController.SYSTEM_STT_MODEL, pack, cloud),
    )

    @Test fun callPickersNeverOfferVoicePacks() {
        assertEquals(listOf("doubao"), callListenOptions(snapshot, emptyList()).map { it.ref.modelId })
    }

    @Test fun callPickerKeepsOnlyItsOwnGuessedSelectionWhenOverridingSpeechInput() {
        val shared = VoiceModelRef(cloud.serviceId, "shared", VoiceCapability.STT)
        val own = shared.copy(modelId = "own")
        val catalog = snapshot.copy(
            models = listOf(cloud.copy(id = shared.modelId, guessed = true), cloud.copy(id = own.modelId, guessed = true)),
            selections = VoiceSelections(stt = SttSelection.Model(shared), callStt = own),
        )
        assertEquals(own, callListenOptions(catalog, emptyList()).single().ref)
        assertEquals(shared, voiceOptions(VoiceCapability.STT, catalog, emptyList()).single().ref)
    }

    @Test fun voicePackSelectionIsNotACallListenModel() {
        assertTrue(VoiceSelections(stt = SttSelection.Model(OnDeviceCatalog.ref("sense"))).listenUnusableForCalls())
        assertFalse(VoiceSelections(stt = SttSelection.Model(cloud.let { com.atlas.agent.voice.model.VoiceModelRef(it.serviceId, it.id, VoiceCapability.STT) })).listenUnusableForCalls())
    }

    @Test fun wholeSentenceVoicePackIsACallListenModel() {
        OnDeviceCatalog.familyOf = { if (it == "sense") "sense_voice" else null }
        assertEquals(setOf("doubao", "sense"), callListenOptions(snapshot, emptyList()).map { it.ref.modelId }.toSet())
        assertFalse(VoiceSelections(stt = SttSelection.Model(OnDeviceCatalog.ref("sense"))).listenUnusableForCalls())
    }

    @Test fun voicePacksAreLabelledOnDeviceOffline() {
        val option = voiceOptions(VoiceCapability.STT, snapshot, emptyList()).single { it.ref.serviceId == OnDeviceCatalog.SERVICE_ID }
        assertEquals(VoiceSource.OnDevice, option.source)
    }
}
