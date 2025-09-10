package com.example.apitest

import android.annotation.SuppressLint
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class ExchangeRateResponse(
    val data: List<ExchangeRate>
)

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class ExchangeRate(
    @SerialName("country")
    val country: String,
    @SerialName("currency")
    val currency: String,
    @SerialName("country_currency_desc")
    val countryCurrencyDesc: String,
    @SerialName("exchange_rate")
    val exchangeRate: String,
    @SerialName("record_date")
    val recordDate: String
)
