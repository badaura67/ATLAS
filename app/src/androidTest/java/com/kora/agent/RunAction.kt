package com.kora.agent

import com.kora.agent.core.action.ActionExecutor
import com.kora.agent.core.action.ActionRecorder
import com.kora.agent.core.action.Origin
import com.kora.agent.core.action.execution
import com.kora.agent.core.safety.guard.OperationGuards
import com.kora.agent.core.model.Part
import com.kora.agent.core.run.record.RunSink
import com.kora.agent.core.tool.ToolDispatcher
import com.kora.agent.core.tool.ToolExecution

/** 设备测试里直接做一个工具调用:和产品一样经执行入口(不配确认关卡,不等锁屏)。 */
suspend fun ToolDispatcher.runAction(call: Part.ToolCall): ToolExecution =
    ActionExecutor(this, OperationGuards(), null, gate = {}, recorder = ActionRecorder(RunSink.NONE)).run(call, Origin.Model(0)).execution()
