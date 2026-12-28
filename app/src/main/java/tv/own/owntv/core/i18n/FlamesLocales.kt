package tv.own.owntv.core.i18n

import android.util.Log

/**
 * Flames eTV ships Croatian and Serbian (Latin), which the :core catalogue lists but does not offer.
 *
 * Core's [SupportedLocales] is the one list behind the picker, the language count, the stored tag and
 * the script lookup, so the two rows are replaced there instead of in each reader. Serbian moves from
 * `sr` to `sr-Latn`: under plain `sr` Android writes day and month names in Cyrillic.
 *
 * The strings are in `values-hr` and `values-b+sr+Latn`, and `tools/i18n/locales.json` packages them.
 * A core update that translates either language itself makes that row here unnecessary.
 */
object FlamesLocales {

    private val added = listOf(
        SupportedLocale("hr", "hr", "hr", "hr", "Croatian", "Hrvatski", "Latn", false, 1, true, true, 100),
        SupportedLocale("sr", "sr-Latn", "b+sr+Latn", "sr_Latn", "Serbian (Latin)", "Srpski (latinica)", "Latn", false, 1, true, true, 100),
    )

    /** Call before anything reads the stored language. Safe to call twice. */
    fun install() {
        // The catalogue is a fixed-size array list, so rows can be replaced but not added.
        runCatching {
            @Suppress("UNCHECKED_CAST")
            val all = SupportedLocales.all as MutableList<SupportedLocale>
            added.forEach { locale ->
                val index = all.indexOfFirst { it.id == locale.id }
                if (index >= 0) all[index] = locale
            }
        }.onFailure { Log.w("FlamesLocales", "Croatian and Serbian are not available", it) }
    }
}
