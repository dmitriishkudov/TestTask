package com.currencytracker.core.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class CurrencyColors(
    val primary: Color,
    val secondary: Color,
    val lightPrimary: Color,
    val yellow: Color,
    val outline: Color,
    val textDefault: Color,
    val textSecondary: Color,
    val backgroundDefault: Color,
    val backgroundCard: Color,
    val backgroundHeader: Color,
)

val LocalCurrencyColors =
    staticCompositionLocalOf {
        CurrencyColors(
            primary = Color(0xFF0A2FA7),
            secondary = Color(0xFF9DACDC),
            lightPrimary = Color(0xFFDEE4F8),
            yellow = Color(0xFFFFB800),
            outline = Color(0xFFEBEBEB),
            textDefault = Color(0xFF343138),
            textSecondary = Color(0xFF767676),
            backgroundDefault = Color(0xFFFFFFFF),
            backgroundCard = Color(0xFFF0F2F8),
            backgroundHeader = Color(0xFFF6F6F6),
        )
    }
