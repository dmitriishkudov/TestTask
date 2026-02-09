package com.currencytracker.feature.currencylist.impl.data.signalholder

import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject

class RefreshSignalRepositoryImpl @Inject constructor() : RefreshSignalRepository {

    private val mRefreshSignals = MutableSharedFlow<String>(
        replay = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST,
    )

    override fun getRefreshSignals(): Flow<String> = mRefreshSignals.asSharedFlow()

    override suspend fun refresh(baseCurrency: String) {
        mRefreshSignals.emit(baseCurrency)
    }
}




