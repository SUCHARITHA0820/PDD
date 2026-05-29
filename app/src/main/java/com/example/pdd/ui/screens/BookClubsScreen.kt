package com.example.pdd.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookClubsScreen(navController: NavController) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("My Clubs", "Discover Clubs")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Book Clubs", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Open Search */ }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFAF9F6))
            )
        },
        floatingActionButton = {
            if (selectedTab == 0) {
                FloatingActionButton(
                    onClick = { /* Create Club */ },
                    containerColor = Color(0xFF3C3489),
                    contentColor = Color.White
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Create Club")
                }
            }
        },
        containerColor = Color(0xFFFAF9F6)
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues)) {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent,
                contentColor = Color(0xFF3C3489),
                divider = {}
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, fontSize = 14.sp, fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium) }
                    )
                }
            }

            if (selectedTab == 0) {
                MyClubsTab(navController)
            } else {
                DiscoverClubsTab(navController)
            }
        }
    }
}

@Composable
fun MyClubsTab(navController: NavController) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(4) {
            ClubCard(navController)
        }
    }
}

@Composable
fun ClubCard(navController: NavController) {
    Card(
        onClick = { navController.navigate("club_detail") },
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .size(width = 80.dp, height = 120.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFEEEDFE))
            )
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Midnight Readers", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF26215C))
                Text("Currently: The Midnight Library", fontSize = 13.sp, color = Color.Gray, maxLines = 1, overflow = TextOverflow.Ellipsis)
                
                Spacer(Modifier.height(12.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    MemberAvatars()
                    Spacer(Modifier.width(8.dp))
                    Text("+12 more", fontSize = 12.sp, color = Color.Gray)
                }

                Spacer(Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Event,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp),
                        tint = Color(0xFFD4A843)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("Next meeting: Oct 24", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                }
            }
            
            Column(horizontalAlignment = Alignment.End) {
                Surface(
                    color = Color(0xFFF44336),
                    shape = CircleShape
                ) {
                    Text(
                        "3",
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun MemberAvatars() {
    Row {
        repeat(3) { index ->
            Surface(
                modifier = Modifier
                    .size(28.dp)
                    .offset(x = (index * -8).dp),
                shape = CircleShape,
                border = BorderStroke(2.dp, Color.White),
                color = Color(0xFFD1C4E9)
            ) { }
        }
    }
}

@Composable
fun DiscoverClubsTab(navController: NavController) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Trending Genres", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(bottom = 12.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(listOf("Fantasy", "Sci-Fi", "Classic", "Mystery", "Non-Fiction")) { genre ->
                SuggestionChip(
                    onClick = { },
                    label = { Text(genre) },
                    shape = CircleShape
                )
            }
        }
        
        Spacer(Modifier.height(24.dp))
        
        Text("Public Clubs", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(bottom = 12.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items(5) {
                DiscoverClubItem()
            }
        }
    }
}

@Composable
fun DiscoverClubItem() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(50.dp).clip(CircleShape).background(Color(0xFFEEEDFE)), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Groups, contentDescription = null, tint = Color(0xFF3C3489))
        }
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("Classic Book Worms", fontWeight = FontWeight.Bold)
            Text("842 members • Daily discussion", fontSize = 12.sp, color = Color.Gray)
        }
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEEEDFE), contentColor = Color(0xFF3C3489)),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Join", fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}
