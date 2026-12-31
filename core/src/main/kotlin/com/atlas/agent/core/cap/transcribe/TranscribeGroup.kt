package com.atlas.agent.core.cap.transcribe

import com.atlas.agent.core.tool.AgentTool

internal object TranscribeGroup {
    val tools: List<AgentTool> = listOf(AudioTranscribe)
}
