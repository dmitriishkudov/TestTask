package com.currencytracker.feature.currencylist.impl.presentation.ui.dropdown

import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberTransition
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.SubcomposeLayout
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntRect
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupPositionProvider
import androidx.compose.ui.window.PopupProperties
import com.currencytracker.core.ui.theme.CurrencyTheme
import kotlin.math.roundToInt

@Composable
internal fun CustomDropdown(
    expanded: Boolean,
    onExpandedChanged: (Boolean) -> Unit,
    textField: @Composable () -> Unit,
    popupContent: @Composable () -> Unit,
    modifier: Modifier = Modifier,
) {
    val onExpandedChanged by rememberUpdatedState(onExpandedChanged)
    val popupPositionProvider =
        remember {
            object : PopupPositionProvider {
                override fun calculatePosition(
                    anchorBounds: IntRect,
                    windowSize: IntSize,
                    layoutDirection: LayoutDirection,
                    popupContentSize: IntSize,
                ): IntOffset {
                    return anchorBounds.topLeft
                }
            }
        }
    val expandedState = remember { MutableTransitionState(expanded) }
    expandedState.targetState = expanded
    val transition = rememberTransition(expandedState, "DropDownMenu")
    val scaleAnimationSpec = spring<Float>()
    val expandedElevation = with(LocalDensity.current) { 8.dp.toPx() }
    val elevationAnimationSpec = spring<Float>()
    val scale by transition.animateFloat(transitionSpec = { scaleAnimationSpec }) { expanded ->
        if (expanded) 1f else 0f
    }
    val elevation by transition.animateFloat(transitionSpec = { elevationAnimationSpec }) { expanded ->
        if (expanded) expandedElevation else 0f
    }
    SubcomposeLayout(
        modifier = modifier,
    ) { constraints ->
        val textFieldPlaceable =
            subcompose("textField") {
                Box(
                    modifier =
                        Modifier
                            .dropdownAnchor(expanded, onExpandedChanged),
                ) {
                    textField()
                }
            }.first().measure(constraints)
        val textFieldHeight = textFieldPlaceable.height
        val textFieldWidth = textFieldPlaceable.width
        val textFieldWidthDp = textFieldWidth.toDp()
        val popupPlaceable =
            subcompose("popup") {
                if (transition.currentState || transition.targetState) {
                    Popup(
                        popupPositionProvider = popupPositionProvider,
                        onDismissRequest = { onExpandedChanged(false) },
                        properties =
                            PopupProperties(
                                focusable = false,
                                dismissOnBackPress = true,
                                dismissOnClickOutside = true,
                                clippingEnabled = false,
                            ),
                    ) {
                        Surface(
                            modifier =
                                Modifier
                                    .graphicsLayer {
                                        shadowElevation = elevation
                                        shape = RoundedCornerShape(8.dp)
                                        clip = false
                                    },
                            shape = RoundedCornerShape(8.dp),
                            color = CurrencyTheme.colors.backgroundDefault,
                            contentColor = CurrencyTheme.colors.textDefault,
                            border =
                                BorderStroke(
                                    width = 1.dp,
                                    color = CurrencyTheme.colors.secondary,
                                ),
                        ) {
                            Box(
                                modifier =
                                    Modifier
                                        .width(textFieldWidthDp)
                                        .layout { measurable, constraints ->
                                            val placeable = measurable.measure(constraints)
                                            val animatedHeight = textFieldHeight + (placeable.height - textFieldHeight) * scale
                                            layout(placeable.width, animatedHeight.roundToInt()) {
                                                placeable.place(0, 0)
                                            }
                                        }
                                        .background(CurrencyTheme.colors.backgroundDefault),
                            ) {
                                popupContent()
                            }
                        }
                    }
                }
            }.firstOrNull()?.measure(constraints)
        layout(textFieldPlaceable.width, textFieldPlaceable.height) {
            textFieldPlaceable.place(0, 0)
            popupPlaceable?.place(0, 0)
        }
    }
}

@Composable
private fun Modifier.dropdownAnchor(
    expanded: Boolean,
    onExpandedChanged: (Boolean) -> Unit,
): Modifier {
    val onExpandedChanged by rememberUpdatedState(onExpandedChanged)
    return pointerInput(Unit) {
        awaitEachGesture {
            awaitFirstDown(pass = PointerEventPass.Initial)
            val upEvent = waitForUpOrCancellation(pass = PointerEventPass.Initial)
            if (upEvent != null) {
                onExpandedChanged(!expanded)
            }
        }
    }.semantics {
        role = Role.DropdownList
        onClick {
            onExpandedChanged(!expanded)
            true
        }
    }
}





