package com.currencytracker.feature.currencylist.impl.presentation.model

import androidx.compose.runtime.Immutable
import com.currencytracker.feature.currencylist.impl.domain.model.Currency

@Immutable
data class CurrencyItemUi(
    val currency: Currency,
    val isFavorite: Boolean,
)





