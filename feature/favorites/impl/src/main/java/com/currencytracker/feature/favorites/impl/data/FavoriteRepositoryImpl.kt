package com.currencytracker.feature.favorites.impl.data

import com.currencytracker.core.database.dao.FavoriteDao
import com.currencytracker.core.database.entity.FavoriteEntity
import com.currencytracker.feature.favorites.impl.domain.model.FavoriteWithRate
import com.currencytracker.feature.favorites.impl.domain.repository.FavoriteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

// В целом есть смысл вынести в слой datasource работу с dao, закрыв интерфейсом для инверсии зависимостей
// Но для тестового задания считаю это избыточным и оставляю как есть
internal class FavoriteRepositoryImpl @Inject constructor(
    private val favoriteDao: FavoriteDao,
) : FavoriteRepository {
    override suspend fun add(
        baseCurrency: String,
        currency: String,
        rate: Double,
    ) {
        val entity =
            FavoriteEntity(
                baseCurrency = baseCurrency,
                targetCurrency = currency,
                rate = rate,
            )
        favoriteDao.add(entity)
    }

    override suspend fun remove(
        baseCurrency: String,
        currency: String,
    ) {
        favoriteDao.remove(baseCurrency, currency)
    }

    override fun getForCurrency(baseCurrency: String): Flow<Set<String>> {
        return favoriteDao.getForBaseCurrency(baseCurrency).map { it.toSet() }
    }

    override fun getAll(): Flow<List<FavoriteWithRate>> {
        return favoriteDao.getAll()
            .map { entities ->
                entities.map { entity ->
                    FavoriteWithRate(
                        baseCurrency = entity.baseCurrency,
                        targetCurrency = entity.targetCurrency,
                        rate = entity.rate,
                    )
                }
            }
    }
}





