package com.example.pdd.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingGoalsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reading Goals", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(24.dp),
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            // Annual Goal Hero
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(240.dp)) {
                        CircularProgressIndicator(
                            progress = { 0.5f },
                            modifier = Modifier.fillMaxSize(),
                            color = Color(0xFF3C3489),
                            trackColor = Color(0xFFFFD54F),
                            strokeWidth = 16.dp,
                            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                        )
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("12 of 24", fontSize = 32.sp, fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold, color = Color(0xFF26215C))
                            Text("books", fontSize = 16.sp, color = Color.Gray)
                            Text("50% complete", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF3C3489))
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    Text("182 days remaining", fontSize = 12.sp, color = Color.Gray)
                }
            }

            // Monthly Bar Chart
            item {
                Column {
                    Text("Books per Month", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF26215C))
                    Spacer(Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            val data = listOf(2, 1, 3, 2, 4, 0)
                            data.forEach { count ->
                                Box(
                                    modifier = Modifier
                                        .width(32.dp)
                                        .fillMaxHeight(count / 5f)
                                        .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                        .background(Color(0xFFFFD54F))
                                )
                            }
                        }
                        // Goal Line
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = (2 / 5f * 120).dp)
                                .height(1.dp)
                                .background(Color(0xFF3C3489).copy(alpha = 0.3f))
                        )
                    }
                }
            }

            // AI Coach Card
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color(0xFFFBC02D), modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("AI Goal Coach", fontWeight = FontWeight.Bold, color = Color(0xFFFBC02D))
                        }
                        Spacer(Modifier.height(12.dp))
                        Text(
                            "You're 1 book behind pace. To hit your goal, read 2 books in July. PageMind can find short reads for you.",
                            fontSize = 14.sp,
                            color = Color(0xFF5D4037)
                        )
                        Spacer(Modifier.height(16.dp))
                        Button(
                            onClick = { },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFBC02D), contentColor = Color(0xFF5D4037)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Find short reads", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
