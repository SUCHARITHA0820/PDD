package com.example.pdd.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingStatsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reading Insights", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate("reading_goals") }) {
                        Icon(Icons.Default.TrackChanges, contentDescription = "Goals")
                    }
                    IconButton(onClick = { navController.navigate("achievements") }) {
                        Icon(Icons.Default.EmojiEvents, contentDescription = "Achievements")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFAF9F6))
            )
        },
        containerColor = Color(0xFFFAF9F6)
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // 2x2 Metric Grid
            item {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        StatCard("Books Read", "12", "this year", Icons.Default.MenuBook, Modifier.weight(1f))
                        StatCard("Pages Read", "3,847", "total", Icons.Default.AutoStories, Modifier.weight(1f))
                    }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                        StatCard("Current Streak", "14", "days", Icons.Default.LocalFireDepartment, Modifier.weight(1f), accentColor = Color(0xFFFF9800))
                        StatCard("Avg Session", "34", "min", Icons.Default.Timer, Modifier.weight(1f))
                    }
                }
            }

            // GitHub-style Calendar Heatmap
            item {
                Column {
                    Text("Daily Activity", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF26215C))
                    Spacer(Modifier.height(16.dp))
                    HeatmapCalendar()
                }
            }

            // Pages per Day Bar Chart
            item {
                Column {
                    Text("Pages per Day (last 30 days)", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF26215C))
                    Spacer(Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                            .background(Color.White, RoundedCornerShape(16.dp))
                            .padding(16.dp),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            val bars = listOf(40, 60, 30, 80, 50, 90, 70, 45, 65, 85, 35, 75)
                            bars.forEach { height ->
                                Box(
                                    modifier = Modifier
                                        .width(16.dp)
                                        .fillMaxHeight(height / 100f)
                                        .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                        .background(Color(0xFF3C3489))
                                )
                            }
                        }
                    }
                }
            }

            // AI Narrative Summary
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEDFE)),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color(0xFF3C3489), modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("AI Year in Books", fontWeight = FontWeight.Bold, color = Color(0xFF3C3489))
                        }
                        Spacer(Modifier.height(12.dp))
                        Text(
                            "You've become more drawn to literary fiction this year, especially post-colonial narratives. Your reading pace has increased by 15% since March, and you're most consistent during late-night sessions.",
                            fontSize = 14.sp,
                            color = Color(0xFF534AB7),
                            lineHeight = 22.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(label: String, value: String, subLabel: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, accentColor: Color = Color(0xFF3C3489)) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, contentDescription = null, tint = accentColor, modifier = Modifier.size(24.dp))
            Spacer(Modifier.height(12.dp))
            Text(value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF26215C))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(label, fontSize = 12.sp, color = Color.Gray)
                Spacer(Modifier.width(4.dp))
                Text(subLabel, fontSize = 10.sp, color = Color.LightGray)
            }
        }
    }
}

@Composable
fun HeatmapCalendar() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        repeat(7) { // 7 days of week
            Row(modifier = Modifier.padding(vertical = 2.dp)) {
                repeat(20) { // 20 weeks shown
                    val intensity = (0..3).random()
                    val color = when(intensity) {
                        0 -> Color(0xFFF0F0F0) // Gray
                        1 -> Color(0xFFFFF8E1) // Light Amber
                        2 -> Color(0xFFFFD54F) // Medium Amber
                        else -> Color(0xFFFF8F00) // Deep Amber
                    }
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 2.dp)
                            .size(12.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(color)
                    )
                }
            }
        }
    }
}
