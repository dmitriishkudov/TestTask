package com.currencytracker.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

private fun lightCurrencyColorScheme(colors: CurrencyColors) =
    lightColorScheme(
        primary = colors.primary,
        secondary = colors.secondary,
        background = colors.backgroundDefault,
        surface = colors.backgroundCard,
        surfaceVariant = colors.backgroundHeader,
        onPrimary = Color.White,
        onSecondary = Color.White,
        onBackground = colors.textDefault,
        onSurface = colors.textDefault,
        onSurfaceVariant = colors.textSecondary,
        outline = colors.outline,
        tertiary = colors.yellow,
        onTertiary = Color.White,
    )

@Composable
fun CurrencyTrackerTheme(content: @Composable () -> Unit) {
    val colors = LocalCurrencyColors.current
    CompositionLocalProvider(
        LocalCurrencyColors provides colors,
        LocalCurrencyTypography provides DefaultCurrencyTypography,
    ) {
        MaterialTheme(
            colorScheme = lightCurrencyColorScheme(colors),
            typography = Typography,
            content = content,
        )
    }
}

object CurrencyTheme {
    val colors: CurrencyColors
        @Composable
        get() = LocalCurrencyColors.current

    val typography: CurrencyTypography
        @Composable
        get() = LocalCurrencyTypography.current
}