package com.example.mora.ui.screens

import androidx.compose.ui.platform.LocalConfiguration

//import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
//import androidx.compose.ui.draw.scale
//import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random


@Composable
fun BubbleScreen() {

    var bubbleX by remember { mutableStateOf(100.dp) }
    var bubbleY by remember { mutableStateOf(200.dp) }
    var bubbleVisible by remember { mutableStateOf(true) }

    // To get the screen size (in dp)
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp.dp
    val screenHeight = configuration.screenHeightDp.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        if (bubbleVisible) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .offset(bubbleX, bubbleY)
                    .clip(CircleShape)
                    .background(Color(0xFF6EC6FF))
                    .clickable {
                        bubbleVisible = false
                    }
            )
        }
    }

    // Respawn logic (now screen-aware)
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
