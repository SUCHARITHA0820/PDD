package com.example.pdd.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AchievementsScreen(navController: NavController) {
    val badges = listOf(
        BadgeData("Night Owl", "Read after midnight", Icons.Default.NightsStay, Color(0xFFFF9800), true),
        BadgeData("Speed Reader", "Finished a book in 1 day", Icons.Default.Bolt, Color(0xFF2196F3), true),
        BadgeData("Genre Hopper", "5 genres in a month", Icons.Default.Map, Color(0xFF4CAF50), true),
        BadgeData("Annotator", "100 highlights", Icons.Default.Create, Color(0xFFE91E63), false, 0.75f),
        BadgeData("Early Bird", "Read before 7 AM", Icons.Default.WbSunny, Color(0xFFFFC107), false, 0.2f),
        BadgeData("Marathoner", "Read for 3 hours straight", Icons.Default.Timer, Color(0xFF9C27B0), false, 0.5f)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Achievements", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    Surface(
                        modifier = Modifier.padding(end = 16.dp),
                        color = Color(0xFF3C3489),
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFD54F), modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("2,450 XP", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        }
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
                .padding(horizontal = 24.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            // XP Level Bar
            Column {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Level 14", fontWeight = FontWeight.Bold, color = Color(0xFF26215C))
                    Text("550 XP to Level 15", fontSize = 12.sp, color = Color.Gray)
                }
                Spacer(Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { 0.7f },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                    color = Color(0xFF3C3489),
                    trackColor = Color(0xFFEEEDFE)
                )
            }

            Spacer(Modifier.height(32.dp))

            Text("Your Badges", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF26215C))
            Spacer(Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(badges) { badge ->
                    BadgeItem(badge)
                }
            }
        }
    }
}

data class BadgeData(
    val name: String,
    val description: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val color: Color,
    val earned: Boolean,
    val progress: Float = 1f
)

@Composable
fun BadgeItem(badge: BadgeData) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            modifier = Modifier.size(72.dp),
            shape = CircleShape,
            color = if (badge.earned) badge.color.copy(alpha = 0.15f) else Color(0xFFF5F5F5),
            border = if (badge.earned) androidx.compose.foundation.BorderStroke(2.dp, badge.color) else null
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    badge.icon,
                    contentDescription = null,
                    tint = if (badge.earned) badge.color else Color.LightGray,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(badge.name, fontSize = 12.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = if (badge.earned) Color(0xFF26215C) else Color.Gray)
        if (!badge.earned) {
            Spacer(Modifier.height(4.dp))
            LinearProgressIndicator(
                progress = { badge.progress },
                modifier = Modifier.width(48.dp).height(3.dp).clip(CircleShape),
                color = Color.LightGray,
                trackColor = Color(0xFFF0F0F0)
            )
        }
    }
}
