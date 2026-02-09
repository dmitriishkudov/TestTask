package com.currencytracker.feature.currencylist.impl.presentation.ui.item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.components.rememberDebouncedClick
import com.currencytracker.core.ui.icons.AppIcons
import com.currencytracker.core.ui.theme.CurrencyTheme
import com.currencytracker.feature.currencylist.impl.presentation.model.CurrencyItemUi
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

private val RATE_FORMAT = DecimalFormat("#.###########", DecimalFormatSymbols.getInstance(Locale.US))

@Composable
internal fun CurrencyItem(
    currencyItem: CurrencyItemUi,
    onFavoriteClick: (CurrencyItemUi) -> Unit,
) {
    val rateText =
        remember(currencyItem.currency.rate) {
            RATE_FORMAT.format(currencyItem.currency.rate)
        }
    val colors = CurrencyTheme.colors
    val favoriteTint =
        remember(currencyItem.isFavorite) {
            if (currencyItem.isFavorite) {
                colors.yellow
            } else {
                colors.secondary
            }
        }
    val onFavoriteClickDebounced =
        rememberDebouncedClick {
            onFavoriteClick(currencyItem)
        }

    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(colors.backgroundCard)
                .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = currencyItem.currency.name,
            style = CurrencyTheme.typography.currencyCode,
            color = colors.textDefault,
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = rateText,
            style = CurrencyTheme.typography.currencyValue,
            color = colors.textDefault,
        )

        Spacer(modifier = Modifier.width(8.dp))

        IconButton(
            onClick = onFavoriteClickDebounced,
            modifier = Modifier.size(24.dp),
        ) {
            Icon(
                painter =
                    if (currencyItem.isFavorite) {
                        AppIcons.FavoritesOn()
                    } else {
                        AppIcons.FavoritesOff()
                    },
                contentDescription = stringResource(R.string.common_favorite),
                tint = favoriteTint,
                modifier = Modifier.size(24.dp),
            )
        }
    }
}








