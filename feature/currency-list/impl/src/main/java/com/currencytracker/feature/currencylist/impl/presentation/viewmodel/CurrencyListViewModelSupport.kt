package com.currencytracker.feature.currencylist.impl.presentation.viewmodel

import com.currencytracker.feature.currencylist.impl.domain.model.CurrencyWithFavorite
import com.currencytracker.feature.currencylist.impl.presentation.model.CurrencyItemUi
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList

internal object CurrencyListViewModelSupport {
    fun List<CurrencyWithFavorite>.toUi(): ImmutableList<CurrencyItemUi> {
        return map { domainModel ->
            CurrencyItemUi(
                currency = domainModel.currency,
                isFavorite = domainModel.isFavorite,
            )
        }.toImmutableList()
    }
}





