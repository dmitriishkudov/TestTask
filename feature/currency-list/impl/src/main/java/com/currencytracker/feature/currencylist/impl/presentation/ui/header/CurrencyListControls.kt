package com.currencytracker.feature.currencylist.impl.presentation.ui.header

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.currencytracker.feature.currencylist.impl.presentation.ui.dropdown.CurrencyDropdownSelector

@Composable
internal fun CurrencyListControls(
    baseCurrency: String,
    baseCurrencies: List<String>,
    onCurrencySelected: (String) -> Unit,
    onFilterClicked: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CurrencyDropdownSelector(
            selectedCurrency = baseCurrency,
            onCurrencySelected = onCurrencySelected,
            currencies = baseCurrencies,
            modifier = Modifier.weight(1f),
        )

        CurrencyListFilterButton(onFilterClick = onFilterClicked)
    }
}





