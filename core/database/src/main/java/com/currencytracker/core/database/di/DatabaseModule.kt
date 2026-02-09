package com.currencytracker.core.database.di

import android.content.Context
import androidx.room.Room
import com.currencytracker.core.database.CurrencyDatabase
import com.currencytracker.core.database.dao.FavoriteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideCurrencyDatabase(
        @ApplicationContext context: Context,
    ): CurrencyDatabase {
        return Room.databaseBuilder(
            context,
            CurrencyDatabase::class.java,
            "currency_database",
        ).build()
    }

    @Provides
    @Singleton
    fun provideFavoriteDao(database: CurrencyDatabase): FavoriteDao {
        return database.favoriteDao()
    }
}





