package com.kora.agent.frontdesk

import com.kora.agent.MikaApp
import com.kora.agent.core.frontdesk.DeskPersona
import com.kora.agent.core.prompt.PersonaPrompt

/**
 * 前台此刻用的人格,和后台任务取法一样(见 RunPrepStages):设置里选的在用的那一套,对所有对话一样;
 * 没选时是默认的称呼、没有人格层。聊天每一轮、通话每次接通时取一次。
 */
fun deskPersona(app: MikaApp): DeskPersona {
    val persona = app.personas.active()
    val assistant = PersonaPrompt.nickname(persona?.nickname)
    return DeskPersona(assistant, persona?.let { PersonaPrompt.layer(it.name, it.prompt, it.style, assistant) })
}
