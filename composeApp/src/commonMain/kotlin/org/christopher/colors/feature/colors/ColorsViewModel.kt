package org.christopher.colors.feature.colors

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ColorsViewModel {

    private val _state = MutableStateFlow(ColorsState(targetColor = randomColor()))
    val state: StateFlow<ColorsState> = _state.asStateFlow()

    fun onAction(action: ColorsAction) {
        when (action) {
            is ColorsAction.UpdateRed -> _state.update { it.copy(guessRed = action.value) }
            is ColorsAction.UpdateGreen -> _state.update { it.copy(guessGreen = action.value) }
            is ColorsAction.UpdateBlue -> _state.update { it.copy(guessBlue = action.value) }
            ColorsAction.GenerateRandomTarget -> _state.update { it.copy(targetColor = randomColor()) }
            ColorsAction.CheckGuess -> {
                val target = _state.value.targetColor
                val guessRed = _state.value.guessRed.toIntOrNull() ?: 0
                val guessGreen = _state.value.guessGreen.toIntOrNull() ?: 0
                val guessBlue = _state.value.guessBlue.toIntOrNull() ?: 0

                val targetRed = (target.red * 255).toInt()
                val targetGreen = (target.green * 255).toInt()
                val targetBlue = (target.blue * 255).toInt()

                // Calcular la precisión como porcentaje
                val maxDifference = 255 + 255 + 255 // Máxima diferencia posible (765)
                val actualDifference = kotlin.math.abs(guessRed - targetRed) +
                    kotlin.math.abs(guessGreen - targetGreen) +
                    kotlin.math.abs(guessBlue - targetBlue)
                val accuracy = ((maxDifference - actualDifference) * 100) / maxDifference

                val message = if (accuracy == 100) {
                    "¡Felicidades! ¡Has adivinado el color al 100%!"
                } else {
                    "Precisión: $accuracy%\nEl color objetivo es RGB($targetRed, $targetGreen, $targetBlue)"
                }
                _state.update { it.copy(message = message) }
            }
        }
    }
}
