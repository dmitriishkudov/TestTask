package com.currencytracker.feature.currencylist.impl.presentation.ui.header

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.components.rememberDebouncedClick
import com.currencytracker.core.ui.icons.AppIcons.Filter
import com.currencytracker.core.ui.theme.CurrencyTheme

@Composable
internal fun CurrencyListFilterButton(onFilterClick: () -> Unit) {
    val onFilterClickDebounced = rememberDebouncedClick(onClick = onFilterClick)
    Box(
        modifier =
            Modifier
                .width(48.dp)
                .height(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .border(1.dp, CurrencyTheme.colors.secondary, RoundedCornerShape(8.dp))
                .background(CurrencyTheme.colors.backgroundDefault)
                .clickable(onClick = onFilterClickDebounced),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = Filter(),
            contentDescription = stringResource(R.string.common_filter),
            modifier = Modifier.size(24.dp),
            tint = Color.Unspecified,
        )
    }
}





