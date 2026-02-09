package com.currencytracker.feature.currencylist.impl.data.currencyrate

import com.currencytracker.feature.currencylist.impl.datasource.api.ExchangeRateApi
import com.currencytracker.feature.currencylist.impl.domain.model.Currency
import com.currencytracker.feature.currencylist.impl.domain.repository.CurrencyRateRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

internal class CurrencyRateRepositoryImpl @Inject constructor(
    private val api: ExchangeRateApi,
) : CurrencyRateRepository {

    override fun getRates(baseCurrency: String): Flow<List<Currency>> = flow {
        emit(api.getLatestRates(baseCurrency).rates.map {
            Currency(it.key, it.value) }
        )
    }
}




