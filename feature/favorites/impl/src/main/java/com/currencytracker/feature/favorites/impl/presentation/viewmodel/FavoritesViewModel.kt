package com.currencytracker.feature.favorites.impl.presentation.viewmodel

import androidx.compose.runtime.Stable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.currencytracker.feature.favorites.impl.domain.repository.FavoriteRepository
import com.currencytracker.feature.favorites.impl.presentation.viewmodel.FavoritesViewModelSupport.toUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
@Stable
class FavoritesViewModel @Inject constructor(
    private val favoriteRepository: FavoriteRepository,
) : ViewModel() {

    private val mState = MutableStateFlow(FavoritesUiState())
    val state: StateFlow<FavoritesUiState> = mState.asStateFlow()

    private val errorHandle = CoroutineExceptionHandler { _, throwable ->
        // По условию нет конкретной обработки ошибок, сделал общий простой вариант
        mState.update { it.error(throwable.message ?: "Unknown error") }
    }

    init {
        collectFavorites()
    }

    fun removeFavorite(
        baseCurrency: String,
        currency: String,
    ) {
        viewModelScope.launch(errorHandle) {
            favoriteRepository.remove(baseCurrency, currency)
        }
    }

    private fun collectFavorites() {
        viewModelScope.launch(errorHandle) {
            favoriteRepository.getAll().collect { favorites ->
                mState.update { it.favorites(favorites.toUi()).noError() }
            }
        }
    }

    fun retry() {
        collectFavorites()
    }
}





