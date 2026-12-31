package com.kora.agent.core.cap.transcribe

import com.kora.agent.core.tool.AgentTool

internal object TranscribeGroup {
    val tools: List<AgentTool> = listOf(AudioTranscribe)
}
