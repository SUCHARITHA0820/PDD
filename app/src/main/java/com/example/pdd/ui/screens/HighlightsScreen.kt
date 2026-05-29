package com.example.pdd.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HighlightsScreen(navController: NavController) {
    var notesOnly by remember { mutableStateOf(false) }
    val highlights = listOf(
        Highlight("I must not fear. Fear is the mind-killer.", "Page 12", Color(0xFFFFD54F), "A powerful mantra for resilience."),
        Highlight("The mystery of life isn't a problem to solve, but a reality to experience.", "Page 45", Color(0xFFF06292), null),
        Highlight("A popular man entails the danger of being convinced that he is what his people believe him to be.", "Page 108", Color(0xFF4FC3F7), "Insight on identity and public perception.")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            modifier = Modifier.size(32.dp, 48.dp),
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFF3C3489)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text("D", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("My Highlights", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text("Dune", fontSize = 12.sp, color = Color.Gray)
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFFDF9))
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
                color = Color.White,
                tonalElevation = 8.dp
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Button(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth().height(52.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3C3489))
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("AI Connections", fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Analyze thematic links across all highlights",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                }
            }
        },
        containerColor = Color(0xFFFFFDF9)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Filters
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LazyRow(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(listOf(Color(0xFFFFD54F), Color(0xFFF06292), Color(0xFF81C784), Color(0xFF4FC3F7))) { color ->
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .clip(CircleShape)
                                .background(color)
                                .border(1.dp, Color.LightGray, CircleShape)
                        )
                    }
                }
                Text("Notes only", fontSize = 12.sp, fontWeight = FontWeight.Medium)
                Switch(checked = notesOnly, onCheckedChange = { notesOnly = it }, modifier = Modifier.scale(0.7f))
            }

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(highlights) { highlight ->
                    HighlightCard(highlight)
                }
            }
        }
    }
}

data class Highlight(
    val quote: String,
    val page: String,
    val color: Color,
    val note: String?
)

@Composable
fun HighlightCard(highlight: Highlight) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.height(IntrinsicSize.Min)) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(6.dp)
                    .background(highlight.color)
            )
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "\"${highlight.quote}\"",
                    fontFamily = PlayfairDisplay,
                    fontStyle = FontStyle.Italic,
                    fontSize = 15.sp,
                    lineHeight = 22.sp,
                    color = Color(0xFF1A1A1A)
                )
                Spacer(Modifier.height(8.dp))
                Text(highlight.page, fontSize = 12.sp, color = Color.Gray)
                
                if (highlight.note != null) {
                    Spacer(Modifier.height(12.dp))
                    Surface(
                        color = Color(0xFFFAF8F3),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            highlight.note,
                            modifier = Modifier.padding(12.dp),
                            fontSize = 13.sp,
                            color = Color(0xFF3C3489)
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Icon(Icons.Default.Share, contentDescription = "Share", modifier = Modifier.size(18.dp), tint = Color.Gray)
                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy", modifier = Modifier.size(18.dp), tint = Color.Gray)
                    Icon(Icons.Default.AutoAwesome, contentDescription = "Ask AI", modifier = Modifier.size(18.dp), tint = Color(0xFF3C3489))
                    Spacer(Modifier.weight(1f))
                    Icon(Icons.Default.DeleteOutline, contentDescription = "Delete", modifier = Modifier.size(18.dp), tint = Color.Gray)
                }
            }
        }
    }
}
