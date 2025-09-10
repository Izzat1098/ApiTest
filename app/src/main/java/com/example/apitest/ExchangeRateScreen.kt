package com.example.apitest

import android.annotation.SuppressLint
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ExchangeRateScreen(
    modifier: Modifier = Modifier,
    viewModel: ExchangeRateViewModel = viewModel()
) {
    val exchangeRates by viewModel.exchangeRates.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (errorMessage != null) {
            Text(text = "Error: $errorMessage")
        } else if (exchangeRates.isEmpty()) {
            CircularProgressIndicator()
        } else {
            // debug code
//            Log.d("ExchangeRateTable", "exchangeRates size = ${exchangeRates.size}")
            ExchangeRateTable(exchangeRates = exchangeRates)
        }
    }
}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun ExchangeRateTable(exchangeRates: List<ExchangeRate>) {
    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {
        // Proportions for responsive layout (like weights)
        val countryRatio = 0.3f
        val currencyRatio = 0.2f
        val rateRatio = 0.25f
        val dateRatio = 0.25f

        LazyColumn {
            item {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                        .padding(bottom = 8.dp)
                        .border(1.dp, Color.Black)
                ) {
                    TableCell(text = "Country", weight = countryRatio, fontWeight = FontWeight.Bold)
                    TableCell(text = "Currency", weight = currencyRatio, fontWeight = FontWeight.Bold)
                    TableCell(text = "Exchange Rate", weight = rateRatio, fontWeight = FontWeight.Bold)
                    TableCell(text = "Record Date", weight = dateRatio, fontWeight = FontWeight.Bold)
                }
            }
            items(exchangeRates) {
                rate ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .height(IntrinsicSize.Min)
                            .border(0.5.dp, Color.LightGray)
                    ) {
                        TableCell(text = rate.country, weight = countryRatio)
                        TableCell(text = rate.currency, weight = currencyRatio)
                        TableCell(text = rate.exchangeRate, weight = rateRatio)
                        TableCell(text = rate.recordDate, weight = dateRatio)
                    }
            }
        }
    }
}

@Composable
fun RowScope.TableCell(
    text: String,
    weight: Float,
    fontWeight: FontWeight? = null
) {
    Text(
        text = text,
        fontWeight = fontWeight,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        softWrap = true,
        modifier = Modifier
            .weight(weight)
            .padding(8.dp)
    )
}

