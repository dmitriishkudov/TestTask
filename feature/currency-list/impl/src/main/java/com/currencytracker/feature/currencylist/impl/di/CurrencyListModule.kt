package com.currencytracker.feature.currencylist.impl.di

import com.currencytracker.feature.currencylist.impl.data.currencyrate.CurrencyRateRepositoryImpl
import com.currencytracker.feature.currencylist.impl.data.signalholder.RefreshSignalRepository
import com.currencytracker.feature.currencylist.impl.data.signalholder.RefreshSignalRepositoryImpl
import com.currencytracker.feature.currencylist.impl.datasource.api.ExchangeRateApi
import com.currencytracker.feature.currencylist.impl.domain.repository.CurrencyRateRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
internal abstract class CurrencyListModule {
    @Binds
    abstract fun bindCurrencyRateRepository(impl: CurrencyRateRepositoryImpl): CurrencyRateRepository

    @Binds
    @Singleton
    abstract fun bindRefreshSignalRepository(impl: RefreshSignalRepositoryImpl): RefreshSignalRepository

    companion object {
        @Provides
        @Singleton
        fun provideExchangeRateApi(retrofit: Retrofit): ExchangeRateApi {
            return retrofit.create(ExchangeRateApi::class.java)
        }
    }
}





