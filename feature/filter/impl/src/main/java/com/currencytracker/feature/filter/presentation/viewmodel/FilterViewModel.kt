package com.currencytracker.feature.filter.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.currencytracker.feature.filter.api.domain.model.FilterType
import com.currencytracker.feature.filter.api.domain.repository.FilterRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FilterViewModel @Inject constructor(
    private val filterRepository: FilterRepository,
) : ViewModel() {
    private val mState = MutableStateFlow(FilterUiState())
    val state: StateFlow<FilterUiState> = mState.asStateFlow()

    private val _navigationEffect = MutableSharedFlow<FilterNavigationEffect>()
    val navigationEffect: SharedFlow<FilterNavigationEffect> = _navigationEffect.asSharedFlow()

    private val errorHandler =
        CoroutineExceptionHandler { _, _ ->
            viewModelScope.launch {
                _navigationEffect.emit(FilterNavigationEffect.CloseScreen)
            }
        }

    init {
        loadCurrentFilter()
    }

    private fun loadCurrentFilter() {
        viewModelScope.launch {
            filterRepository.getFilter().collect { filterType ->
                mState.update { it.currentFilter(filterType) }
            }
        }
    }

    fun selectFilter(filterType: FilterType) {
        mState.update { it.currentFilter(filterType) }
    }

    fun back() {
        if (state.value.proceed) return
        mState.update { it.proceed() }
        viewModelScope.launch {
            _navigationEffect.emit(FilterNavigationEffect.CloseScreen)
        }
    }

    fun applyFilter() {
        if (state.value.proceed) return
        mState.update { it.proceed() }
        viewModelScope.launch(errorHandler) {
            filterRepository.setFilter(state.value.currentFilter)
            _navigationEffect.emit(FilterNavigationEffect.CloseScreen)
        }
    }
}





