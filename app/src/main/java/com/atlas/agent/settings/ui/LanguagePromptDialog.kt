package com.atlas.agent.settings.ui

import com.atlas.agent.i18n.AppLanguage

/**
 * ATLAS runs strictly in English.
 */
internal fun filterLanguages(query: String): List<AppLanguage> {
    val q = query.trim().lowercase()
    val allowed = listOf(AppLanguage.English)
    if (q.isEmpty()) return allowed
    return allowed.filter { l ->
        l.name.lowercase().contains(q) || l.tag.orEmpty().lowercase().contains(q) || "english en-us".contains(q)
    }
}
