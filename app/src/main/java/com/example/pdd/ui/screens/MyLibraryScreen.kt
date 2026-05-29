package com.example.pdd.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.PlaylistPlay
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyLibraryScreen(navController: NavController) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var isGridView by remember { mutableStateOf(true) }
    val tabs = listOf("All", "Reading", "Read", "Want to Read", "DNF")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("My Library", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold, fontSize = 24.sp)
                        Spacer(Modifier.width(8.dp))
                        Surface(
                            color = Color(0xFFEEEDFE),
                            shape = CircleShape
                        ) {
                            Text(
                                "47",
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF3C3489)
                            )
                        }
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate("book_clubs") }) {
                        Icon(Icons.Default.Groups, contentDescription = "Book Clubs")
                    }
                    IconButton(onClick = { navController.navigate("shelves") }) {
                        Icon(Icons.Default.CollectionsBookmark, contentDescription = "Shelves")
                    }
                    IconButton(onClick = { navController.navigate("reading_list") }) {
                        Icon(Icons.AutoMirrored.Filled.PlaylistPlay, contentDescription = "Reading List")
                    }
                    IconButton(onClick = { isGridView = !isGridView }) {
                        Icon(if (isGridView) Icons.AutoMirrored.Filled.ViewList else Icons.Default.GridView, contentDescription = "Toggle View")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.AutoMirrored.Filled.Sort, contentDescription = "Sort")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFAF9F6))
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = Color(0xFF3C3489),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Book")
            }
        },
        containerColor = Color(0xFFFAF9F6)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent,
                contentColor = Color(0xFF3C3489),
                edgePadding = 16.dp,
                divider = {}
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, fontSize = 13.sp, fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium) }
                    )
                }
            }

            if (isGridView) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    items(12) {
                        LibraryBookGridItem(navController)
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(12) {
                        LibraryBookListItem(navController)
                    }
                }
            }
        }
    }
}

@Composable
fun LibraryBookGridItem(navController: NavController) {
    Column(modifier = Modifier.width(100.dp).clickable { navController.navigate("book_detail") }) {
        Box(
            modifier = Modifier
                .aspectRatio(2f / 3f)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFEEEDFE))
        ) {
            // Progress Overlay for currently reading
            CircularProgressIndicator(
                progress = { 0.65f },
                modifier = Modifier
                    .padding(8.dp)
                    .size(24.dp)
                    .align(Alignment.BottomEnd),
                color = Color(0xFFD4A843),
                trackColor = Color.White.copy(alpha = 0.3f),
                strokeWidth = 3.dp
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            "The Shadow of the Wind",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun LibraryBookListItem(navController: NavController) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clickable { navController.navigate("book_detail") }) {
        Box(
            modifier = Modifier
                .size(width = 50.dp, height = 75.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFFEEEDFE))
        )
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text("The Shadow of the Wind", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text("Carlos Ruiz Zafón", fontSize = 13.sp, color = Color.Gray)
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { 0.65f },
                modifier = Modifier.fillMaxWidth().height(4.dp).clip(CircleShape),
                color = Color(0xFFD4A843),
                trackColor = Color(0xFFFAF1D9)
            )
        }
        Spacer(Modifier.width(16.dp))
        Surface(
            color = Color(0xFFE8F5E9),
            shape = RoundedCornerShape(4.dp)
        ) {
            Text(
                "Reading",
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                fontSize = 10.sp,
                color = Color(0xFF1D9E75),
                fontWeight = FontWeight.Bold
            )
        }
    }
}
