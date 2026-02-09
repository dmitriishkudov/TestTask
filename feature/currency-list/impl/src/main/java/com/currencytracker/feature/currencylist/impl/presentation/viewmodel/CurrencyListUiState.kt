package com.currencytracker.feature.currencylist.impl.presentation.viewmodel

import androidx.compose.runtime.Immutable
import com.currencytracker.feature.currencylist.impl.presentation.model.CurrencyItemUi
import com.currencytracker.feature.currencylist.impl.utils.CurrencyDefaults.DEFAULT_BASE_CURRENCIES
import com.currencytracker.feature.currencylist.impl.utils.CurrencyDefaults.DEFAULT_BASE_CURRENCY
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf

@Immutable
data class CurrencyListUiState(
    val loading: Boolean = true,
    val error: String? = null,
    val baseCurrency: String = DEFAULT_BASE_CURRENCY,
    val baseCurrencies: ImmutableList<String> = DEFAULT_BASE_CURRENCIES,
    val currencies: ImmutableList<CurrencyItemUi> = persistentListOf(),
) {
    fun loading() = copy(loading = true)

    fun noLoading() = copy(loading = false)

    fun error(message: String) = copy(error = message)

    fun noError() = copy(error = null)

    fun baseCurrency(baseCurrency: String) = copy(baseCurrency = baseCurrency)

    fun baseCurrencies(baseCurrencies: ImmutableList<String>) = copy(baseCurrencies = baseCurrencies)

    fun currencies(currencies: ImmutableList<CurrencyItemUi>) = copy(currencies = currencies)
}





