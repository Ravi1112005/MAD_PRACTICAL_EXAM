package com.example.mad_practical_exam.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

/**
 * A looping frame-by-frame animation.
 * This Composable cycles through a list of icons, creating a simple animation.
 * LaunchedEffect is used here for the timing loop, which is a robust way to handle
 * side effects tied to the Composable's lifecycle. It will automatically cancel
 * and restart the coroutine if the key (in this case, `true`) changes.
 */
@Composable
fun FrameByFrameAnimation(
    modifier: Modifier = Modifier,
    icons: List<ImageVector> = listOf(Icons.Default.Favorite, Icons.Default.Star),
    frameDurationMillis: Long = 500
) {
    var currentIndex by remember { mutableStateOf(0) }

    LaunchedEffect(true) {
        while (true) {
            delay(frameDurationMillis)
            currentIndex = (currentIndex + 1) % icons.size
        }
    }

    Box(modifier = modifier.size(100.dp), contentAlignment = Alignment.Center) {
        Icon(imageVector = icons[currentIndex], contentDescription = "Animating Icon", tint = Color.Red)
    }
}
