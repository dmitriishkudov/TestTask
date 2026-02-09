package com.currencytracker.feature.currencylist.impl.utils

import kotlinx.collections.immutable.persistentListOf

object CurrencyDefaults {
    const val DEFAULT_BASE_CURRENCY = "USD"
    val DEFAULT_BASE_CURRENCIES = persistentListOf("USD", "EUR", "JPY")
}





