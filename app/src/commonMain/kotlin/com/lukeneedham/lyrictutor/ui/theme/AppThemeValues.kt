package com.lukeneedham.lyrictutor.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily

/** Every colour and typeface the app uses. Read them with `AppTheme.current`. No text styles: each composable sets its own size. */
@Immutable
data class AppThemeValues(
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
    val fontFamily: FontFamily,
)

internal val LightAppThemeValues = AppThemeValues(
    background = Color(0xFFF6F5FB),
    textPrimary = Color(0xFF17161C),
    card = Color(0xFFFFFFFF),
    onCard = Color(0xFF17161C),
    field = Color(0xFFECEAF6),
    textSecondary = Color(0xFF625F70),
    accent = Color(0xFF5546E0),
    onAccent = Color(0xFFFFFFFF),
    accentSoft = Color(0xFFE4E0FF),
    onAccentSoft = Color(0xFF2A1F9E),
    accentSecondary = Color(0xFFC13FA6),
    onAccentSecondary = Color.White,
    accentSecondarySoft = Color(0xFFF8DCF0),
    onAccentSecondarySoft = Color(0xFF5A1E4C),
    border = Color(0xFFDDDAE8),
    borderStrong = Color(0xFF8A8A94),
    failed = Color(0xFFB3261E),
    warning = Color(0xFF8D6E00),
    gradientStart = Color(0xFF5B3FE8),
    gradientEnd = Color(0xFFC13FA6),
    fontFamily = FontFamily.Default,
)

internal val DarkAppThemeValues = AppThemeValues(
    background = Color(0xFF0E0D13),
    textPrimary = Color(0xFFEAE7F0),
    card = Color(0xFF1A1921),
    onCard = Color(0xFFEAE7F0),
    field = Color(0xFF26242F),
    textSecondary = Color(0xFFA9A5B8),
    accent = Color(0xFFB9AEFF),
    onAccent = Color(0xFF2A1F9E),
    accentSoft = Color(0xFF3A2FA8),
    onAccentSoft = Color(0xFFE4E0FF),
    accentSecondary = Color(0xFFE08BD0),
    onAccentSecondary = Color(0xFF111111),
    accentSecondarySoft = Color(0xFF5A2350),
    onAccentSecondarySoft = Color(0xFFFBD9F2),
    border = Color(0xFF34313F),
    borderStrong = Color(0xFF8E8E98),
    failed = Color(0xFFF2B8B5),
    warning = Color(0xFFE6C34A),
    gradientStart = Color(0xFF4B33C9),
    gradientEnd = Color(0xFFA02E8A),
    fontFamily = FontFamily.Default,
)
