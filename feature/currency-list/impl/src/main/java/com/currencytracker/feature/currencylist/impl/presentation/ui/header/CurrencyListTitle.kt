package com.currencytracker.feature.currencylist.impl.presentation.ui.header

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.theme.CurrencyTheme

@Composable
internal fun CurrencyListTitle(title: String) {
    Text(
        text = title,
        style = CurrencyTheme.typography.screenTitle,
        color = CurrencyTheme.colors.textDefault,
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
    )
}





