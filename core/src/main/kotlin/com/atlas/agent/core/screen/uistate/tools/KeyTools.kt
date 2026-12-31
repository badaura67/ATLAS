package com.atlas.agent.core.screen.uistate.tools

import com.atlas.agent.core.screen.uistate.ScreenFamily
import com.atlas.agent.core.safety.gate.GateTarget
import com.atlas.agent.core.tool.ArgError
import com.atlas.agent.core.tool.Args
import com.atlas.agent.core.screen.uistate.PressKeys
import com.atlas.agent.core.tool.Risk
import com.atlas.agent.core.tool.ToolContext
import com.atlas.agent.core.tool.ToolDef
import com.atlas.agent.core.tool.ToolExecution
import com.atlas.agent.core.tool.Verb
import com.atlas.agent.core.tool.argStr
import com.atlas.agent.core.tool.str
import kotlinx.serialization.json.JsonObject
import com.atlas.agent.core.screen.uistate.action
import com.atlas.agent.core.screen.uistate.screen

internal class Back(f: ScreenFamily) : ScreenTool(f, "back") {
    override val verb = Verb.Back
    override val batchable = true
    override val routable = f.routable
    override val label = "Press back"
    override val risk = Risk.Write
    override val showsScreenAfter = true
    override val reportsEffect = true
    override val logged = true
    override val def by lazy { ToolDef(name, describe()) }

    override suspend fun execute(a: Args, ctx: ToolContext) = ctx.action(ctx.screen.back())
}

/** 按键(回车、确认键可能是提交,要按目标判不可逆)。 */
internal class PressKey(f: ScreenFamily) : ScreenTool(f, "press_key") {
    override val verb = Verb.PressKey
    override val batchable = true
    override val routable = f.routable
    override val label = "Press key"
    override val risk = Risk.External
    override val gateTarget = GateTarget.Key
    override val showsScreenAfter = true
    override val reportsEffect = true
    override val logged = true
    override val def by lazy { ToolDef(name, describe(),
        mapOf("key" to str("One of the allowed KEYCODE_* names, or its numeric keycode string.")), listOf("key")) }

    override suspend fun execute(a: Args, ctx: ToolContext): ToolExecution {
        val k = a.str("key")!!.trim()
        val code = PressKeys.resolve(k)
            ?: throw ArgError("key", "key '$k' is not allowed; allowed keys: ${keyNames(family)}")
        family.keys?.let { if (code !in it) throw ArgError("key", family.keysHint ?: "key '$k' is not allowed here") }
        return ctx.action(ctx.screen.pressKey(code))
    }

    override fun logTarget(o: JsonObject, r: ToolExecution, ctx: ToolContext) = o.argStr("key")
}
