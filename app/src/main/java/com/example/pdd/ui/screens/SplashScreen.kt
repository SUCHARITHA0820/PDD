package com.example.pdd.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pdd.R
import kotlinx.coroutines.delay

val provider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = R.array.com_google_android_gms_fonts_certs
)

val PlayfairDisplayFont = GoogleFont("Playfair Display")

val PlayfairDisplay = FontFamily(
    Font(googleFont = PlayfairDisplayFont, fontProvider = provider, weight = FontWeight.Bold)
)

@Composable
fun SplashScreen(navController: NavController) {
    val infiniteTransition = rememberInfiniteTransition(label = "glow")
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.08f,
        targetValue = 0.22f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glowAlpha"
    )

    var startAnimation by remember { mutableStateOf(false) }
    val progress by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 2400),
        label = "progress"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2500L)
        navController.navigate("onboarding_carousel") {
            popUpTo("splash") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1208))
            .systemBarsPadding()
    ) {
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Book Illustration
            Canvas(modifier = Modifier.size(300.dp, 200.dp)) {
                val width = size.width
                val height = size.height

                // Glow
                drawCircle(
                    color = Color(0xFFD4A843),
                    radius = 120.dp.toPx(),
                    center = center,
                    alpha = glowAlpha
                )

                val bookColor = Color(0xFF2C1F0A)
                
                // Left Page
                val leftPath = Path().apply {
                    moveTo(width * 0.5f, height * 0.2f)
                    quadraticTo(width * 0.3f, height * 0.15f, width * 0.1f, height * 0.25f)
                    lineTo(width * 0.1f, height * 0.85f)
                    quadraticTo(width * 0.3f, height * 0.75f, width * 0.5f, height * 0.8f)
                    close()
                }
                drawPath(leftPath, bookColor)

                // Right Page
                val rightPath = Path().apply {
                    moveTo(width * 0.5f, height * 0.2f)
                    quadraticTo(width * 0.7f, height * 0.15f, width * 0.9f, height * 0.25f)
                    lineTo(width * 0.9f, height * 0.85f)
                    quadraticTo(width * 0.7f, height * 0.75f, width * 0.5f, height * 0.8f)
                    close()
                }
                drawPath(rightPath, bookColor)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "PageMind",
                fontFamily = PlayfairDisplay,
                fontSize = 36.sp,
                color = Color(0xFFF5EDD6),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "AI Reading Companion",
                fontSize = 13.sp,
                color = Color(0xFF9C8B74),
                letterSpacing = 2.sp,
                fontWeight = FontWeight.Normal
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp)
        ) {
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .width(160.dp)
                    .height(2.dp),
                color = Color(0xFFD4A843),
                trackColor = Color(0xFF3D2B0F)
            )
        }
    }
}
