package com.currencytracker.feature.filter.presentation.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.components.Divider
import com.currencytracker.core.ui.theme.CurrencyTheme
import com.currencytracker.feature.filter.api.domain.model.FilterType
import com.currencytracker.feature.filter.presentation.ui.button.FilterApplyButton
import com.currencytracker.feature.filter.presentation.ui.content.FilterContent
import com.currencytracker.feature.filter.presentation.ui.header.FilterHeader
import com.currencytracker.feature.filter.presentation.viewmodel.FilterUiState

@Composable
fun FilterScreen(
    state: FilterUiState,
    onDismiss: () -> Unit,
    onFilterSelected: (FilterType) -> Unit,
    onApplyClick: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = CurrencyTheme.colors.backgroundDefault,
    ) {
        Column(
            modifier = Modifier.navigationBarsPadding().fillMaxSize(),
        ) {
            FilterHeader(
                title = stringResource(R.string.screen_filter),
                onDismiss = onDismiss,
            )

            Divider()

            FilterContent(
                modifier = Modifier.weight(1f),
                selectedFilterType = state.currentFilter,
                onFilterTypeSelected = onFilterSelected,
            )

            FilterApplyButton(onApplyClick = onApplyClick)
        }
    }
}

