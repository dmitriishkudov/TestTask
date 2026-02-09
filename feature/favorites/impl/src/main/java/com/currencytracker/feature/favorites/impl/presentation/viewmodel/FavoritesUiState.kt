package com.currencytracker.feature.favorites.impl.presentation.viewmodel

import com.currencytracker.feature.favorites.impl.presentation.model.FavoriteItemUi
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

data class FavoritesUiState(
    val favorites: ImmutableList<FavoriteItemUi> = persistentListOf(),
    val error: String? = null,
) {
    fun favorites(favorites: ImmutableList<FavoriteItemUi>) = copy(favorites = favorites)

    fun error(message: String) = copy(error = message)

    fun noError() = copy(error = null)
}





