package com.example.labsheet10.ui.screens.splash

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.labsheet10.ui.theme.AppColors
import com.example.labsheet10.ui.theme.AppTypography
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateToLogin: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "particles")
    val logoScale by animateFloatAsState(
        targetValue = 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "logoScale"
    )
    val logoRotation by animateFloatAsState(
        targetValue = 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "logoRotation"
    )

    var taglineVisible by remember { mutableStateOf(false) }
    val taglineAlpha by animateFloatAsState(
        targetValue = if (taglineVisible) 1f else 0f,
        animationSpec = tween(1000, easing = LinearOutSlowInEasing),
        label = "taglineAlpha"
    )
    val taglineBlur by animateFloatAsState(
        targetValue = if (taglineVisible) 0f else 20f,
        animationSpec = tween(1000),
        label = "taglineBlur"
    )

    val particles = remember { List(15) { ParticleData() } }

    LaunchedEffect(Unit) {
        delay(600)
        taglineVisible = true
        delay(1900)
        onNavigateToLogin()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.SplashGradient),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            particles.forEach { particle ->
                drawCircle(
                    color = Color.White.copy(alpha = 0.1f),
                    radius = particle.radius,
                    center = androidx.compose.ui.geometry.Offset(
                        x = particle.x * size.width,
                        y = particle.y * size.height
                    )
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .graphicsLayer {
                        rotationY = logoRotation
                        scaleX = logoScale
                        scaleY = logoScale
                    }
                    .background(AppColors.PrimaryGradient, RoundedCornerShape(24.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "E",
                    style = AppTypography.Display.copy(fontSize = 64.sp),
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Premium Shopping",
                style = AppTypography.Heading,
                modifier = Modifier
                    .alpha(taglineAlpha)
                    .blur(taglineBlur.dp)
            )
        }
    }
}

private data class ParticleData(
    val x: Float = (0..100).random() / 100f,
    val y: Float = (0..100).random() / 100f,
    val radius: Float = (5..20).random().toFloat()
)
