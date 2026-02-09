package com.currencytracker.feature.filter.data.repository

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.currencytracker.feature.filter.api.domain.model.FilterType
import com.currencytracker.feature.filter.api.domain.repository.FilterRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class FilterRepositoryImpl
    @Inject
    constructor(
        @ApplicationContext private val context: Context,
    ) : FilterRepository {
        private val preferences: SharedPreferences =
            context.getSharedPreferences(
                "filter_prefs",
                Context.MODE_PRIVATE,
            )

        private val filterTypeFlow =
            MutableStateFlow<FilterType>(
                getSortTypeFromPreferences(),
            )

        override fun getFilter(): Flow<FilterType> {
            return filterTypeFlow.asStateFlow()
        }

        override suspend fun setFilter(filterType: FilterType) {
            preferences.edit {
                putString(KEY_SORT_TYPE, filterType.name)
            }
            filterTypeFlow.value = filterType
        }

        private fun getSortTypeFromPreferences(): FilterType {
            val filterTypeName = preferences.getString(KEY_SORT_TYPE, FilterType.NONE.name)
            return try {
                FilterType.valueOf(filterTypeName ?: FilterType.NONE.name)
            } catch (e: IllegalArgumentException) {
                FilterType.NONE
            }
        }

        companion object {
            private const val KEY_SORT_TYPE = "sort_type"
        }
    }





