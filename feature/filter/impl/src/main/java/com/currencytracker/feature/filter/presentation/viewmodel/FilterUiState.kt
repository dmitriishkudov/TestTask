package com.currencytracker.feature.filter.presentation.viewmodel

import androidx.compose.runtime.Immutable
import com.currencytracker.feature.filter.api.domain.model.FilterType

@Immutable
data class FilterUiState(
    val currentFilter: FilterType = FilterType.NONE,
    val proceed: Boolean = false,
) {
    fun proceed() = copy(proceed = true)

    fun currentFilter(filterType: FilterType) = copy(currentFilter = filterType)
}





