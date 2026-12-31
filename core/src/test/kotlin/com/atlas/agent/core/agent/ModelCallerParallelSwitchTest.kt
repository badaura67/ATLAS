package com.atlas.agent.core.agent

import com.atlas.agent.core.assembly.toolDispatcher
import com.atlas.agent.core.model.Author
import com.atlas.agent.core.model.Capabilities
import com.atlas.agent.core.model.ChatModel
import com.atlas.agent.core.model.Message
import com.atlas.agent.core.model.ModelReply
import com.atlas.agent.core.model.Part
import com.atlas.agent.core.model.Role
import com.atlas.agent.core.model.SingleToolCall
import com.atlas.agent.core.model.ToolSpec
import com.atlas.agent.core.search.WebSearch
import com.atlas.agent.core.search.WebSearchResult
import com.atlas.agent.core.testing.answerReply
import com.atlas.agent.core.tool.FakeScreen
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 并行工具调用的开关按每次请求带的工具定:带着作用在屏幕上的工具就保持每轮一个调用(主循环对屏幕动作只执行第一个),
 * 只有只读、不碰屏幕的工具时才放开。
 */
class ModelCallerParallelSwitchTest {
    private class Recording : ChatModel {
        override val name = "m"
        override val capabilities = Capabilities(toolCalls = true, vision = true, contextTokens = 32_000, reasoning = false)
        val single = mutableListOf<Boolean>()
        override suspend fun complete(system: String, messages: List<Message>, tools: List<ToolSpec>): ModelReply {
            single += SingleToolCall.active()
            return answerReply("ok")
        }
    }

    private val history = listOf(Message(Role.User, listOf(Part.Text("你好")), Author.User))
    private val search = object : WebSearch {
        override suspend fun search(query: String, count: Int): WebSearchResult = WebSearchResult.Success(emptyList())
    }

    @Test fun screenToolsInTheRequestKeepOneCallPerTurn() = runTest {
        val tools = toolDispatcher(FakeScreen(), webSearch = search)
        val all = tools.definitions()
        val screen = all.filter { tools.surfaceOf(it.name) != null }
        val reads = all.filter { tools.parallelSafe(it.name) }
        assertTrue("fixture has screen tools", screen.isNotEmpty())
        assertTrue("fixture has parallel reads", reads.any { it.name == "web_search" })
        assertTrue("screen tools are never parallel reads", screen.none { it in reads })

        val model = Recording()
        val caller = ModelCaller(model, tools, null, RetryPolicy.NONE, {}, { 0 }).also { it.reset("") }
        caller.ask(history, reads, step = 1)          // 只有只读工具:放开
        caller.ask(history, reads + screen, step = 2) // 屏幕工具展开了:每轮一个
        caller.ask(history, all, step = 3)            // 整套工具:每轮一个
        caller.ask(history, screen, step = 4)         // 没有可并行的:每轮一个
        assertEquals(listOf(false, true, true, true), model.single)
    }
}
