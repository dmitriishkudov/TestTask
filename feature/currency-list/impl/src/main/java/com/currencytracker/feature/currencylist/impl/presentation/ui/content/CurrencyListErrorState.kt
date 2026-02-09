package com.currencytracker.feature.currencylist.impl.presentation.ui.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.components.rememberDebouncedClick
import com.currencytracker.core.ui.theme.CurrencyTheme

@Composable
internal fun CurrencyListErrorState(
    error: String,
    onRetry: () -> Unit,
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.common_error, error),
                style = CurrencyTheme.typography.bodyRegular,
                color = CurrencyTheme.colors.textSecondary,
                textAlign = TextAlign.Center,
            )
            val onRetryDebounced = rememberDebouncedClick(onClick = onRetry)
            Button(
                onClick = onRetryDebounced,
                colors =
                    ButtonDefaults.buttonColors(
                        containerColor = CurrencyTheme.colors.primary,
                    ),
            ) {
                Text(
                    text = stringResource(R.string.common_retry),
                    style = CurrencyTheme.typography.bodyRegular,
                )
            }
        }
    }
}





