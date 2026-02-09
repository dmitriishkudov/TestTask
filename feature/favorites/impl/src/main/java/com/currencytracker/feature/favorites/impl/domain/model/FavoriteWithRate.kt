package com.currencytracker.feature.favorites.impl.domain.model

data class FavoriteWithRate(
    val baseCurrency: String,
    val targetCurrency: String,
    val rate: Double,
)





