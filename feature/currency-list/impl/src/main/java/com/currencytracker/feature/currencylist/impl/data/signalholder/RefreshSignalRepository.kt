package com.currencytracker.feature.currencylist.impl.data.signalholder

import kotlinx.coroutines.flow.Flow

interface RefreshSignalRepository {
    fun getRefreshSignals(): Flow<String>

    suspend fun refresh(baseCurrency: String)
}




