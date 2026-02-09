package com.currencytracker.feature.filter.presentation.ui.item

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.components.rememberDebouncedClick
import com.currencytracker.core.ui.theme.CurrencyTheme

@Composable
internal fun FilterRadioGroupItem(
    label: String,
    isSelected: Boolean,
    onSelected: () -> Unit,
) {
    val onSelectedDebounced = rememberDebouncedClick(onClick = onSelected)
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .clickable(onClick = onSelectedDebounced)
                .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = CurrencyTheme.typography.filterOption,
            color = CurrencyTheme.colors.textDefault,
            modifier = Modifier.weight(1f),
        )
        RadioButton(
            selected = isSelected,
            onClick = onSelectedDebounced,
            colors =
                RadioButtonDefaults.colors(
                    selectedColor = CurrencyTheme.colors.primary,
                    unselectedColor = CurrencyTheme.colors.secondary,
                ),
        )
    }
}






