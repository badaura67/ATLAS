package com.atlas.agent.core.tool

import com.atlas.agent.core.assembly.toolDispatcher
import com.atlas.agent.core.calls.PhoneCallPort
import com.atlas.agent.core.calls.PhoneCallTask
import com.atlas.agent.core.cap.audio.AudioPort
import com.atlas.agent.core.cap.image.ImagePort
import com.atlas.agent.core.cap.image.SavedImage
import com.atlas.agent.core.cap.image.StoredImage
import com.atlas.agent.core.cap.sandbox.FakeSandbox
import com.atlas.agent.core.cap.transcribe.TranscribePort
import com.atlas.agent.core.cap.transcribe.Transcript
import com.atlas.agent.core.cap.web.FakeWebPort
import com.atlas.agent.core.model.GeneratedImage
import com.atlas.agent.core.model.ImageCapabilities
import com.atlas.agent.core.model.ImageReference
import com.atlas.agent.core.model.ImageRequest
import com.atlas.agent.core.model.ImageResponse
import com.atlas.agent.core.model.SavedAudio
import com.atlas.agent.core.model.StoredAudio
import com.atlas.agent.core.model.TtsCapabilities
import com.atlas.agent.core.model.TtsRequest
import com.atlas.agent.core.model.TtsResponse
import kotlinx.serialization.json.JsonObject

/** 每个能力都给了端口的工具分发器(端口不真做事,读类调用碰到会报错):要看全部工具、全部组的测试用。 */
internal fun allCapabilitiesDispatcher() = toolDispatcher(FakeScreen(), web = FakeWebPort(), sandbox = FakeSandbox(), workspace = { "w" }, audio = NoAudioPort, audioSaveEnabled = true, audioSpeakTool = true, transcribe = NoTranscribePort,
            image = NoImagePort, imageSaveEnabled = true, video = NoVideoPort, videoGeneration = NoVideoGeneration, root = object : com.atlas.agent.core.cap.root.RootPort {
            override suspend fun run(command: String, timeoutMs: Long) = com.atlas.agent.core.cap.root.RootRun.Unavailable
        }, deviceFiles = object : com.atlas.agent.core.cap.devicefiles.DeviceFilesPort {
            override suspend fun search(query: com.atlas.agent.core.workspace.DeviceFileSearchQuery): com.atlas.agent.core.workspace.DeviceFileSearchResult = error("read call reached device files")
            override suspend fun list(path: String?, cursor: String?, limit: Int): com.atlas.agent.core.workspace.DeviceFilePage = error("read call reached device files")
            override suspend fun importFile(path: String, workspace: String): com.atlas.agent.core.workspace.DeviceFileImport = error("read call reached device files")
        }, phoneCalls = object : PhoneCallPort {
            override suspend fun state() = JsonObject(emptyMap())
            override suspend fun dial(number: String, simId: String?, task: PhoneCallTask?, ownerConversationId: String?) = JsonObject(emptyMap())
            override suspend fun answer(callId: String) = JsonObject(emptyMap())
            override suspend fun hangup(callId: String) = JsonObject(emptyMap())
            override suspend fun takeover() = JsonObject(emptyMap())
        }, phoneData = object : com.atlas.agent.core.cap.phonedata.PhoneDataPort {
            override suspend fun read(kind: String, args: JsonObject): JsonObject = error("read call reached phone data")
            override suspend fun write(kind: String, args: JsonObject): JsonObject = error("read call reached phone data")
            override suspend fun sendSms(to: String, text: String, sim: String?): JsonObject = error("read call reached phone data")
        }, mediaImporter = com.atlas.agent.core.cap.phonedata.MediaImporter { _, _ -> error("read call reached media import") }, channelOwner = object : com.atlas.agent.core.cap.channel.ChannelOwnerPort {
            override fun channels() = emptyList<String>()
            override suspend fun send(text: String, channel: String?) = com.atlas.agent.core.cap.channel.ChannelOwnerResult(com.atlas.agent.core.cap.channel.ChannelOwnerResult.Status.Unavailable)
        }, miniapps = NoMiniApps, skydive = object : com.atlas.agent.core.cap.phone.skydive.SkydivePort {
            override val http = okhttp3.OkHttpClient()
            override suspend fun credentials(fresh: Boolean): com.atlas.agent.core.cap.phone.skydive.SkydiveCredentials = error("read call reached skydive")
            override suspend fun open(): com.atlas.agent.core.cap.phone.skydive.SkydiveLink = error("read call reached skydive")
        })

private object NoVideoPort : com.atlas.agent.core.cap.video.VideoPort {
        override suspend fun info(path: String) = com.atlas.agent.core.cap.video.VideoInfo(path, null, 0, 0, "video/mp4", 0, false)
        override suspend fun frames(path: String, count: Int) = emptyList<com.atlas.agent.core.cap.video.VideoFrame>()
        override suspend fun saveToMovies(path: String, name: String?) = com.atlas.agent.core.cap.video.SavedVideo("Movies/Mika/x.mp4", "content://x", 0)
    }

private object NoVideoGeneration : com.atlas.agent.core.cap.video.VideoGenerationPort {
        override val modelName = "test-video"
        override val capabilities = com.atlas.agent.core.model.VideoCapabilities()
        override suspend fun generate(
            request: com.atlas.agent.core.cap.video.VideoGenerationRequest,
            onStage: suspend (com.atlas.agent.core.model.VideoJobStage) -> Unit,
        ) =
            com.atlas.agent.core.cap.video.VideoTake("/workspace/out/video/x.mp4", null, 0, 0, null)
    }

private object NoTranscribePort : TranscribePort {
        override suspend fun transcribe(path: String, language: String?) = Transcript("")
    }

private object NoAudioPort : AudioPort {
        override val modelName = "test-voice"
        override val capabilities = TtsCapabilities(maxChars = 100, formats = setOf("wav"))
        override suspend fun synthesize(request: TtsRequest) = TtsResponse(ByteArray(0), "audio/wav")
        override suspend fun store(response: TtsResponse, nameHint: String?, text: String) = StoredAudio("/workspace/out/audio/x.wav", 0, "audio/wav")
        override suspend fun saveToMusic(path: String, name: String?) = SavedAudio("Music/Mika/x.wav", "content://x", 0)
        override suspend fun speak(request: TtsRequest) {}
    }

private object NoMiniApps : com.atlas.agent.core.miniapp.MiniAppPort {
        override fun list(): List<com.atlas.agent.core.miniapp.IndexApp> = error("read call reached mini apps")
        override fun card(id: String): String? = error("read call reached mini apps")
        override fun file(id: String, path: String): String? = error("read call reached mini apps")
        override fun query(id: String, action: String?, sql: String?, params: JsonObject, forModel: Boolean): com.atlas.agent.core.miniapp.ActionResult =
            error("read call reached mini apps")
        override suspend fun run(id: String, action: String, params: JsonObject, source: String, allowAsk: Boolean, page: com.atlas.agent.core.miniapp.PageCaller?): com.atlas.agent.core.miniapp.ActionResult =
            error("read call reached mini apps")
        override fun undo(id: String, batch: Long, source: String): com.atlas.agent.core.miniapp.ActionResult = error("read call reached mini apps")
        override fun batchOf(id: String, table: String, row: Long): Long? = error("read call reached mini apps")
        override suspend fun save(req: com.atlas.agent.core.miniapp.SaveRequest): com.atlas.agent.core.miniapp.SaveOutcome = error("read call reached mini apps")
        override fun boundTo(conversationId: String): String? = null
        override fun signals(id: String, signals: Set<String>) {}
    }

private object NoImagePort : ImagePort {
        override val modelName = "test-image"
        override val capabilities = ImageCapabilities(supportsEdit = true, maxReferences = 1, maxCount = 1)
        override suspend fun generate(request: ImageRequest) = ImageResponse(emptyList())
        override suspend fun readReference(path: String) = ImageReference(ByteArray(0), "image/png")
        override suspend fun store(image: GeneratedImage, nameHint: String?, prompt: String) = StoredImage("/workspace/out/images/x.png", 0, 0, 0)
        override suspend fun saveToGallery(path: String, name: String?) = SavedImage("Pictures/Mika/x.png", "content://x", 0)
    }
