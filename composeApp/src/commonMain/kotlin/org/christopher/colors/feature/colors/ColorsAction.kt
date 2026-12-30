package org.christopher.colors.feature.colors

sealed interface ColorsAction {
    data object GenerateRandomTarget : ColorsAction
    data class UpdateRed(val value: String) : ColorsAction
    data class UpdateGreen(val value: String) : ColorsAction
    data class UpdateBlue(val value: String) : ColorsAction
    data object CheckGuess : ColorsAction
}
