package com.atlas.agent.core.cap.phone

import com.atlas.agent.core.tool.ToolContext
import com.atlas.agent.core.tool.Verb

/** 把工作区视频分享给一个 App,只打开分享页,不发出。 */
internal object ShareVideo : ShareFileTool("phone_share_video", "video", "video", "/workspace/out/video/clip.mp4") {
    override val verb = Verb.ShareVideo
    override val label = "Share video to app"
    override fun available(ctx: ToolContext) = ctx.phone.screen.canShareVideo
    override suspend fun share(ctx: ToolContext, packageName: String, path: String, text: String?) =
        ctx.phone.screen.shareVideo(packageName, path, text)
}
