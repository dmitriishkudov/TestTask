package com.currencytracker.feature.filter.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.currencytracker.feature.filter.presentation.viewmodel.FilterNavigationEffect
import com.currencytracker.feature.filter.presentation.viewmodel.FilterViewModel

@Composable
fun FilterRoute(
    navController: NavController,
    viewModel: FilterViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.navigationEffect.collect { effect ->
            when (effect) {
                is FilterNavigationEffect.CloseScreen -> navController.popBackStack()
            }
        }
    }

    FilterScreen(
        state = state,
        onDismiss = { viewModel.back() },
        onFilterSelected = { filterType ->
            viewModel.selectFilter(filterType)
        },
        onApplyClick = viewModel::applyFilter,
    )
}






