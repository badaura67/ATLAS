package com.atlas.agent.core.cap.phone

import com.atlas.agent.core.prompt.Prompts
import com.atlas.agent.core.tool.Args
import com.atlas.agent.core.tool.Entry
import com.atlas.agent.core.tool.Risk
import com.atlas.agent.core.tool.ToolContext
import com.atlas.agent.core.tool.ToolDef
import com.atlas.agent.core.tool.ToolExecution
import com.atlas.agent.core.tool.Verb
import com.atlas.agent.core.screen.uistate.action
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

/**
 * 接手用户屏上正开着的 App:整个任务挪到 Agent 的屏,停在用户那一页接着做;挪不动时退回在 Agent 的屏上照常打开同一个 App。
 */
internal object TakeUserApp : PhoneTool {
    override val verb = Verb.TakeUserApp
    override val label = "Take over app from your screen"
    override val risk = Risk.Write
    override val entry = Entry.Opens
    override val showsScreenAfter = true
    override val logged = true
    override val def = ToolDef("phone_take_user_app", Prompts.tool("phone_take_user_app"), emptyMap(), emptyList())

    /** 要接的 App 事先不知道,不先切换屏。 */
    override fun aimAt(o: JsonObject): String? = null

    override suspend fun execute(a: Args, ctx: ToolContext): ToolExecution {
        ctx.refusedPay = null
        val r = ctx.action(ctx.phone.screen.takeUserApp())
        if (r.content["ok"] == JsonPrimitive(true)) ctx.appOpened = true
        return r
    }
}

/** 把 Agent 屏上正在用的 App 挪到用户屏的最上面,交还给用户。 */
internal object PresentToUser : PhoneTool {
    override val verb = Verb.PresentToUser
    override val label = "Return app to your screen"
    override val risk = Risk.Write
    override val logged = true
    override val def = ToolDef("phone_present_to_user", Prompts.tool("phone_present_to_user"), emptyMap(), emptyList())

    override fun aimAt(o: JsonObject): String? = null

    override suspend fun execute(a: Args, ctx: ToolContext): ToolExecution = ctx.action(ctx.phone.screen.presentToUser())
}
