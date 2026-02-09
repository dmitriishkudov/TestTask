package com.currencytracker.feature.filter.presentation.ui.header

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.icons.AppIcons
import com.currencytracker.core.ui.theme.CurrencyTheme

@Composable
internal fun FilterHeader(
    title: String,
    onDismiss: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .background(CurrencyTheme.colors.backgroundHeader)
                .statusBarsPadding()
                .padding(bottom = 4.dp, top = 4.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        FilterBackButton(onDismiss = onDismiss)
        FilterTitle(title = title)
    }
}

@Composable
private fun FilterBackButton(onDismiss: () -> Unit) {
    IconButton(onClick = onDismiss) {
        Icon(
            painter = AppIcons.ArrowBack(),
            contentDescription = stringResource(R.string.common_close),
            tint = CurrencyTheme.colors.primary,
        )
    }
}

@Composable
private fun FilterTitle(title: String) {
    Text(
        text = title,
        style = CurrencyTheme.typography.screenTitle,
        color = CurrencyTheme.colors.textDefault,
    )
}






