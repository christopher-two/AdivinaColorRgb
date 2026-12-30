package org.christopher.colors.feature.colors

import androidx.compose.ui.graphics.Color
import kotlin.random.Random

data class ColorsState(
    val targetColor: Color = Color.Gray,
    val guessRed: String = "",
    val guessGreen: String = "",
    val guessBlue: String = "",
    val message: String = ""
)

fun randomColor(): Color {
    return Color(
        red = Random.nextInt(256) / 255f,
        green = Random.nextInt(256) / 255f,
        blue = Random.nextInt(256) / 255f
    )
}
