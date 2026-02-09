package com.currencytracker.feature.currencylist.impl.datasource.api

import com.currencytracker.feature.currencylist.impl.datasource.api.model.ExchangeRateResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface ExchangeRateApi {
    @GET("latest/{base}")
    suspend fun getLatestRates(
        @Path("base") baseCurrency: String,
    ): ExchangeRateResponse
}





