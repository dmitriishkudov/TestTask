package com.currencytracker.feature.currencylist.impl.presentation.viewmodel

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.currencytracker.feature.currencylist.impl.domain.model.CurrencyWithFavorite
import com.currencytracker.feature.currencylist.impl.domain.usecase.CollectCurrenciesUseCase
import com.currencytracker.feature.currencylist.impl.domain.usecase.SendRefreshSignalUseCase
import com.currencytracker.feature.currencylist.impl.domain.usecase.ToggleFavoriteUseCase
import com.currencytracker.feature.currencylist.impl.presentation.model.CurrencyItemUi
import com.currencytracker.feature.currencylist.impl.presentation.viewmodel.CurrencyListViewModelSupport.toUi
import com.currencytracker.feature.currencylist.impl.utils.CurrencyDefaults.DEFAULT_BASE_CURRENCY
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
@Stable
class CurrencyListViewModel @Inject constructor(
    private val collectCurrenciesUseCase: CollectCurrenciesUseCase,
    private val sendRefreshSignalUseCase: SendRefreshSignalUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
) : ViewModel() {

    private val mState = MutableStateFlow(CurrencyListUiState())
    val state: StateFlow<CurrencyListUiState> = mState.asStateFlow()

    private val _navigationEffect =
        MutableSharedFlow<CurrencyListNavigationEffect>()
    val navigationEffect: SharedFlow<CurrencyListNavigationEffect> =
        _navigationEffect.asSharedFlow()

    private val errorHandle = CoroutineExceptionHandler { _, throwable ->
        // По условию нет конкретной обработки ошибок, сделал общий простой вариант
        mState.update { it.error(throwable.message ?: "Unknown error") }
        stopLoading()
    }

    init {
        collectCurrenciesUseCase().onEach(::handleCurrenciesResult).launchIn(viewModelScope)
        viewModelScope.launch { sendRefreshSignalUseCase(DEFAULT_BASE_CURRENCY) }
    }

    fun openFilter() {
        viewModelScope.launch {
            _navigationEffect.emit(CurrencyListNavigationEffect.NavigateToFilter)
        }
    }

    fun changeBaseCurrency(baseCurrency: String) {
        viewModelScope.launch(errorHandle) {
            mState.update { it.baseCurrency(baseCurrency) }

            loading()
            sendRefreshSignalUseCase(baseCurrency)
        }
    }

    fun fetch() {
        viewModelScope.launch(errorHandle) {
            loading()
            sendRefreshSignalUseCase(state.value.baseCurrency)
        }
    }

    fun toggleFavorite(currencyUi: CurrencyItemUi) {
        // Можно показать снекбар в случае ошибки, но по условию не требуется
        viewModelScope.launch(errorHandle) {
            toggleFavoriteUseCase(
                baseCurrency = state.value.baseCurrency,
                currency = currencyUi.currency.name,
                rate = currencyUi.currency.rate,
                isFavorite = currencyUi.isFavorite,
            )
        }
    }

    private fun handleCurrenciesResult(result: Result<List<CurrencyWithFavorite>>) {
        result.onSuccess { currencies ->
            mState.update { it.noLoading().currencies(currencies.toUi()) }
        }.onFailure { throwable ->
            mState.update { it.noLoading().error(throwable.message ?: "Unknown error") }
        }
    }

    private fun loading() = mState.update { it.loading().noError() }

    private fun stopLoading() = mState.update { it.noLoading() }
}





