package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AppBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(androidx.compose.material3.MaterialTheme.colorScheme.background)
    ) {
        // Top Left Blur
        Box(
            modifier = Modifier
                .size(320.dp)
                .offset(x = (-80).dp, y = (-80).dp)
                .background(Color(0x4D4F46E5), shape = CircleShape) // indigo-600/30
                .blur(radius = 100.dp)
        )

        // Bottom Right Blur
        Box(
            modifier = Modifier
                .size(320.dp)
                .align(androidx.compose.ui.Alignment.BottomEnd)
                .offset(x = 80.dp, y = 80.dp)
                .background(Color(0x3306B6D4), shape = CircleShape) // cyan-500/20
                .blur(radius = 100.dp)
        )

        // App Content
        content()
    }
}
