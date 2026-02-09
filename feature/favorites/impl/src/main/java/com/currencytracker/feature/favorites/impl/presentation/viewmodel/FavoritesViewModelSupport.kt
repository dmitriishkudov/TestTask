package com.currencytracker.feature.favorites.impl.presentation.viewmodel

import com.currencytracker.feature.favorites.impl.domain.model.FavoriteWithRate
import com.currencytracker.feature.favorites.impl.presentation.model.FavoriteItemUi
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

object FavoritesViewModelSupport {
    fun List<FavoriteWithRate>.toUi(): ImmutableList<FavoriteItemUi> {
        return map { favorite ->
            FavoriteItemUi(
                baseCurrency = favorite.baseCurrency,
                targetCurrency = favorite.targetCurrency,
                rate = favorite.rate,
            )
        }.toImmutableList()
    }
}





