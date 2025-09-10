package com.example.apitest



import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.*
import com.example.apitest.ui.theme.ApiTestTheme
import com.example.apitest.HomeScreen
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AttachMoney

class MainActivity : ComponentActivity() {
//    @OptIn(ExperimentalMaterial3Api::class)
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val pageScreens = listOf(Screen.Home, Screen.ExchangeRate)
        setContent {
            ApiTestTheme {
                val navController = rememberNavController()
                val currentBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = currentBackStackEntry?.destination?.route

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text(
                                    text = pageScreens.find { it.route == currentRoute }?.title ?: "",
                                    color = androidx.compose.ui.graphics.Color.Red,
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            navigationIcon = {
                                if (currentRoute != Screen.Home.route) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Back",
                                        tint = androidx.compose.ui.graphics.Color.Red,
                                        modifier = Modifier
                                            .padding(horizontal = 12.dp)
                                            .clickable { navController.navigateUp() }
                                    )
                                } else null
                            }
                        )
                    },
                    bottomBar = {
                        NavigationBar {
                            pageScreens.forEach { screen ->
                                NavigationBarItem(
                                    icon = {
                                        val icon: ImageVector = when (screen) {
                                            is Screen.Home -> Icons.Default.Home
                                            is Screen.ExchangeRate -> Icons.Filled.AttachMoney
                                        }
                                        Icon(icon, contentDescription = null)
                                    },
                                    label = { Text(screen.title) },
                                    selected = currentRoute == screen.route,
//                                    selected = navController.currentDestination?.route == screen.route,
                                    onClick = {
                                        navController.navigate(screen.route) {
                                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.Home.route) {
                            HomeScreen {
                                navController.navigate(Screen.ExchangeRate.route)
                            }
                        }
                        composable(Screen.ExchangeRate.route) {
                            ExchangeRateScreen()
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ApiTestTheme {
        ExchangeRateScreen()
    }
}
