package com.currencytracker.feature.currencylist.impl.presentation.ui.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.currencytracker.feature.currencylist.impl.presentation.model.CurrencyItemUi
import com.currencytracker.feature.currencylist.impl.presentation.ui.item.CurrencyItem
import kotlinx.collections.immutable.ImmutableList

@Composable
internal fun CurrencyListSuccessState(
    currencies: ImmutableList<CurrencyItemUi>,
    onFavoriteClick: (CurrencyItemUi) -> Unit,
) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(
            items = currencies,
        ) { currencyItem ->
            CurrencyItem(
                currencyItem = currencyItem,
                onFavoriteClick = {
                    onFavoriteClick(currencyItem)
                },
            )
        }
    }
}





