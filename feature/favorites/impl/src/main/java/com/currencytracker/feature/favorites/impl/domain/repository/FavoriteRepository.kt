package com.currencytracker.feature.favorites.impl.domain.repository

import com.currencytracker.feature.favorites.api.domain.FavoriteRepositoryExternal
import com.currencytracker.feature.favorites.impl.domain.model.FavoriteWithRate
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository : FavoriteRepositoryExternal {
    fun getAll(): Flow<List<FavoriteWithRate>>
}





