package com.currencytracker.feature.favorites.impl.presentation.ui.item

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyItemScope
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
import com.currencytracker.feature.favorites.impl.presentation.model.FavoriteItemUi
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale

private val RATE_FORMAT = DecimalFormat("#.###########", DecimalFormatSymbols.getInstance(Locale.US))

@Composable
internal fun LazyItemScope.FavoriteItem(
    favoriteItem: FavoriteItemUi,
    onRemove: () -> Unit,
) {
    Row(
        modifier =
            Modifier
                .animateItem()
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(CurrencyTheme.colors.backgroundCard)
                .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = "${favoriteItem.baseCurrency}/${favoriteItem.targetCurrency}",
            style = CurrencyTheme.typography.currencyCode,
            color = CurrencyTheme.colors.textDefault,
        )

        Spacer(modifier = Modifier.weight(1f))

        val rateText =
            remember(favoriteItem.rate) {
                RATE_FORMAT.format(favoriteItem.rate)
            }
        Text(
            text = rateText,
            style = CurrencyTheme.typography.currencyValue,
            color = CurrencyTheme.colors.textDefault,
        )

        Spacer(modifier = Modifier.width(8.dp))

        val onRemoveDebounced = rememberDebouncedClick(onClick = onRemove)
        IconButton(
            onClick = onRemoveDebounced,
            modifier = Modifier.size(24.dp),
        ) {
            Icon(
                painter = AppIcons.FavoritesOn(),
                contentDescription = stringResource(R.string.common_favorite),
                tint = CurrencyTheme.colors.yellow,
                modifier = Modifier.size(24.dp),
            )
        }
    }
}





