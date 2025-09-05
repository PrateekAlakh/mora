package com.example.mora.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mora.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

@Composable
fun BubbleScreen() {

    var bubbleX by remember { mutableStateOf(100.dp) }
    var bubbleY by remember { mutableStateOf(200.dp) }
    var bubbleVisible by remember { mutableStateOf(true) }

    // Animation states
    val scale = remember { Animatable(1f) }
    val alpha = remember { Animatable(1f) }

    val scope = rememberCoroutineScope() // For click handler

    // Screen size
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp
    val screenHeight = configuration.screenHeightDp.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0F7FA))
    ) {
        if (bubbleVisible) {
            Image(
                painter = painterResource(R.drawable.bubble),
                contentDescription = "Floating Bubble",
                modifier = Modifier
                    .size(80.dp)
                    .offset(bubbleX, bubbleY)
                    .graphicsLayer {
                        scaleX = scale.value
                        scaleY = scale.value
                        this.alpha = alpha.value
                    }
                    .clickable {
                        scope.launch {
                            // Animate scale and fade out
                            scale.animateTo(
                                targetValue = 0f,
                                animationSpec = tween(durationMillis = 300)
                            )
                            alpha.animateTo(
                                targetValue = 0f,
                                animationSpec = tween(durationMillis = 300)
                            )

                            // Hide bubble
                            bubbleVisible = false

                            // Reset for next spawn
                            scale.snapTo(1f)
                            alpha.snapTo(1f)
                        }
                    }
            )
        }
    }

    // Respawn logic
    LaunchedEffect(bubbleVisible) {
        if (!bubbleVisible) {
            delay(500) // wait before respawning

            // Bubble size
            val bubbleSize = 80.dp

            // Pick random coords within screen bounds (minus bubble size so it fits)
            bubbleX = Random.nextInt(0, (screenWidth - bubbleSize).value.toInt()).dp
            bubbleY = Random.nextInt(0, (screenHeight - bubbleSize).value.toInt()).dp

            bubbleVisible = true
        }
    }
}
