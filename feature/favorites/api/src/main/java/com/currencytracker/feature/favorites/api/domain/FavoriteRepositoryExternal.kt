package com.currencytracker.feature.favorites.api.domain

import kotlinx.coroutines.flow.Flow

interface FavoriteRepositoryExternal {
    suspend fun add(
        baseCurrency: String,
        currency: String,
        rate: Double,
    )

    suspend fun remove(
        baseCurrency: String,
        currency: String,
    )

    fun getForCurrency(baseCurrency: String): Flow<Set<String>>
}





