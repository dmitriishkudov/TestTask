package com.currencytracker.core.database.entity

import androidx.room.Entity
import androidx.room.Index

@Entity(
    tableName = "favorites",
    primaryKeys = ["baseCurrency", "targetCurrency"],
    indices = [Index(value = ["baseCurrency"])],
)
data class FavoriteEntity(
    val baseCurrency: String,
    val targetCurrency: String,
    val rate: Double,
) {
    fun toCurrencyPair(): String = "$baseCurrency/$targetCurrency"
}





