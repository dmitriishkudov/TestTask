package com.currencytracker.feature.currencylist.impl.domain.repository

import com.currencytracker.feature.currencylist.impl.domain.model.Currency
import kotlinx.coroutines.flow.Flow

interface CurrencyRateRepository {
    fun getRates(baseCurrency: String): Flow<List<Currency>>
}





