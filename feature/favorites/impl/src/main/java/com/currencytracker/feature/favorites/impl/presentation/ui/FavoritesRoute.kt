package com.currencytracker.feature.favorites.impl.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.currencytracker.feature.favorites.impl.presentation.viewmodel.FavoritesViewModel

@Composable
fun FavoritesRoute(viewModel: FavoritesViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()

    FavoritesScreen(
        favorites = state.favorites,
        error = state.error,
        onRemoveFavorite = { favoriteItem ->
            viewModel.removeFavorite(favoriteItem.baseCurrency, favoriteItem.targetCurrency)
        },
        onRetry = viewModel::retry,
    )
}






