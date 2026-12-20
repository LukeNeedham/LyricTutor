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
        val text: Text,
        val card: Card,
        /** Fields, chips and quiet buttons, one step above [card]. */
        val field: Color,
        val accent: Accent,
        val border: Border,
        val status: Status,
        val gradient: Gradient,
    ) {
        @Immutable
        data class Border(
            /** Hairlines and the borders of fields. */
            val subtle: Color,
            val strong: Color,
        )

        @Immutable
        data class Gradient(
            /** The two ends of the gradient behind the logo and the first card of the home page. */
            val start: Color,
            val end: Color,
        )

        @Immutable
        data class Text(
            val primary: Color,
            /** Secondary text. */
            val secondary: Color,
        )

        @Immutable
        data class Card(
            /** Cards and sheets, one step above the page. */
            val background: Color,
            val text: Color,
        )

        @Immutable
        data class Accent(
            val background: Color,
            val text: Color,
            val soft: Soft,
            val secondary: Secondary,
        ) {
            @Immutable
            data class Soft(
                /** A soft tint of [accent]: the selected word, the form of a word. */
                val background: Color,
                val text: Color,
            )

            @Immutable
            data class Secondary(
                /** The second colour of a song's page (from its album art); the app's own accent elsewhere. */
                val background: Color,
                val text: Color,
                val soft: Soft,
            ) {
                @Immutable
                data class Soft(
                    /** A soft tint of [accentSecondary]: the selected word. */
                    val background: Color,
                    val text: Color,
                )
            }
        }

        @Immutable
        data class Status(
            val failed: Color,
            val warning: Color,
        )
    }

    /** Every typeface the app uses, read as `AppTheme.current.typefaces`. A typeface is named for what it is used for, without `font` or `family`. */
    @Immutable
    data class Typefaces(
        /** All text. */
        val body: FontFamily,
    )
}
