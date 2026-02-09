package com.currencytracker.feature.filter.presentation.ui.button

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.components.rememberDebouncedClick
import com.currencytracker.core.ui.theme.CurrencyTheme

@Composable
internal fun FilterApplyButton(onApplyClick: () -> Unit) {
    val onApplyClickDebounced = rememberDebouncedClick(onClick = onApplyClick)
    Button(
        onClick = onApplyClickDebounced,
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 16.dp,
                    bottom = 16.dp,
                )
                .height(48.dp),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(percent = 50),
        colors =
            ButtonDefaults.buttonColors(
                containerColor = CurrencyTheme.colors.primary,
                contentColor = Color.White,
            ),
    ) {
        Text(
            text = stringResource(R.string.filter_apply),
            style =
                TextStyle(
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    letterSpacing = 0.1.sp,
                ),
            textAlign = TextAlign.Center,
        )
    }
}






