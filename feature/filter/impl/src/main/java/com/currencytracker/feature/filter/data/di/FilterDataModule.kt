package com.currencytracker.feature.filter.data.di

import com.currencytracker.feature.filter.api.domain.repository.FilterRepository
import com.currencytracker.feature.filter.data.repository.FilterRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class FilterDataModule {
    @Binds
    @Singleton
    abstract fun bindFilterRepository(repository: FilterRepositoryImpl): FilterRepository
}





