package com.currencytracker.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.currencytracker.core.database.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorites")
    fun getAll(): Flow<List<FavoriteEntity>>

    @Query("SELECT targetCurrency FROM favorites WHERE baseCurrency = :baseCurrency")
    fun getForBaseCurrency(baseCurrency: String): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun add(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE baseCurrency = :baseCurrency AND targetCurrency = :targetCurrency")
    suspend fun remove(
        baseCurrency: String,
        targetCurrency: String,
    )
}





