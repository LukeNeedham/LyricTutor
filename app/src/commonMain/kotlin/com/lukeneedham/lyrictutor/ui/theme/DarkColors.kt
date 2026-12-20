package com.lukeneedham.lyrictutor.ui.theme

import androidx.compose.ui.graphics.Color

internal val DarkColors = AppThemeValues.Colors(
    background = Color(0xFF0E0D13),
    text = AppThemeValues.Colors.Text(
        primary = Color(0xFFEAE7F0),
        secondary = Color(0xFFA9A5B8),
    ),
    card = AppThemeValues.Colors.Card(
        background = Color(0xFF1A1921),
        text = Color(0xFFEAE7F0),
    ),
    field = Color(0xFF26242F),
    accent = AppThemeValues.Colors.Accent(
        background = Color(0xFFB9AEFF),
        text = Color(0xFF2A1F9E),
        soft = AppThemeValues.Colors.Accent.Soft(
            background = Color(0xFF3A2FA8),
            text = Color(0xFFE4E0FF),
        ),
        secondary = AppThemeValues.Colors.Accent.Secondary(
            background = Color(0xFFE08BD0),
            text = Color(0xFF111111),
            soft = AppThemeValues.Colors.Accent.Secondary.Soft(
                background = Color(0xFF5A2350),
                text = Color(0xFFFBD9F2),
            ),
        ),
    ),
    border = AppThemeValues.Colors.Border(
        subtle = Color(0xFF34313F),
        strong = Color(0xFF8E8E98),
    ),
    status = AppThemeValues.Colors.Status(
        failed = Color(0xFFF2B8B5),
        warning = Color(0xFFE6C34A),
    ),
    gradient = AppThemeValues.Colors.Gradient(
        start = Color(0xFF4B33C9),
        end = Color(0xFFA02E8A),
    ),
)
