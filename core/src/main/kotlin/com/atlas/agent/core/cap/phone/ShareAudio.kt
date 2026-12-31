package com.atlas.agent.core.cap.phone

import com.atlas.agent.core.tool.ToolContext
import com.atlas.agent.core.tool.Verb

/** 把一个工作区音频分享给一个 App,只打开分享页,不发出。 */
internal object ShareAudio : ShareFileTool("phone_share_audio", "audio", "audio", "/workspace/out/audio/line.wav") {
    override val verb = Verb.ShareAudio
    override val label = "Share audio to app"
    override fun available(ctx: ToolContext) = ctx.phone.screen.canShareAudio
    override suspend fun share(ctx: ToolContext, packageName: String, path: String, text: String?) =
        ctx.phone.screen.shareAudio(packageName, path, text)
}
