package com.currencytracker.feature.currencylist.impl.presentation.ui.dropdown

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.theme.CurrencyTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownTextField(
    value: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color = Color.Unspecified,
    shape: Shape = RectangleShape,
    trailingIconPainter: Painter? = null,
    onClick: (() -> Unit)? = null,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val resolvedBackgroundColor =
        if (backgroundColor == Color.Unspecified) {
            CurrencyTheme.colors.backgroundDefault
        } else {
            backgroundColor
        }
    onClick?.let {
        val onClick = rememberUpdatedState(onClick)
        LaunchedEffect(Unit) {
            interactionSource.interactions.collect {
                if (it is PressInteraction.Release) {
                    onClick.value()
                }
            }
        }
    }
    TextField(
        value = value,
        onValueChange = {},
        readOnly = true,
        trailingIcon =
            trailingIconPainter?.let {
                {
                    Icon(
                        painter = trailingIconPainter,
                        contentDescription = null,
                        tint = CurrencyTheme.colors.primary,
                    )
                }
            },
        colors =
            TextFieldDefaults.colors(
                focusedTextColor = CurrencyTheme.colors.textDefault,
                unfocusedTextColor = CurrencyTheme.colors.textDefault,
                focusedContainerColor = resolvedBackgroundColor,
                unfocusedContainerColor = resolvedBackgroundColor,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
            ),
        shape = shape,
        modifier =
            Modifier
                .fillMaxWidth()
                .height(48.dp)
                .then(modifier),
        singleLine = true,
        textStyle = CurrencyTheme.typography.bodyRegular,
        interactionSource = interactionSource,
    )
}





