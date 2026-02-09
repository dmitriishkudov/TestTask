package com.currencytracker.feature.filter.presentation.ui.content

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.currencytracker.core.ui.R
import com.currencytracker.core.ui.theme.CurrencyTheme
import com.currencytracker.feature.filter.api.domain.model.FilterType
import com.currencytracker.feature.filter.presentation.ui.item.FilterRadioGroupItem

@Composable
internal fun FilterContent(
    modifier: Modifier = Modifier,
    selectedFilterType: FilterType,
    onFilterTypeSelected: (FilterType) -> Unit,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .padding(top = 24.dp, bottom = 16.dp),
    ) {
        FilterSortByTitle()

        FilterRadioGroup(
            selectedOption = selectedFilterType,
            onOptionSelected = onFilterTypeSelected,
        )
    }
}

@Composable
private fun FilterSortByTitle() {
    Text(
        text = stringResource(R.string.filter_sort_by).uppercase(),
        style = CurrencyTheme.typography.filterSectionLabel,
        color = CurrencyTheme.colors.textSecondary,
        modifier = Modifier.padding(start = 16.dp, bottom = 16.dp),
    )
}

@Composable
private fun FilterRadioGroup(
    selectedOption: FilterType,
    onOptionSelected: (FilterType) -> Unit,
) {
    val options =
        remember {
            listOf(
                FilterType.ALPHABET_ASC to R.string.filter_code_az,
                FilterType.ALPHABET_DESC to R.string.filter_code_za,
                FilterType.RATE_ASC to R.string.filter_quote_asc,
                FilterType.RATE_DESC to R.string.filter_quote_desc,
            )
        }
    RadioGroup(
        selectedOption = selectedOption,
        onOptionSelected = onOptionSelected,
        options =
            options.map { (type, labelRes) ->
                type to stringResource(labelRes)
            },
    )
}

@Composable
private fun RadioGroup(
    selectedOption: FilterType,
    onOptionSelected: (FilterType) -> Unit,
    options: List<Pair<FilterType, String>>,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        options.forEach { (option, label) ->
            FilterRadioGroupItem(
                label = label,
                isSelected = selectedOption == option,
                onSelected = { onOptionSelected(option) },
            )
        }
    }
}






