package com.currencytracker.feature.favorites.impl.presentation.ui.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.currencytracker.feature.favorites.impl.presentation.model.FavoriteItemUi
import com.currencytracker.feature.favorites.impl.presentation.ui.item.FavoriteItem
import kotlinx.collections.immutable.ImmutableList

@Composable
internal fun ColumnScope.FavoritesListState(
    favorites: ImmutableList<FavoriteItemUi>,
    onRemoveFavorite: (FavoriteItemUi) -> Unit,
) {
    LazyColumn(
        modifier =
            Modifier
                .weight(1f),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(favorites, key = { "${it.baseCurrency}/${it.targetCurrency}" }) { favoriteItem ->
            FavoriteItem(
                favoriteItem = favoriteItem,
                onRemove = {
                    onRemoveFavorite(favoriteItem)
                },
            )
        }
    }
}





