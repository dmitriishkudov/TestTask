package com.currencytracker.feature.favorites.impl.presentation.ui.content

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import com.currencytracker.feature.favorites.impl.presentation.model.FavoriteItemUi
import com.currencytracker.feature.favorites.impl.presentation.ui.state.FavoritesEmptyState
import com.currencytracker.feature.favorites.impl.presentation.ui.state.FavoritesErrorState
import com.currencytracker.feature.favorites.impl.presentation.ui.state.FavoritesListState
import kotlinx.collections.immutable.ImmutableList

@Composable
internal fun ColumnScope.FavoritesContent(
    favorites: ImmutableList<FavoriteItemUi>,
    error: String?,
    onRemoveFavorite: (FavoriteItemUi) -> Unit,
    onRetry: () -> Unit,
) {
    when {
        error != null ->
            FavoritesErrorState(
                error = error,
                onRetry = onRetry,
            )
        favorites.isEmpty() -> FavoritesEmptyState()
        else ->
            FavoritesListState(
                favorites = favorites,
                onRemoveFavorite = onRemoveFavorite,
            )
    }
}





