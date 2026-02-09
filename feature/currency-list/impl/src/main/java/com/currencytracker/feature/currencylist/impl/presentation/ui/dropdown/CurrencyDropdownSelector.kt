package com.currencytracker.feature.currencylist.impl.presentation.ui.dropdown

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.components.rememberDebouncedClick
import com.currencytracker.core.ui.icons.AppIcons
import com.currencytracker.core.ui.theme.CurrencyColors
import com.currencytracker.core.ui.theme.CurrencyTheme
import com.currencytracker.core.ui.theme.LocalCurrencyColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun CurrencyDropdownSelector(
    selectedCurrency: String,
    onCurrencySelected: (String) -> Unit,
    modifier: Modifier = Modifier,
    currencies: List<String>,
) {
    var expanded by rememberSaveable { mutableStateOf(false) }

    CustomDropdown(
        expanded = expanded,
        onExpandedChanged = {
            expanded = it
        },
        textField = {
            DropdownTextField(
                value = selectedCurrency,
                trailingIconPainter =
                    if (expanded) {
                        AppIcons.ArrowUp()
                    } else {
                        AppIcons.ArrowDown()
                    },
                shape = RoundedCornerShape(8.dp),
                modifier =
                    Modifier
                        .border(
                            width = 1.dp,
                            color = CurrencyTheme.colors.secondary,
                            shape = RoundedCornerShape(8.dp),
                        ),
            )
        },
        popupContent = {
            Column {
                DropdownTextField(
                    value = selectedCurrency,
                    trailingIconPainter =
                        if (expanded) {
                            AppIcons.ArrowUp()
                        } else {
                            AppIcons.ArrowDown()
                        },
                    onClick = {
                        expanded = false
                    },
                )
                currencies.forEach { currency ->
                    val isSelected = currency == selectedCurrency
                    val onSelectDebounced =
                        rememberDebouncedClick {
                            onCurrencySelected(currency)
                            expanded = false
                        }
                    DropdownTextField(
                        value = currency,
                        backgroundColor =
                            if (isSelected) {
                                CurrencyTheme.colors.lightPrimary
                            } else {
                                CurrencyTheme.colors.backgroundDefault
                            },
                        onClick = onSelectDebounced,
                    )
                }
            }
        },
        modifier = modifier,
    )
}
