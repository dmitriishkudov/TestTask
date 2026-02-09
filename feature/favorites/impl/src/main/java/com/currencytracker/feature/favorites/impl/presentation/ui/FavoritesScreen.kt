package com.currencytracker.feature.favorites.impl.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.components.Divider
import com.currencytracker.core.ui.theme.CurrencyTheme
import com.currencytracker.feature.favorites.impl.presentation.model.FavoriteItemUi
import com.currencytracker.feature.favorites.impl.presentation.ui.content.FavoritesContent
import com.currencytracker.feature.favorites.impl.presentation.ui.header.FavoritesHeader
import kotlinx.collections.immutable.ImmutableList

@Composable
fun FavoritesScreen(
    favorites: ImmutableList<FavoriteItemUi>,
    error: String?,
    onRemoveFavorite: (FavoriteItemUi) -> Unit,
    onRetry: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = CurrencyTheme.colors.backgroundDefault,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            FavoritesHeader(
                title = stringResource(R.string.screen_favorites),
            )

            Divider()

            FavoritesContent(
                favorites = favorites,
                error = error,
                onRemoveFavorite = onRemoveFavorite,
                onRetry = onRetry,
            )
        }
    }
}





