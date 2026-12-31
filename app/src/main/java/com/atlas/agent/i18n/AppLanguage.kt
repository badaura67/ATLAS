package com.atlas.agent.i18n

import android.app.Activity
import android.app.LocaleManager
import android.content.Context
import android.content.ContextWrapper
import android.content.res.Configuration
import android.content.res.Resources
import android.os.Build
import android.os.LocaleList
import java.util.Locale

/**
 * ATLAS is English-only: UI resources, agent defaults, and voice/speech tags
 * always resolve to English regardless of the device system locale.
 */
enum class AppLanguage(val tag: String?, val speechTag: String?) {
    System(null, null),
    SimplifiedChinese("zh-Hans", "zh-CN"),
    TraditionalChinese("zh-Hant", "zh-TW"),
    Uyghur("ug", "ug-CN"),
    UyghurLatin("ug-Latn", "ug-CN"),
    Arabic("ar", "ar-MA"),
    Persian("fa", "fa-IR"),
    English("en", "en-US"),
    Japanese("ja", "ja-JP"),
    Korean("ko", "ko-KR"),
    Spanish("es", "es-ES"),
    Portuguese("pt", "pt-BR"),
    Russian("ru", "ru-RU"),
    Indonesian("id", "id-ID"),
    Turkish("tr", "tr-TR"),
    Vietnamese("vi", "vi-VN");

    /** Language code without script or region. */
    val language: String? get() = tag?.let { Locale.forLanguageTag(it).language.let(::modernCode) }

    companion object {
        private const val ENGLISH_TAG = "en"
        private val ENGLISH_LOCALE: Locale = Locale.US
        private val ENGLISH_LOCALES: LocaleList = LocaleList.forLanguageTags(ENGLISH_TAG)

        @Volatile
        private var cached: Resources? = null

        private val systemManaged get() = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU

        fun current(context: Context): AppLanguage = English

        fun resolved(context: Context): AppLanguage = English

        fun spokenTag(language: AppLanguage, system: Locale = ENGLISH_LOCALE): String = English.tag!!

        fun fromTag(tag: String?): AppLanguage = English

        internal fun fromTag(tag: String?, likelyScript: (String) -> String): AppLanguage = English

        internal fun modernCode(language: String): String = when (language) {
            "in" -> "id"
            "iw" -> "he"
            "ji" -> "yi"
            else -> language
        }

        fun set(context: Context, language: AppLanguage) {
            if (systemManaged) {
                context.getSystemService(LocaleManager::class.java).applicationLocales = ENGLISH_LOCALES
                return
            }
            cached = null
            applyDefaultLocale(context)
            context.activity()?.recreate()
        }

        fun restoreTag(context: Context, tag: String?) {
            if (systemManaged) {
                context.getSystemService(LocaleManager::class.java).applicationLocales = ENGLISH_LOCALES
                return
            }
            cached = null
        }

        fun applyDefaultLocale(context: Context) {
            Locale.setDefault(ENGLISH_LOCALE)
        }

        fun wrap(base: Context): Context {
            val config = Configuration(base.resources.configuration).apply { setLocales(ENGLISH_LOCALES) }
            return base.createConfigurationContext(config)
        }

        fun resources(app: Context): Resources {
            cached?.let { return it }
            val config = Configuration(app.resources.configuration).apply { setLocales(ENGLISH_LOCALES) }
            val r = app.createConfigurationContext(config).resources
            cached = r
            return r
        }

        private fun Context.activity(): Activity? {
            var c: Context? = this
            while (c is ContextWrapper) {
                if (c is Activity) return c
                c = c.baseContext
            }
            return null
        }
    }
}
