package com.currencytracker.feature.currencylist.impl.presentation.ui.content

import androidx.compose.runtime.Composable
import com.currencytracker.feature.currencylist.impl.presentation.model.CurrencyItemUi
import com.currencytracker.feature.currencylist.impl.presentation.viewmodel.CurrencyListUiState

@Composable
internal fun CurrencyListContent(
    state: CurrencyListUiState,
    onFavoriteClick: (CurrencyItemUi) -> Unit,
    onRetry: () -> Unit,
) {
    when {
        state.loading -> CurrencyListLoadingState()
        state.error != null ->
            CurrencyListErrorState(
                error = state.error,
                onRetry = onRetry,
            )
        state.currencies.isEmpty() -> CurrencyListEmptyState()
        else ->
            CurrencyListSuccessState(
                currencies = state.currencies,
                onFavoriteClick = onFavoriteClick,
            )
    }
}





