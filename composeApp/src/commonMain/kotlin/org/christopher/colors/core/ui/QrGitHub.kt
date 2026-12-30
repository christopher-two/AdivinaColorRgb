package org.christopher.colors.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.christopher.colors.core.ui.utils.contrastingColor
import org.christopher.colors.core.ui.utils.contrastingColorButton
import io.github.alexzhirkevich.qrose.rememberQrCodePainter

@Composable
fun QrGitHub(colorBackground: Color) {
    val qr = rememberQrCodePainter(data = "https://github.com/christopher-two/AdivinaColorRgb.git")
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomEnd
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(16.dp)
                .background(
                    color = contrastingColor(colorBackground),
                    shape = MaterialTheme.shapes.medium
                )
        ) {
            Text(
                text = "Github de la app",
                color = contrastingColorButton(
                    contrastingColor(colorBackground),
                    colorBackground,
                ),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(8.dp)
            )
            Icon(
                painter = qr,
                contentDescription = "QR",
                modifier = Modifier
                    .size(150.dp)
                    .padding(16.dp),
                tint = contrastingColorButton(
                    contrastingColor(colorBackground),
                    colorBackground,
                ),
            )
        }
    }
}
