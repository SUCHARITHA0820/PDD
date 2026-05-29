package com.example.pdd.ui.screens

import android.util.Log
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.automirrored.filled.LibraryBooks
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun OnboardingCarouselScreen(navController: NavController) {

    // DATA MODEL:
    data class OnboardingSlide(
        val bgColor: Color,
        val icon: ImageVector,
        val headline: String,
        val subtitle: String
    )
    val slides = listOf(
        OnboardingSlide(
            Color(0xFF26215C),
            Icons.Default.AutoStories,
            "Books that find you",
            "Our AI learns your taste and surfaces the perfect read."
        ),
        OnboardingSlide(
            Color(0xFF085041),
            Icons.AutoMirrored.Filled.Chat,
            "Your AI reading partner",
            "Chat about chapters, get summaries, explore themes."
        ),
        OnboardingSlide(
            Color(0xFF633806),
            Icons.Default.Psychology,
            "Read smarter, not harder",
            "Insights, context and deep dives — always at hand."
        ),
        OnboardingSlide(
            Color(0xFF712B13),
            Icons.AutoMirrored.Filled.LibraryBooks,
            "Your library, your world",
            "Track every book, hit every goal."
        )
    )

    // STATE:
    val pagerState = rememberPagerState(pageCount = { slides.size })
    val scope = rememberCoroutineScope()
    val currentSlide = slides[pagerState.currentPage]

    val animatedBgColor by animateColorAsState(
        targetValue = currentSlide.bgColor,
        animationSpec = tween(400),
        label = "bgColor"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(animatedBgColor)
            .systemBarsPadding()
    ) {
        // TOP BAR:
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.TopEnd
        ) {
            TextButton(onClick = { 
                Log.d("Navigation", "Skip clicked")
                navController.navigate("signup") 
            }) {
                Text(
                    text = "Skip",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 14.sp
                )
            }
        }

        // PAGER CONTENT:
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = slides[page].icon,
                    contentDescription = null,
                    modifier = Modifier.size(200.dp),
                    tint = Color.White.copy(alpha = 0.9f)
                )
                
                Spacer(modifier = Modifier.height(48.dp))
                
                Text(
                    text = slides[page].headline,
                    fontSize = 28.sp,
                    fontFamily = PlayfairDisplay,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = slides[page].subtitle,
                    fontSize = 15.sp,
                    color = Color.White.copy(0.75f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }
        }

        // BOTTOM CONTROLS:
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 64.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Row of dot indicators:
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(slides.size) { i ->
                    val isSelected = pagerState.currentPage == i
                    val width by animateDpAsState(
                        targetValue = if (isSelected) 24.dp else 8.dp,
                        animationSpec = tween(300),
                        label = "dotWidth"
                    )
                    
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 3.dp)
                            .size(width = width, height = 8.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(if (isSelected) Color.White else Color.White.copy(0.35f))
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = {
                    if (pagerState.currentPage < slides.size - 1) {
                        Log.d("Navigation", "Next clicked: current page ${pagerState.currentPage}")
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    } else {
                        Log.d("Navigation", "Get Started clicked")
                        navController.navigate("signup")
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = currentSlide.bgColor
                ),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .height(56.dp)
                    .fillMaxWidth(0.6f)
            ) {
                Text(
                    text = if (pagerState.currentPage == slides.size - 1) "Get Started" else "Next →",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }
    }
}
