package org.christopher.colors.feature.colors

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.christopher.colors.core.ui.Picker
import org.christopher.colors.core.ui.QrGitHub
import org.christopher.colors.core.ui.utils.contrastingColor
import org.christopher.colors.core.ui.utils.contrastingColorButton

@Composable
fun ColorsRoot(
    viewModel: ColorsViewModel? = null,
) {
    // Usar la instancia pasada o crear una estable con `remember` para evitar recreaciones
    val vm = viewModel ?: remember { ColorsViewModel() }

    val state by vm.state.collectAsStateWithLifecycle()

    ColorsScreen(
        state = state,
        onAction = vm::onAction
    )
}

@Composable
fun ColorsScreen(
    state: ColorsState,
    onAction: (ColorsAction) -> Unit,
) {
    val guessColor = try {
        Color(
            red = (state.guessRed.toIntOrNull() ?: 0) / 255f,
            green = (state.guessGreen.toIntOrNull() ?: 0) / 255f,
            blue = (state.guessBlue.toIntOrNull() ?: 0) / 255f
        )
    } catch (_: Exception) {
        Color.Gray
    }
    val textFieldColor = contrastingColor(guessColor)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(guessColor)
    ) {
        Text(
            text = "Observa el color objetivo",
            style = MaterialTheme.typography.titleMedium,
            color = contrastingColor(guessColor)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .size(150.dp)
                .background(state.targetColor)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onAction(ColorsAction.GenerateRandomTarget) },
            content = {
                Text(
                    text = "Generar Color",
                    color = contrastingColorButton(
                        contrastingColor(guessColor),
                        guessColor,
                    )
                )
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = contrastingColor(guessColor),
                contentColor = contrastingColor(state.targetColor)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Adivina el color usando los valores RGB",
            style = MaterialTheme.typography.bodyMedium,
            color = contrastingColor(guessColor)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Picker(
                value = state.guessRed,
                colorString = "Red",
                textColor = textFieldColor,
                onValueChange = { onAction(ColorsAction.UpdateRed(it)) }
            )
            Spacer(modifier = Modifier.width(16.dp))
            Picker(
                value = state.guessGreen,
                colorString = "Green",
                textColor = textFieldColor,
                onValueChange = { onAction(ColorsAction.UpdateGreen(it)) }
            )
            Spacer(modifier = Modifier.width(16.dp))
            Picker(
                value = state.guessBlue,
                colorString = "Blue",
                textColor = textFieldColor,
                onValueChange = { onAction(ColorsAction.UpdateBlue(it)) }
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onAction(ColorsAction.CheckGuess) },
            content = {
                Text(
                    text = "Comprobar",
                    color = contrastingColorButton(
                        contrastingColor(guessColor),
                        guessColor,
                    )
                )
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = contrastingColor(guessColor),
                contentColor = contrastingColor(state.targetColor)
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (state.message.isNotEmpty()) {
            Text(
                text = state.message,
                style = MaterialTheme.typography.bodyLarge,
                color = contrastingColor(guessColor),
                textAlign = TextAlign.Center
            )
        }
    }
    QrGitHub(colorBackground = guessColor)
}
