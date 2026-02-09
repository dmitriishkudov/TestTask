package com.currencytracker.feature.currencylist.impl.domain.usecase

import com.currencytracker.feature.currencylist.impl.data.signalholder.RefreshSignalRepository
import javax.inject.Inject

class SendRefreshSignalUseCase @Inject constructor(
    private val refreshSignalRepository: RefreshSignalRepository,
) {
    suspend operator fun invoke(currency: String) {
        refreshSignalRepository.refresh(currency)
    }
}





