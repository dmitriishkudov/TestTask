package com.currencytracker.feature.currencylist.impl.domain.usecase

import com.currencytracker.feature.favorites.api.domain.FavoriteRepositoryExternal
import javax.inject.Inject

class ToggleFavoriteUseCase
    @Inject
    constructor(
        private val favoriteRepository: FavoriteRepositoryExternal,
    ) {
        suspend operator fun invoke(
            baseCurrency: String,
            currency: String,
            rate: Double,
            isFavorite: Boolean,
        ) {
            if (isFavorite) {
                favoriteRepository.remove(baseCurrency, currency)
            } else {
                favoriteRepository.add(baseCurrency, currency, rate)
            }
        }
    }





