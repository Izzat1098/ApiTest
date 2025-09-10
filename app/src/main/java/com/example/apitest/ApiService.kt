package com.example.apitest

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

interface ApiService {
    @GET("services/api/fiscal_service/v1/accounting/od/rates_of_exchange")
    suspend fun getExchangeRates(): ExchangeRateResponse
}

object RetrofitInstance {
    private const val BASE_URL = "https://api.fiscaldata.treasury.gov/"

    private val json = Json { ignoreUnknownKeys = true }

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(ApiService::class.java)
    }
}
