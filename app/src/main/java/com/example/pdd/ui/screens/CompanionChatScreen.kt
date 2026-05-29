package com.example.pdd.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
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
fun CompanionChatScreen(navController: NavController) {
    var messageText by remember { mutableStateOf("") }
    val messages = remember {
        mutableStateListOf(
            ChatMessage("Hello! I'm PageMind. How can I help you find your next great read today?", isFromAi = true),
            ChatMessage("Find me a weekend read", isFromAi = false),
            ChatMessage("Based on your love for atmospheric mysteries and 'The Shadow of the Wind', I think you'd enjoy this:", isFromAi = true, bookCard = Book("The Thirteenth Tale", "Diane Setterfield", "9.4k ratings", "Gothic Mystery"))
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("PageMind Companion", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .background(Color(0xFF4CAF50), CircleShape) // Online pulse indicator
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = Color(0xFFFAF9F6) // Very light warm white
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
                    ChatBubble(message)
                }
                
                item {
                    ThinkingChip("Searching your taste profile… Scanning 2M books…")
                }
            }

            // Suggestion Chips
            SuggestionRow(onSuggestionClick = { messageText = it })

            // Input Bar
            ChatInputBar(
                text = messageText,
                onTextChange = { messageText = it },
                onSend = {
                    if (messageText.isNotBlank()) {
                        messages.add(ChatMessage(messageText, isFromAi = false))
                        messageText = ""
                    }
                }
            )
        }
    }
}

data class ChatMessage(
    val text: String,
    val isFromAi: Boolean,
    val bookCard: Book? = null
)

@Composable
fun ChatBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isFromAi) Arrangement.Start else Arrangement.End,
        verticalAlignment = Alignment.Top
    ) {
        if (message.isFromAi) {
            Surface(
                modifier = Modifier.size(32.dp),
                shape = CircleShape,
                color = Color(0xFF3C3489)
            ) {
                Icon(
                    Icons.Default.Book,
                    contentDescription = null,
                    modifier = Modifier.padding(6.dp),
                    tint = Color.White
                )
            }
            Spacer(Modifier.width(8.dp))
        }

        Column(
            modifier = Modifier.weight(1f, fill = false),
            horizontalAlignment = if (message.isFromAi) Alignment.Start else Alignment.End
        ) {
            Surface(
                color = if (message.isFromAi) Color.White else Color(0xFF3C3489),
                shape = RoundedCornerShape(
                    topStart = if (message.isFromAi) 0.dp else 20.dp,
                    topEnd = if (message.isFromAi) 20.dp else 0.dp,
                    bottomStart = 20.dp,
                    bottomEnd = 20.dp
                ),
                tonalElevation = if (message.isFromAi) 2.dp else 0.dp,
                shadowElevation = if (message.isFromAi) 1.dp else 0.dp
            ) {
                Text(
                    text = message.text,
                    modifier = Modifier.padding(12.dp),
                    color = if (message.isFromAi) Color(0xFF26215C) else Color.White,
                    fontSize = 15.sp
                )
            }

            if (message.bookCard != null) {
                Spacer(Modifier.height(8.dp))
                InlineBookCard(message.bookCard)
            }
        }
    }
}

@Composable
fun InlineBookCard(book: Book) {
    Card(
        modifier = Modifier.width(240.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(width = 40.dp, height = 60.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(0xFFEEEDFE)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Book, contentDescription = null, tint = Color(0xFF3C3489).copy(alpha = 0.3f))
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(book.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(book.author, fontSize = 11.sp, color = Color.Gray)
                Text(book.ratings, fontSize = 10.sp, color = Color(0xFF3C3489), fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
fun ThinkingChip(text: String) {
    Surface(
        color = Color.White.copy(alpha = 0.5f),
        shape = RoundedCornerShape(50),
        modifier = Modifier.padding(start = 40.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircularProgressIndicator(modifier = Modifier.size(12.dp), strokeWidth = 1.5.dp, color = Color(0xFF3C3489))
            Spacer(Modifier.width(8.dp))
            Text(text, fontSize = 11.sp, color = Color(0xFF3C3489), fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun SuggestionRow(onSuggestionClick: (String) -> Unit) {
    val suggestions = listOf(
        "Find me a weekend read",
        "What should I read after Atomic Habits?",
        "Explain themes in Kafka on the Shore"
    )
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(suggestions) { suggestion ->
            Surface(
                onClick = { onSuggestionClick(suggestion) },
                shape = RoundedCornerShape(50),
                color = Color.White,
                border = BorderStroke(1.dp, Color(0xFFEEEDFE))
            ) {
                Text(
                    suggestion,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    fontSize = 12.sp,
                    color = Color(0xFF3C3489)
                )
            }
        }
    }
}

@Composable
fun ChatInputBar(text: String, onTextChange: (String) -> Unit, onSend: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
        color = Color.White,
        tonalElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { }) {
                Icon(Icons.Default.Mic, contentDescription = "Voice", tint = Color(0xFF3C3489))
            }
            TextField(
                value = text,
                onValueChange = onTextChange,
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask PageMind anything...") },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                maxLines = 3
            )
            IconButton(onClick = onSend, enabled = text.isNotBlank()) {
                Icon(
                    Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Send",
                    tint = if (text.isNotBlank()) Color(0xFF3C3489) else Color.Gray
                )
            }
        }
    }
}
