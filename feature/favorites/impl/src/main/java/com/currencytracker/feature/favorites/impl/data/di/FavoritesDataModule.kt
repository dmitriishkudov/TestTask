package com.currencytracker.feature.favorites.impl.data.di

import com.currencytracker.feature.favorites.api.domain.FavoriteRepositoryExternal
import com.currencytracker.feature.favorites.impl.data.FavoriteRepositoryImpl
import com.currencytracker.feature.favorites.impl.domain.repository.FavoriteRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class FavoritesDataModule {
    @Binds
    @Singleton
    abstract fun bindFavoriteRepository(repository: FavoriteRepositoryImpl): FavoriteRepository

    @Binds
    @Singleton
    abstract fun bindFavoriteRepositoryExternal(repository: FavoriteRepositoryImpl): FavoriteRepositoryExternal
}





