package com.currencytracker.feature.currencylist.impl.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.components.Divider
import com.currencytracker.core.ui.theme.LocalCurrencyColors
import com.currencytracker.feature.currencylist.impl.presentation.model.CurrencyItemUi
import com.currencytracker.feature.currencylist.impl.presentation.ui.content.CurrencyListContent
import com.currencytracker.feature.currencylist.impl.presentation.ui.header.CurrencyListHeader
import com.currencytracker.feature.currencylist.impl.presentation.viewmodel.CurrencyListUiState

@Composable
fun CurrencyListScreen(
    state: CurrencyListUiState,
    onCurrencySelected: (String) -> Unit,
    onFilterClick: () -> Unit,
    onFavoriteClick: (CurrencyItemUi) -> Unit,
    onRetry: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = LocalCurrencyColors.current.backgroundDefault,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            CurrencyListHeader(
                title = stringResource(R.string.screen_currencies),
                baseCurrency = state.baseCurrency,
                baseCurrencies = state.baseCurrencies,
                onCurrencySelected = onCurrencySelected,
                onFilterClick = onFilterClick,
            )

            Divider()

            CurrencyListContent(
                state = state,
                onFavoriteClick = onFavoriteClick,
                onRetry = onRetry,
            )
        }
    }
}
