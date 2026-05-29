package com.example.pdd.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun UserProfileScreen(navController: NavController) {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = Color(0xFFFAF9F6),
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("edit_profile") }, containerColor = Color(0xFF3C3489), contentColor = Color.White) {
                Icon(Icons.Default.Edit, contentDescription = "Edit Profile")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            ProfileHeader(navController)
            
            Column(modifier = Modifier.padding(16.dp)) {
                ReadingStatsRow()
                
                Spacer(Modifier.height(24.dp))
                
                Text("Currently Reading", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                CurrentlyReadingCard()
                
                Spacer(Modifier.height(24.dp))
                
                Text("Favourite Books", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                FavoriteBooksShelf()
                
                Spacer(Modifier.height(24.dp))
                
                Text("Recent Activity", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                repeat(3) {
                    SimpleActivityItem()
                }
            }
        }
    }
}

@Composable
fun ProfileHeader(navController: NavController) {
    Box(modifier = Modifier.fillMaxWidth().height(220.dp)) {
        // Banner
        Box(modifier = Modifier.fillMaxWidth().height(160.dp).background(Color(0xFFEEEDFE))) {
            // Placeholder for illustration
            Icon(Icons.Default.AutoStories, contentDescription = null, modifier = Modifier.align(Alignment.Center).size(64.dp), tint = Color(0xFF3C3489).copy(alpha = 0.2f))
        }
        
        // Avatar and Info
        Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(start = 16.dp)
        ) {
            Surface(
                modifier = Modifier.size(100.dp),
                shape = CircleShape,
                border = BorderStroke(4.dp, Color(0xFFFAF9F6)),
                color = Color(0xFFD1C4E9)
            ) { }
            
            Spacer(Modifier.height(8.dp))
            
            Text("Sophia Reed", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF26215C))
            Text("@sophia_reads", fontSize = 14.sp, color = Color.Gray)
            Text("Getting lost in fictional worlds one page at a time. ☕📖", fontSize = 13.sp, modifier = Modifier.padding(top = 4.dp))
        }

        IconButton(
            onClick = { navController.navigate("ai_settings") },
            modifier = Modifier.align(Alignment.TopEnd).padding(16.dp)
        ) {
            Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color(0xFF3C3489))
        }
    }
}

@Composable
fun ReadingStatsRow() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ) {
        StatBlock("47", "Books Read")
        StatBlock("1.2k", "Followers")
        StatBlock("438", "Following")
    }
}

@Composable
fun StatBlock(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable { }) {
        Text(value, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF3C3489))
        Text(label, fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
fun CurrentlyReadingCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(width = 60.dp, height = 90.dp).clip(RoundedCornerShape(4.dp)).background(Color(0xFFEEEDFE)))
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Circe", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("Madeline Miller", fontSize = 14.sp, color = Color.Gray)
                Spacer(Modifier.height(12.dp))
                LinearProgressIndicator(progress = { 0.72f }, modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape), color = Color(0xFFD4A843), trackColor = Color(0xFFFAF1D9))
            }
            Spacer(Modifier.width(16.dp))
            Box(contentAlignment = Alignment.Center) {
                CircularProgressIndicator(progress = { 0.72f }, modifier = Modifier.size(40.dp), strokeWidth = 4.dp, color = Color(0xFFD4A843), trackColor = Color(0xFFFAF1D9))
                Text("72%", fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun FavoriteBooksShelf() {
    LazyRow(
        contentPadding = PaddingValues(vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(5) {
            Box(modifier = Modifier.size(width = 90.dp, height = 135.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFEEEDFE)).clickable { })
        }
    }
}

@Composable
fun SimpleActivityItem() {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(Color(0xFFF5F5F5)), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF1D9E75), modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(16.dp))
        Column {
            Text("Finished 'The Starless Sea'", fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Text("3 days ago • Shared to Feed", fontSize = 12.sp, color = Color.Gray)
        }
    }
}
