package org.christopher.colors.core.ui.utils

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

fun contrastingColor(background: Color): Color =
    if (background.luminance() < 0.5f) Color.White else Color.Black

fun contrastingColorButton(
    background: Color,
    textColor: Color
): Color =
    if (background.luminance() < 0.5f) textColor else Color.Black
