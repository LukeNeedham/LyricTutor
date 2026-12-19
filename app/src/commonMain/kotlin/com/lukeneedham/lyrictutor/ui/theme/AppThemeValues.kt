package com.lukeneedham.lyrictutor.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

/**
 * What the theme holds, in groups: the [colors] and the [typefaces]. Read with `AppTheme.current`, so a colour is
 * `AppTheme.current.colors.background` and a typeface `AppTheme.current.typefaces.body`. No text styles: each composable sets its own size.
 */
@Immutable
data class AppThemeValues(
    val colors: Colors,
    val typefaces: Typefaces,
) {
    /**
     * Every colour the app uses, read as `AppTheme.current.colors`. A colour is named for what it is used for, never for a Material slot:
     * add a name when a colour has a new meaning.
     */
    @Immutable
    data class Colors(
        /** The page. */
        val background: Color,
        val textPrimary: Color,
        /** Cards and sheets, one step above the page. */
        val card: Color,
        val onCard: Color,
        /** Fields, chips and quiet buttons, one step above [card]. */
        val field: Color,
        /** Secondary text. */
        val textSecondary: Color,
        val accent: Color,
        val onAccent: Color,
        /** A soft tint of [accent]: the selected word, the form of a word. */
        val accentSoft: Color,
        val onAccentSoft: Color,
        /** The second colour of a song's page (from its album art); the app's own accent elsewhere. */
        val accentSecondary: Color,
        val onAccentSecondary: Color,
        /** A soft tint of [accentSecondary]: the selected word. */
        val accentSecondarySoft: Color,
        val onAccentSecondarySoft: Color,
        /** Hairlines and the borders of fields. */
        val border: Color,
        val borderStrong: Color,
        val failed: Color,
        val warning: Color,
        /** The two ends of the gradient behind the logo and the first card of the home page. */
        val gradientStart: Color,
        val gradientEnd: Color,
    )

    /** Every typeface the app uses, read as `AppTheme.current.typefaces`. A typeface is named for what it is used for, without `font` or `family`. */
    @Immutable
    data class Typefaces(
        /** All text. */
        val body: FontFamily,
    )
}
