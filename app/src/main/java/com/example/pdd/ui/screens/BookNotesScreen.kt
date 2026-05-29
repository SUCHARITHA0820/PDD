package com.example.pdd.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BookNotesScreen(navController: NavController) {
    var noteText by remember { mutableStateOf("") }
    var expandedNotes by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notes — Dune", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Share, contentDescription = "Export")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFAF9F6))
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { },
                containerColor = Color(0xFF3C3489),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.FileDownload, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Export PDF")
            }
        },
        containerColor = Color(0xFFFAF9F6)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Note Editor (60%)
            Column(
                modifier = Modifier
                    .weight(0.6f)
                    .fillMaxWidth()
                    .padding(16.dp)
                    .background(Color.White, RoundedCornerShape(16.dp))
                    .border(1.dp, Color(0xFFEEEDFE), RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                // Formatting Toolbar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(onClick = { }) { Icon(Icons.Default.FormatBold, contentDescription = "Bold") }
                    IconButton(onClick = { }) { Icon(Icons.Default.FormatItalic, contentDescription = "Italic") }
                    IconButton(onClick = { }) { Icon(Icons.Default.FormatListBulleted, contentDescription = "List") }
                    IconButton(onClick = { }) { Icon(Icons.Default.FormatSize, contentDescription = "Heading") }
                }
                
                TextField(
                    value = noteText,
                    onValueChange = { noteText = it },
                    placeholder = { 
                        Text(
                            "Write your thoughts…", 
                            fontFamily = PlayfairDisplay, 
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                            color = Color.LightGray
                        ) 
                    },
                    modifier = Modifier.fillMaxSize(),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
            }

            // Link & Meta section
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Link to:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SuggestionChip(onClick = { }, label = { Text("Chapter 5") })
                    SuggestionChip(onClick = { }, label = { Text("Page 124-126") })
                    SuggestionChip(onClick = { }, label = { Text("Add Highlight +", color = Color(0xFF3C3489)) })
                }
                
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = "",
                    onValueChange = { },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Add tags (e.g. #themes, #character-arc)") },
                    shape = RoundedCornerShape(12.dp),
                    prefix = { Icon(Icons.Default.Tag, contentDescription = null, modifier = Modifier.size(16.dp)) }
                )
            }

            // AI Organize & Notes List (Collapsed by default)
            Column(
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { expandedNotes = !expandedNotes }) {
                        Text(if (expandedNotes) "Hide Saved Notes" else "View Saved Notes (12)")
                        Icon(if (expandedNotes) Icons.Default.ExpandLess else Icons.Default.ExpandMore, contentDescription = null)
                    }
                    
                    Button(
                        onClick = { },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEEEDFE), contentColor = Color(0xFF3C3489)),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("AI Organise", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }

                if (expandedNotes) {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(3) { index ->
                            NoteCard()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NoteCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("The Symbolism of Water", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Oct 12", fontSize = 11.sp, color = Color.Gray)
            }
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Link, contentDescription = null, modifier = Modifier.size(12.dp), tint = Color(0xFF3C3489))
                Spacer(Modifier.width(4.dp))
                Text("Chapter 12", fontSize = 11.sp, color = Color(0xFF3C3489))
            }
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf("#themes", "#worldbuilding").forEach { tag ->
                    Surface(
                        color = Color(0xFFFAF8F3),
                        shape = RoundedCornerShape(4.dp),
                        border = BorderStroke(0.5.dp, Color(0xFFD3D1C7))
                    ) {
                        Text(tag, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), fontSize = 10.sp, color = Color.Gray)
                    }
                }
            }
        }
    }
}
