package com.currencytracker.core.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun rememberDebouncedClick(
    debounceMillis: Long = 250L,
    onClick: () -> Unit,
): () -> Unit {
    val latestOnClick by rememberUpdatedState(onClick)
    val scope = rememberCoroutineScope()
    var isEnabled by remember { mutableStateOf(true) }

    return remember(debounceMillis) {
        {
            if (isEnabled) {
                scope.launch {
                    delay(debounceMillis)
                }
                latestOnClick()
            }
        }
    }
}





