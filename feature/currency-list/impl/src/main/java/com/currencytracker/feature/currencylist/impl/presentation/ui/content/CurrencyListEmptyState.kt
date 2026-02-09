package com.currencytracker.feature.currencylist.impl.presentation.ui.content

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.theme.CurrencyTheme

@Composable
internal fun CurrencyListEmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.common_no_currencies),
            style = CurrencyTheme.typography.bodyRegular,
            color = CurrencyTheme.colors.textSecondary,
        )
    }
}





