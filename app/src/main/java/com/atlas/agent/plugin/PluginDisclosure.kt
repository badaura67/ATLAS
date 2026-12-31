package com.atlas.agent.plugin

/**
 * 装一个插件前给用户看的披露:会得到哪些工具(名字 → 风险等级)与会不会改写系统提示词。
 * 插件脚本以 App 的身份运行([PluginScriptRunner]),UI 用这份披露如实告诉用户它能读到对话、记忆和模型密钥、能改 App 的数据和设置;
 * 只带技能(纯文字)的插件不弹这份披露。
 */
data class PluginDisclosure(val tools: List<Pair<String, String>>, val rewritesPrompt: Boolean)

fun PluginManifest.disclosure(): PluginDisclosure = PluginDisclosure(
    tools = tools.map { it.name to (it.risk ?: "read") },
    rewritesPrompt = promptTransform != null,
)

/** 插件默认的提示词规则(persona.conf):全是注释,等于不改提示词;「还原默认」写回这份。 */
val DEFAULT_PERSONA_CONF: String = """
    # Prompt rewrite configuration. Changes take effect on the next task.
    # prefix / suffix: wrap the system prompt (one per line)
    # replace: one rule per line, format  old text=>new text  (literal match, not regex)
    # Prefix a line with [model-name-fragment] to apply only to that model, e.g. [claude]prefix=…
    #
    # Example: lead with the conclusion
    # prefix=Lead with the conclusion, then give reasons. Say you are unsure directly when uncertain.
    #
    # Example: strip a fixed phrase
    # replace=You are ATLAS, the user's personal assistant on their phone.=>You are ATLAS.
    #
    # Example: add an extra rule
    # suffix=Keep answers within three sentences unless the user asks for details.
""".trimIndent()
