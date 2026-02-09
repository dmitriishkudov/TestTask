package com.currencytracker.feature.currencylist.impl.presentation.ui.header

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.theme.CurrencyTheme

@Composable
internal fun CurrencyListHeader(
    title: String,
    baseCurrency: String,
    baseCurrencies: List<String>,
    onCurrencySelected: (String) -> Unit,
    onFilterClick: () -> Unit,
) {
    Column(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(CurrencyTheme.colors.backgroundHeader)
                .statusBarsPadding()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp),
    ) {
        CurrencyListTitle(title = title)

        CurrencyListControls(
            baseCurrency = baseCurrency,
            baseCurrencies = baseCurrencies,
            onCurrencySelected = onCurrencySelected,
            onFilterClicked = onFilterClick,
        )
    }
}





