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
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.Send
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
fun ChapterChatScreen(navController: NavController) {
    var spoilerShieldOn by remember { mutableStateOf(true) }
    var messageText by remember { mutableStateOf("") }
    
    val messages = remember {
        mutableStateListOf(
            ChapterMessage("What did you make of Alyosha's silence in this chapter? It seems to speak louder than any of Ivan's arguments in 'The Grand Inquisitor'.", isFromAi = true),
            ChapterMessage("I felt like it was his only possible response to such a complex moral challenge.", isFromAi = false, quotedPassage = "I do not want to change a single thing in you, for you are what you are.")
        )
    }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text("The Grand Inquisitor", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text("Discussing Chapter 14", fontSize = 12.sp, color = Color.Gray)
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    },
                    actions = {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(end = 8.dp)) {
                            Text("Spoiler Shield", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Switch(
                                checked = spoilerShieldOn,
                                onCheckedChange = { spoilerShieldOn = it },
                                modifier = Modifier.scale(0.7f)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFFFDF9))
                )
                
                // Progress Pill Banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFFFFDF9))
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Surface(
                        color = Color(0xFFF3E5F5),
                        shape = RoundedCornerShape(50)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            LinearProgressIndicator(
                                progress = { 0.65f },
                                modifier = Modifier.width(60.dp).height(4.dp).clip(CircleShape),
                                color = Color(0xFF7B1FA2),
                                trackColor = Color(0xFFE1BEE7)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text("65% through book", fontSize = 10.sp, color = Color(0xFF7B1FA2), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        },
        containerColor = Color(0xFFFFFDF9) // Cream background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                items(messages) { message ->
                    ChapterChatBubble(message)
                }
                
                item {
                    ChapterSummaryCard()
                }
            }

            // Input Bar
            ChapterInputBar(
                text = messageText,
                onTextChange = { messageText = it },
                onSend = {
                    if (messageText.isNotBlank()) {
                        messages.add(ChapterMessage(messageText, isFromAi = false))
                        messageText = ""
                    }
                }
            )
        }
    }
}

data class ChapterMessage(
    val text: String,
    val isFromAi: Boolean,
    val quotedPassage: String? = null
)

@Composable
fun ChapterChatBubble(message: ChapterMessage) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (message.isFromAi) Alignment.Start else Alignment.End
    ) {
        if (message.quotedPassage != null) {
            Surface(
                color = Color(0xFFF5F5F5),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .padding(bottom = 4.dp)
                    .widthIn(max = 280.dp)
                    .border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(12.dp))
            ) {
                Row(modifier = Modifier.padding(12.dp)) {
                    Icon(Icons.Default.FormatQuote, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = message.quotedPassage,
                        fontSize = 13.sp,
                        fontStyle = FontStyle.Italic,
                        color = Color.DarkGray
                    )
                }
            }
        }

        Surface(
            color = if (message.isFromAi) Color.White else Color(0xFFE1F5FE),
            shape = RoundedCornerShape(
                topStart = if (message.isFromAi) 0.dp else 16.dp,
                topEnd = if (message.isFromAi) 16.dp else 0.dp,
                bottomStart = 16.dp,
                bottomEnd = 16.dp
            ),
            border = if (message.isFromAi) BorderStroke(0.5.dp, Color(0xFFE0E0E0)) else null
        ) {
            Text(
                text = message.text,
                modifier = Modifier.padding(12.dp),
                color = Color(0xFF263238),
                fontSize = 15.sp,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun ChapterSummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E5F5)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, tint = Color(0xFF7B1FA2), modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(8.dp))
                Text("Chapter Reflection", fontWeight = FontWeight.Bold, color = Color(0xFF7B1FA2))
            }
            Spacer(Modifier.height(12.dp))
            Text(
                "You've finished Chapter 14. This section solidified the conflict between Ivan's rationalism and Alyosha's faith.",
                fontSize = 14.sp,
                color = Color(0xFF4A148C)
            )
            Spacer(Modifier.height(12.dp))
            Text(
                "Reflection: How do you think Ivan's poem reflects Dostoevsky's own spiritual struggles?",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                fontStyle = FontStyle.Italic,
                color = Color(0xFF7B1FA2)
            )
        }
    }
}

@Composable
fun ChapterInputBar(text: String, onTextChange: (String) -> Unit, onSend: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
        color = Color(0xFFFFFDF9),
        tonalElevation = 2.dp,
        border = BorderStroke(1.dp, Color(0xFFF5F5F5))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { }) {
                Icon(Icons.Default.AddLink, contentDescription = "Attach Quote", tint = Color(0xFF7B1FA2))
            }
            TextField(
                value = text,
                onValueChange = onTextChange,
                modifier = Modifier.weight(1f),
                placeholder = { Text("Discuss this chapter...") },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
            IconButton(onClick = onSend) {
                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = Color(0xFF7B1FA2))
            }
        }
    }
}