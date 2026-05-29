package com.example.pdd.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingTimerScreen(navController: NavController) {
    var isRunning by remember { mutableStateOf(false) }
    var seconds by remember { mutableIntStateOf(1421) } // 23:41

    LaunchedEffect(isRunning) {
        while (isRunning) {
            delay(1000)
            seconds++
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reading Session", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFAF9F6))
            )
        },
        containerColor = Color(0xFFFAF9F6)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))

            // Timer Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1B2E)),
                shape = RoundedCornerShape(32.dp)
            ) {
                Column(
                    modifier = Modifier.padding(32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    TimerRing(seconds)
                    
                    Spacer(Modifier.height(24.dp))
                    
                    Text("The Brothers Karamazov", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("Chapter 14: The Grand Inquisitor", color = Color.White.copy(alpha = 0.6f), fontSize = 13.sp)
                    
                    Spacer(Modifier.height(32.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { seconds = 0 }) {
                            Icon(Icons.Default.Refresh, contentDescription = "Reset", tint = Color.White)
                        }
                        
                        LargeIconButton(
                            onClick = { isRunning = !isRunning },
                            icon = if (isRunning) Icons.Default.Pause else Icons.Default.PlayArrow,
                            containerColor = Color(0xFFFFD54F)
                        )
                        
                        IconButton(onClick = { /* End Session */ }) {
                            Icon(Icons.Default.Stop, contentDescription = "Stop", tint = Color.White)
                        }
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            // Metrics Row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                MetricItem("Pages Read", "12", Icons.Default.MenuBook, Modifier.weight(1f))
                MetricItem("WPM", "245", Icons.Default.Speed, Modifier.weight(1f))
                MetricItem("Streak", "14d", Icons.Default.LocalFireDepartment, Modifier.weight(1f))
            }

            Spacer(Modifier.height(40.dp))

            // Session Log
            Text(
                "Today's Activity",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1B2E)
            )
            Spacer(Modifier.height(16.dp))
            SessionTimeline()

            Spacer(Modifier.weight(1f))
            
            // AI Goal Suggestion
            AiGoalCard()
            
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
fun TimerRing(seconds: Int) {
    val minutesStr = (seconds / 60).toString().padStart(2, '0')
    val secondsStr = (seconds % 60).toString().padStart(2, '0')
    
    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(200.dp)) {
        Canvas(modifier = Modifier.size(200.dp)) {
            drawCircle(
                color = Color.White.copy(alpha = 0.1f),
                style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
            )
            drawArc(
                color = Color(0xFFFFD54F),
                startAngle = -90f,
                sweepAngle = (seconds % 3600) / 3600f * 360f,
                useCenter = false,
                style = Stroke(width = 8.dp.toPx(), cap = StrokeCap.Round)
            )
        }
        Text(
            text = "$minutesStr:$secondsStr",
            fontSize = 42.sp,
            fontWeight = FontWeight.Black,
            color = Color.White,
            fontFamily = PlayfairDisplay
        )
    }
}

@Composable
fun LargeIconButton(onClick: () -> Unit, icon: androidx.compose.ui.graphics.vector.ImageVector, containerColor: Color) {
    Surface(
        onClick = onClick,
        modifier = Modifier.size(64.dp),
        shape = CircleShape,
        color = containerColor
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = Color(0xFF1A1B2E), modifier = Modifier.size(32.dp))
        }
    }
}

@Composable
fun MetricItem(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = null, tint = Color(0xFF3C3489), modifier = Modifier.size(20.dp))
            Spacer(Modifier.height(8.dp))
            Text(value, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1A1B2E))
            Text(label, fontSize = 10.sp, color = Color.Gray)
        }
    }
}

@Composable
fun SessionTimeline() {
    val sessions = listOf(15, 25, 10, 30, 20)
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(sessions) { duration ->
            Box(
                modifier = Modifier
                    .width(40.dp)
                    .height(duration.dp * 2)
                    .clip(RoundedCornerShape(4.dp))
                    .background(if (duration > 20) Color(0xFFFFD54F) else Color(0xFF3C3489).copy(alpha = 0.3f))
            )
        }
    }
}

@Composable
fun AiGoalCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEDFE)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color(0xFF3C3489))
            Spacer(Modifier.width(16.dp))
            Text(
                "Great session! You covered Chapter 14. At this pace, you'll finish in 4 days.",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF3C3489)
            )
        }
    }
}
