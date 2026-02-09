package com.currencytracker.feature.filter.api.domain.repository

import com.currencytracker.feature.filter.api.domain.model.FilterType
import kotlinx.coroutines.flow.Flow

interface FilterRepository {
    fun getFilter(): Flow<FilterType>

    suspend fun setFilter(filterType: FilterType)
}





