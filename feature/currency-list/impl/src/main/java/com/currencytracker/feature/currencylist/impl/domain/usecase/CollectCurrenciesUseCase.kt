package com.currencytracker.feature.currencylist.impl.domain.usecase

import com.currencytracker.feature.currencylist.impl.data.signalholder.RefreshSignalRepository
import com.currencytracker.feature.currencylist.impl.domain.model.Currency
import com.currencytracker.feature.currencylist.impl.domain.model.CurrencyWithFavorite
import com.currencytracker.feature.currencylist.impl.domain.repository.CurrencyRateRepository
import com.currencytracker.feature.favorites.api.domain.FavoriteRepositoryExternal
import com.currencytracker.feature.filter.api.domain.model.FilterType
import com.currencytracker.feature.filter.api.domain.repository.FilterRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject
import com.currencytracker.feature.filter.api.domain.model.FilterType as DomainSortType

class CollectCurrenciesUseCase @Inject constructor(
    private val currencyRateRepository: CurrencyRateRepository,
    private val refreshSignalRepository: RefreshSignalRepository,
    private val filterRepository: FilterRepository,
    private val favoriteRepository: FavoriteRepositoryExternal,
) {
    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<Result<List<CurrencyWithFavorite>>> {
        return refreshSignalRepository.getRefreshSignals().flatMapLatest { baseCurrency ->
            combine(
                currencyRateRepository.getRates(baseCurrency),
                filterRepository.getFilter(),
                favoriteRepository.getForCurrency(baseCurrency),
                ::processCurrencies,
            ).catch { throwable ->
                emit(Result.failure(throwable))
            }
        }.flowOn(Dispatchers.Default)
    }
}

private fun processCurrencies(
    currencies: List<Currency>,
    filter: FilterType,
    favourites: Set<String>,
): Result<List<CurrencyWithFavorite>> {
    return Result.success(currencies.filtered(filter).withFavourites(favourites))
}

private fun List<Currency>.filtered(filter: FilterType): List<Currency> =
    when (filter) {
        DomainSortType.ALPHABET_ASC -> sortedBy { it.name }
        DomainSortType.ALPHABET_DESC -> sortedByDescending { it.name }
        DomainSortType.RATE_ASC -> sortedBy { it.rate }
        DomainSortType.RATE_DESC -> sortedByDescending { it.rate }
        DomainSortType.NONE -> this
    }

private fun List<Currency>.withFavourites(favourites: Set<String>) =
    map { currency ->
        CurrencyWithFavorite(
            currency = currency,
            isFavorite = favourites.contains(currency.name),
        )
    }





