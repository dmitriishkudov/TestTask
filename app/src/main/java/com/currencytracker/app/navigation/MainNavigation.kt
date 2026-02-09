package com.currencytracker.app.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.currencytracker.core.ui.components.Divider
import com.currencytracker.feature.currencylist.api.presentation.CurrencyListNavigation
import com.currencytracker.feature.currencylist.impl.presentation.ui.CurrencyListRoute
import com.currencytracker.feature.favorites.api.presentation.FavoritesNavigation
import com.currencytracker.feature.favorites.impl.presentation.ui.FavoritesRoute
import com.currencytracker.feature.filter.api.presentation.FilterNavigation
import com.currencytracker.feature.filter.presentation.ui.FilterRoute

// Для улучшения тестирования лучше не передавать ВМ и навконтроллер в экраны напрямую
// Решил не реализовывать т.к посчитал избыточным для тестового задания
@Composable
fun MainNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = MAIN_ROUTE,
        modifier = modifier,
    ) {
        composable(MAIN_ROUTE) {
            MainTabsScreen(
                outerNavController = navController,
            )
        }
        composable(FilterNavigation.ROUTE) {
            FilterRoute(navController = navController)
        }
    }
}

@Composable
private fun MainTabsScreen(
    outerNavController: NavHostController,
) {
    val tabsNavController = rememberNavController()
    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f)) {
            NavHost(
                navController = tabsNavController,
                startDestination = CurrencyListNavigation.ROUTE,
            ) {
                composable(CurrencyListNavigation.ROUTE) {
                    CurrencyListRoute(navController = outerNavController)
                }
                composable(FavoritesNavigation.ROUTE) {
                    FavoritesRoute()
                }
            }
        }

        Divider()

        BottomNavigationBar(
            navController = tabsNavController,
        )
    }
}

private const val MAIN_ROUTE = "main"





