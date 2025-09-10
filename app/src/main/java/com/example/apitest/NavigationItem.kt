package com.example.apitest

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Home")
    object ExchangeRate : Screen("exchange_rate", "Exchange Rate")
}
