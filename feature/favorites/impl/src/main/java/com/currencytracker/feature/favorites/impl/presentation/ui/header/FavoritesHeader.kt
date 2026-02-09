package com.currencytracker.feature.favorites.impl.presentation.ui.header

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.theme.CurrencyTheme

@Composable
internal fun FavoritesHeader(title: String) {
    Text(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(CurrencyTheme.colors.backgroundHeader)
                .statusBarsPadding()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 12.dp),
        text = title,
        style = CurrencyTheme.typography.screenTitle,
        color = CurrencyTheme.colors.textDefault,
    )
}





