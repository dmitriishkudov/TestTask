package com.currencytracker.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val InterFontFamily = FontFamily.SansSerif

@Immutable
data class CurrencyTypography(
    val screenTitle: TextStyle,
    val currencyCode: TextStyle,
    val currencyValue: TextStyle,
    val bodyRegular: TextStyle,
    val filterOption: TextStyle,
    val filterSectionLabel: TextStyle,
    val navBarSelected: TextStyle,
)

val DefaultCurrencyTypography =
    CurrencyTypography(
        screenTitle =
            TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                lineHeight = 28.sp,
                letterSpacing = 0.sp,
            ),
        currencyCode =
            TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.sp,
            ),
        currencyValue =
            TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                letterSpacing = 0.sp,
            ),
        bodyRegular =
            TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.sp,
            ),
        filterOption =
            TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = 16.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.sp,
            ),
        filterSectionLabel =
            TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                lineHeight = 20.sp,
                letterSpacing = 0.sp,
            ),
        navBarSelected =
            TextStyle(
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                letterSpacing = 0.sp,
            ),
    )

val LocalCurrencyTypography = staticCompositionLocalOf { DefaultCurrencyTypography }

val Typography =
    Typography(
        headlineMedium = DefaultCurrencyTypography.screenTitle,
        bodyMedium = DefaultCurrencyTypography.bodyRegular,
        bodyLarge = DefaultCurrencyTypography.currencyValue,
    )
