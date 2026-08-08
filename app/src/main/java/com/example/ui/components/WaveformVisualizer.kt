package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.VaaniEmeraldSecondary
import com.example.ui.theme.VaaniPurplePrimary

@Composable
fun WaveformVisualizer(
    isSpeaking: Boolean,
    isListening: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(70.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF0F172A))
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        if (isSpeaking) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(18) { index ->
                    val infiniteTransition = rememberInfiniteTransition(label = "wave_$index")
                    val heightScale by infiniteTransition.animateFloat(
                        initialValue = 10f,
                        targetValue = (30..50).random().toFloat(),
                        animationSpec = infiniteRepeatable(
                            animation = tween(durationMillis = 300 + (index % 5) * 80, easing = LinearEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "height_$index"
                    )

                    Box(
                        modifier = Modifier
                            .width(4.dp)
                            .height(heightScale.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(VaaniPurplePrimary)
                    )
                }
            }
        } else if (isListening) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val infiniteTransition = rememberInfiniteTransition(label = "pulse")
                val alpha by infiniteTransition.animateFloat(
                    initialValue = 0.3f,
                    targetValue = 1.0f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(durationMillis = 600, easing = FastOutSlowInEasing),
                        repeatMode = RepeatMode.Reverse
                    ),
                    label = "alpha"
                )

                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(RoundedCornerShape(5.dp))
                        .background(VaaniEmeraldSecondary.copy(alpha = alpha))
                )
                Text(
                    text = "Listening... Speak in Hindi or English",
                    color = VaaniEmeraldSecondary,
                    fontSize = 13.sp,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        } else {
            Text(
                text = "Press Start Demo or tap Microphone to talk",
                color = Color(0xFF64748B),
                fontSize = 12.sp,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
