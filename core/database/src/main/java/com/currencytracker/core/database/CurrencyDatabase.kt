package com.currencytracker.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.currencytracker.core.database.dao.FavoriteDao
import com.currencytracker.core.database.entity.FavoriteEntity

@Database(
    entities = [FavoriteEntity::class],
    version = 3,
    exportSchema = false,
)
abstract class CurrencyDatabase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao
}





