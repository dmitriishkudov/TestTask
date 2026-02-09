package com.currencytracker.feature.currencylist.impl.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.currencytracker.feature.currencylist.impl.presentation.viewmodel.CurrencyListNavigationEffect
import com.currencytracker.feature.currencylist.impl.presentation.viewmodel.CurrencyListViewModel
import com.currencytracker.feature.filter.api.presentation.FilterNavigation

@Composable
fun CurrencyListRoute(
    navController: NavController,
    viewModel: CurrencyListViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.navigationEffect.collect { effect ->
            when (effect) {
                is CurrencyListNavigationEffect.NavigateToFilter -> {
                    navController.navigate(FilterNavigation.ROUTE)
                }
            }
        }
    }

    CurrencyListScreen(
        state = state,
        onCurrencySelected = viewModel::changeBaseCurrency,
        onFilterClick = viewModel::openFilter,
        onFavoriteClick = viewModel::toggleFavorite,
        onRetry = viewModel::fetch,
    )
}






