package com.currencytracker.feature.favorites.impl.presentation.model

import androidx.compose.runtime.Immutable

@Immutable
data class FavoriteItemUi(
    val baseCurrency: String,
    val targetCurrency: String,
    val rate: Double,
)





