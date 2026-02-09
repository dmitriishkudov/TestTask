package com.currencytracker.app.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.icons.AppIcons
import com.currencytracker.core.ui.theme.CurrencyTheme
import com.currencytracker.feature.currencylist.api.presentation.CurrencyListNavigation
import com.currencytracker.feature.favorites.api.presentation.FavoritesNavigation

@Composable
fun BottomNavigationBar(
    navController: NavController,
    modifier: Modifier = Modifier,
) {
    val items = remember {
        listOf(
            BottomNavItem(
                route = CurrencyListNavigation.ROUTE,
                labelRes = R.string.screen_currencies,
                icon = { AppIcons.Currencies() },
            ),
            BottomNavItem(
                route = FavoritesNavigation.ROUTE,
                labelRes = R.string.screen_favorites,
                icon = { AppIcons.FavoritesOn() },
            ),
        )
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val selectedRoute =
        items.firstOrNull { it.route == currentRoute }?.route ?: CurrencyListNavigation.ROUTE

    NavigationBar(
        modifier = modifier,
        containerColor = Color.Transparent,
    ) {
        items.forEach { item ->
            val isSelected = selectedRoute == item.route
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = item.icon(),
                        contentDescription = stringResource(item.labelRes),
                    )
                },
                label = {
                    Text(
                        text = stringResource(item.labelRes),
                        style = CurrencyTheme.typography.bodyRegular,
                        color = if (isSelected) {
                            CurrencyTheme.colors.textDefault
                        } else {
                            Color.Unspecified
                        },
                        textAlign = TextAlign.Center,
                    )
                },
                selected = isSelected,
                onClick = {
                    if (currentRoute == item.route) return@NavigationBarItem
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = CurrencyTheme.colors.lightPrimary,
                    selectedIconColor = CurrencyTheme.colors.primary,
                    selectedTextColor = CurrencyTheme.colors.textDefault,
                    unselectedIconColor = CurrencyTheme.colors.secondary,
                    unselectedTextColor = CurrencyTheme.colors.textSecondary,
                ),
            )
        }
    }
}

private data class BottomNavItem(
    val route: String,
    val labelRes: Int,
    val icon: @Composable () -> androidx.compose.ui.graphics.painter.Painter,
)





