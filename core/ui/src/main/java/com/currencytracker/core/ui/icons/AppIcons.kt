package com.currencytracker.core.ui.icons

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.currencytracker.core.ui.R

object AppIcons {
    @Composable
    fun FavoritesOn(): Painter = painterResource(R.drawable.ic_favorites_on)

    @Composable
    fun FavoritesOff(): Painter = painterResource(R.drawable.ic_favorites_off)

    @Composable
    fun ArrowDown(): Painter = painterResource(R.drawable.ic_arrow_down)

    @Composable
    fun ArrowUp(): Painter = painterResource(R.drawable.ic_arrow_up)

    @Composable
    fun Filter(): Painter = painterResource(R.drawable.ic_filter)

    @Composable
    fun Currencies(): Painter = painterResource(R.drawable.ic_currencies)

    @Composable
    fun ArrowBack(): Painter = painterResource(R.drawable.ic_back)
}





