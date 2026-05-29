package com.example.pdd.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
fun ShelvesScreen(navController: NavController) {
    val prebuiltShelves = listOf("Currently Reading", "Favourites", "Want to Read")
    val userShelves = listOf("Summer 2024", "Deep Sci-Fi", "To Re-read")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Shelves", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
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
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Text("Standard Shelves", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
            }
            items(prebuiltShelves) { shelf ->
                ShelfCard(shelf)
            }
            
            item {
                Spacer(Modifier.height(8.dp))
                Text("Your Collections", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
            }
            items(userShelves) { shelf ->
                ShelfCard(shelf)
            }
            
            item {
                Card(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFEEEDFE)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Add, contentDescription = null, tint = Color(0xFF3C3489))
                            Spacer(Modifier.width(8.dp))
                            Text("Create New Shelf", fontWeight = FontWeight.Bold, color = Color(0xFF3C3489))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ShelfCard(name: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            // Book Collage Placeholder
            Box(modifier = Modifier.size(80.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFEEEDFE))) {
                Icon(Icons.Default.Collections, contentDescription = null, modifier = Modifier.align(Alignment.Center), tint = Color(0xFF3C3489).copy(alpha = 0.3f))
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(name, fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF26215C))
                Text("12 books", fontSize = 13.sp, color = Color.Gray)
            }
            IconButton(onClick = { }) {
                Icon(Icons.Default.Share, contentDescription = "Share", tint = Color.Gray, modifier = Modifier.size(20.dp))
            }
        }
    }
}
