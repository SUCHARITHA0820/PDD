package com.example.pdd.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FriendFeedScreen(navController: NavController) {
    val creamColor = Color(0xFFFFFDF9)
    val coralColor = Color(0xFFFF8A80).copy(alpha = 0.1f)
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Community", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { }) { Icon(Icons.Outlined.PersonAdd, contentDescription = "Add Friends") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = creamColor)
            )
        },
        containerColor = creamColor
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item {
                StoriesRow()
                Spacer(Modifier.height(8.dp))
            }
            
            items(1) {
                ActivityCard(
                    name = "Sarah Miller",
                    action = "just started reading",
                    bookTitle = "The Seven Husbands of Evelyn Hugo",
                    time = "2h ago",
                    navController = navController
                )
            }
            
            item {
                AISuggestionCard(navController)
            }
            
            items(1) {
                QuoteActivityCard()
            }
            
            item {
                DiscoverReadersSection()
            }
            
            items(2) {
                ActivityCard(
                    name = "James Chen",
                    action = "finished reading",
                    bookTitle = "Project Hail Mary",
                    time = "5h ago",
                    navController = navController
                )
            }
        }
    }
}

@Composable
fun StoriesRow() {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.padding(vertical = 12.dp)
    ) {
        items(6) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .border(2.dp, Color(0xFFFF8A80), CircleShape)
                        .padding(3.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFEEEDFE))
                )
                Spacer(Modifier.height(4.dp))
                Text("Sarah", fontSize = 11.sp, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
fun ActivityCard(name: String, action: String, bookTitle: String, time: String, navController: NavController) {
    Card(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp).clickable { navController.navigate("book_detail") },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(Color(0xFFD1C4E9)))
                Spacer(Modifier.width(12.dp))
                Column {
                    Row {
                        Text(name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Spacer(Modifier.width(4.dp))
                        Text(action, fontSize = 14.sp, color = Color.Gray)
                    }
                    Text(time, fontSize = 11.sp, color = Color.LightGray)
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            Row {
                Box(modifier = Modifier.size(width = 60.dp, height = 90.dp).clip(RoundedCornerShape(4.dp)).background(Color(0xFFEEEDFE)))
                Spacer(Modifier.width(16.dp))
                Column {
                    Text(bookTitle, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text("by Taylor Jenkins Reid", fontSize = 13.sp, color = Color.Gray)
                }
            }
            
            Spacer(Modifier.height(16.dp))
            
            Divider(color = Color(0xFFF0F0F0))
            
            Row(modifier = Modifier.padding(top = 8.dp)) {
                TextButton(onClick = { }, contentPadding = PaddingValues(horizontal = 8.dp)) {
                    Icon(
                        Icons.Outlined.FavoriteBorder,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("Like", fontSize = 13.sp)
                }
                TextButton(onClick = { }, contentPadding = PaddingValues(horizontal = 8.dp)) {
                    Icon(
                        Icons.Outlined.ChatBubbleOutline,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("Comment", fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
fun QuoteActivityCard() {
    Card(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(Color(0xFFBBDEFB)))
                Spacer(Modifier.width(12.dp))
                Text("Meera", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(" highlighted a quote", fontSize = 14.sp, color = Color.Gray)
            }
            
            Spacer(Modifier.height(16.dp))
            
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFAF1D9)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Icon(Icons.Default.FormatQuote, contentDescription = null, tint = Color(0xFFD4A843), modifier = Modifier.size(24.dp))
                    Text(
                        "I am no bird; and no net ensnares me: I am a free human being with an independent will.",
                        fontFamily = PlayfairDisplay,
                        fontStyle = FontStyle.Italic,
                        fontSize = 16.sp,
                        color = Color(0xFF5D4037),
                        lineHeight = 24.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text("— Jane Eyre, Charlotte Brontë", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF8D6E63))
                }
            }
            
            Spacer(Modifier.height(12.dp))
            Row {
                TextButton(onClick = { }) { Text("Like", fontSize = 13.sp) }
                TextButton(onClick = { }) { Text("Comment", fontSize = 13.sp) }
            }
        }
    }
}

@Composable
fun AISuggestionCard(navController: NavController) {
    Card(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp).clickable { navController.navigate("book_detail") },
        colors = CardDefaults.cardColors(containerColor = Color(0xFF3C3489)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color(0xFFFFD700), modifier = Modifier.size(32.dp))
            Spacer(Modifier.width(16.dp))
            Text(
                "You and Meera are both into dark literary fiction. Try 'The Secret History' together.",
                color = Color.White,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun DiscoverReadersSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Discover Readers", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF26215C))
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(3) {
                ReaderSuggestionItem()
            }
        }
    }
}

@Composable
fun ReaderSuggestionItem() {
    Card(
        modifier = Modifier.width(120.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFF0F0F0))
    ) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(modifier = Modifier.size(48.dp).clip(CircleShape).background(Color(0xFFEEEEEE)))
            Spacer(Modifier.height(8.dp))
            Text("Elena R.", fontWeight = FontWeight.Bold, fontSize = 13.sp)
            
            Surface(
                color = Color(0xFFE8F5E9),
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.padding(vertical = 4.dp)
            ) {
                Text("92% Match", modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp), fontSize = 10.sp, color = Color(0xFF2E7D32), fontWeight = FontWeight.Bold)
            }
            
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(28.dp),
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3C3489))
            ) {
                Text("Follow", fontSize = 11.sp)
            }
        }
    }
}
