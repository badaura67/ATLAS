package com.atlas.agent.core.cap.video

import com.atlas.agent.core.tool.AgentTool

internal object VideoGroup {
    val tools: List<AgentTool> = listOf(VideoFrames, VideoInfoTool, VideoSave, VideoGenerate)
}
