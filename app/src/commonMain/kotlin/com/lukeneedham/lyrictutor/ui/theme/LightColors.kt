package com.lukeneedham.lyrictutor.ui.theme

import androidx.compose.ui.graphics.Color

internal val LightColors = AppThemeValues.Colors(
    background = Color(0xFFF6F5FB),
    text = AppThemeValues.Colors.Text(
        primary = Color(0xFF17161C),
        secondary = Color(0xFF625F70),
    ),
    card = AppThemeValues.Colors.Card(
        background = Color(0xFFFFFFFF),
        text = Color(0xFF17161C),
    ),
    field = Color(0xFFECEAF6),
    accent = AppThemeValues.Colors.Accent(
        background = Color(0xFF5546E0),
        text = Color(0xFFFFFFFF),
        soft = AppThemeValues.Colors.Accent.Soft(
            background = Color(0xFFE4E0FF),
            text = Color(0xFF2A1F9E),
        ),
        secondary = AppThemeValues.Colors.Accent.Secondary(
            background = Color(0xFFC13FA6),
            text = Color.White,
            soft = AppThemeValues.Colors.Accent.Secondary.Soft(
                background = Color(0xFFF8DCF0),
                text = Color(0xFF5A1E4C),
            ),
        ),
    ),
    border = AppThemeValues.Colors.Border(
        subtle = Color(0xFFDDDAE8),
        strong = Color(0xFF8A8A94),
    ),
    status = AppThemeValues.Colors.Status(
        failed = Color(0xFFB3261E),
        warning = Color(0xFF8D6E00),
    ),
    gradient = AppThemeValues.Colors.Gradient(
        start = Color(0xFF5B3FE8),
        end = Color(0xFFC13FA6),
    ),
)
