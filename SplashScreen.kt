package com.example.pinkc2.screens
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    onLoadingComplete: () -> Unit
) {
    // Animation states
    val scale = remember { Animatable(0.8f) }
    val alpha = remember { Animatable(0f) }
    val progress = remember { Animatable(0f) }
    val floatingOffsetY = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        // Start all animations
        launch {
            scale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }

        launch {
            alpha.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1000)
            )
        }

        launch {
            progress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 2000)
            )
        }

        launch {
            // Floating animation
            while (true) {
                floatingOffsetY.animateTo(
                    targetValue = -10f,
                    animationSpec = tween(durationMillis = 1500)
                )
                floatingOffsetY.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(durationMillis = 1500)
                )
            }
        }

        // Wait for 2.5 seconds then complete
        delay(2500)
        onLoadingComplete()
    }

    // Gradient background
    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFB6C1), // Light pink
            Color(0xFFFF69B4), // Hot pink
            Color(0xFFDB7093)  // Pale violet red
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient),
        contentAlignment = Alignment.Center
    ) {
        // Background decorative elements
        FloatingElements()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .scale(scale.value)
                .alpha(alpha.value)
                .offset(y = floatingOffsetY.value.dp)
        ) {
            // App Icon/Logo
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(Color.White, Color(0xFFFFF0F5))
                        )
                    )
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🌸",
                    fontSize = 48.sp,
                    modifier = Modifier.scale(1.2f)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // App Name
            Text(
                text = "PinkC2",
                fontSize = 42.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .alpha(0.9f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Tagline
            Text(
                text = "Your Period Tracking Companion",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White.copy(alpha = 0.9f),
                textAlign = TextAlign.Center,
                modifier = Modifier.alpha(alpha.value * 0.8f)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Loading Progress - FIXED LinearProgressIndicator
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 50.dp)
            ) {
                // Custom progress bar implementation
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.3f))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress.value)
                            .height(6.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Loading your wellness journey...",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.7f),
                    fontWeight = FontWeight.Normal
                )
            }
        }

        // Bottom decorative text
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp)
                .alpha(alpha.value * 0.6f)
        ) {
            Text(
                text = "Made with 💖 for women everywhere",
                fontSize = 12.sp,
                color = Color.White,
                fontWeight = FontWeight.Light
            )
        }
    }
}

@Composable
fun FloatingElements() {
    // Floating circles in background
    val floatingCircles = listOf(
        FloatingCircle(offset = Offset(0.1f, 0.2f), size = 60.dp, alpha = 0.1f),
        FloatingCircle(offset = Offset(0.8f, 0.1f), size = 40.dp, alpha = 0.15f),
        FloatingCircle(offset = Offset(0.2f, 0.7f), size = 80.dp, alpha = 0.08f),
        FloatingCircle(offset = Offset(0.7f, 0.8f), size = 50.dp, alpha = 0.12f),
        FloatingCircle(offset = Offset(0.9f, 0.6f), size = 30.dp, alpha = 0.2f),
    )

    floatingCircles.forEach { circle ->
        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(
                        x = circle.offset.x.dp * 360 - 30.dp,
                        y = circle.offset.y.dp * 360 - 30.dp
                    )
                    .size(circle.size)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = circle.alpha))
                    .blur(8.dp)
            )
        }
    }

    // Floating emojis
    val floatingEmojis = listOf(
        FloatingEmoji("💕", Offset(0.15f, 0.4f), 0.7f),
        FloatingEmoji("🌺", Offset(0.85f, 0.3f), 0.8f),
        FloatingEmoji("✨", Offset(0.25f, 0.9f), 0.6f),
        FloatingEmoji("🌟", Offset(0.75f, 0.7f), 0.9f),
    )

    floatingEmojis.forEach { emoji ->
        val floatAnim = remember { Animatable(0f) }

        LaunchedEffect(emoji) {
            while (true) {
                floatAnim.animateTo(
                    targetValue = -15f,
                    animationSpec = tween(durationMillis = 2000)
                )
                floatAnim.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(durationMillis = 2000)
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Text(
                text = emoji.symbol,
                fontSize = 24.sp,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(
                        x = emoji.offset.x.dp * 360 - 15.dp,
                        y = emoji.offset.y.dp * 360 + floatAnim.value.dp - 15.dp
                    )
                    .size(30.dp)
                    .alpha(emoji.alpha * 0.5f)
            )
        }
    }
}

data class FloatingCircle(
    val offset: Offset,
    val size: androidx.compose.ui.unit.Dp,
    val alpha: Float
)

data class FloatingEmoji(
    val symbol: String,
    val offset: Offset,
    val alpha: Float
)

// Alternative simpler version without progress bar issues
@Composable
fun SimpleElegantSplashScreen(
    onLoadingComplete: () -> Unit
) {
    val scale = remember { Animatable(0f) }
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        launch {
            scale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            )
        }
        launch {
            alpha.animateTo(1f, animationSpec = tween(durationMillis = 1500))
        }
        delay(2000)
        onLoadingComplete()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFF0F5), // Lavender blush
                        Color(0xFFFFB6C1), // Light pink
                        Color(0xFFFF69B4)  // Hot pink
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Simple decorative elements
        SimpleDecorations()

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .scale(scale.value)
                .alpha(alpha.value)
        ) {
            // Main logo container
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(Color.White, Color(0xFFFFF0F5))
                        )
                    )
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🌸",
                    fontSize = 56.sp,
                    modifier = Modifier.scale(1.3f)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // App name
            Text(
                text = "PinkC2",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF8B4789), // Deep pink/purple
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Track • Understand • Empower",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF8B4789).copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Pulsing dots loading indicator
            PulsingDotsLoader()
        }
    }
}

@Composable
fun SimpleDecorations() {
    // Simple decorative elements around the edges
    val decorations = listOf("🌺", "🌷", "💮", "🏵️")

    Box(modifier = Modifier.fillMaxSize()) {
        decorations.forEachIndexed { index, decoration ->
            Box(
                modifier = Modifier
                    .align(
                        when (index) {
                            0 -> Alignment.TopStart
                            1 -> Alignment.TopEnd
                            2 -> Alignment.BottomStart
                            else -> Alignment.BottomEnd
                        }
                    )
                    .padding(40.dp)
                    .alpha(0.3f)
            ) {
                Text(
                    text = decoration,
                    fontSize = 32.sp
                )
            }
        }
    }
}

@Composable
fun PulsingDotsLoader() {
    val dots = listOf("●", "●", "●")
    val alphas = List(3) { remember { Animatable(0.3f) } }

    LaunchedEffect(Unit) {
        while (true) {
            alphas.forEachIndexed { index, alpha ->
                launch {
                    delay(index * 200L)
                    alpha.animateTo(1f, animationSpec = tween(durationMillis = 400))
                    alpha.animateTo(0.3f, animationSpec = tween(durationMillis = 400))
                }
            }
            delay(600)
        }
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        dots.forEachIndexed { index, dot ->
            Text(
                text = dot,
                fontSize = 16.sp,
                color = Color(0xFF8B4789),
                modifier = Modifier.alpha(alphas[index].value)
            )
        }
    }
}