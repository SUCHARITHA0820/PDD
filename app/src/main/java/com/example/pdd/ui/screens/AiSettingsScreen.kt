package com.example.pdd.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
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
fun AiSettingsScreen(navController: NavController) {
    var selectedPersonality by remember { mutableStateOf("Friendly") }
    var spoilerLevel by remember { mutableFloatStateOf(0f) }
    var historyToggle by remember { mutableStateOf(true) }
    var highlightsToggle by remember { mutableStateOf(true) }
    var locationToggle by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Settings", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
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
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Header
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color(0xFF3C3489), modifier = Modifier.size(32.dp))
                Spacer(Modifier.width(16.dp))
                Column {
                    Text("Your PageMind AI", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("Personalize your reading companion", fontSize = 14.sp, color = Color.Gray)
                }
            }

            Spacer(Modifier.height(32.dp))

            // Personality
            Text("AI Personality", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(bottom = 12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PersonalityCard("Scholarly", "Deep analysis, formal", selectedPersonality == "Scholarly", Modifier.weight(1f)) { selectedPersonality = "Scholarly" }
                PersonalityCard("Friendly", "Casual, encouraging", selectedPersonality == "Friendly", Modifier.weight(1f)) { selectedPersonality = "Friendly" }
                PersonalityCard("Minimal", "Concise, essentials", selectedPersonality == "Minimal", Modifier.weight(1f)) { selectedPersonality = "Minimal" }
            }

            Spacer(Modifier.height(32.dp))

            // Spoiler Protection
            Text("Spoiler Protection", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Slider(
                value = spoilerLevel,
                onValueChange = { spoilerLevel = it },
                valueRange = 0f..2f,
                steps = 1,
                colors = SliderDefaults.colors(thumbColor = Color(0xFF3C3489), activeTrackColor = Color(0xFF3C3489))
            )
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Spoil Nothing", fontSize = 12.sp, color = Color.Gray)
                Text("Balanced", fontSize = 12.sp, color = Color.Gray)
                Text("Tell Me Everything", fontSize = 12.sp, color = Color.Gray)
            }

            Spacer(Modifier.height(32.dp))

            // Access
            Text("What can PageMind access?", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(bottom = 8.dp))
            AccessToggle("Reading History", "Used for personalized recommendations", historyToggle) { historyToggle = it }
            AccessToggle("Highlights", "Used for context in discussions", highlightsToggle) { highlightsToggle = it }
            AccessToggle("Location", "For finding local library events", locationToggle) { locationToggle = it }

            Spacer(Modifier.height(32.dp))

            // Memory
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFEEEDFE))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("AI Memory", fontWeight = FontWeight.Bold)
                    Text("PageMind learns from your taste and habits.", fontSize = 13.sp, color = Color.Gray)
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEEEDFE), contentColor = Color(0xFF3C3489))
                    ) {
                        Text("View Memory Log")
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            TextButton(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.textButtonColors(contentColor = Color.Red)
            ) {
                Text("Reset Taste Profile")
            }
        }
    }
}

@Composable
fun PersonalityCard(title: String, desc: String, isSelected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier.height(100.dp).clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = if (isSelected) Color(0xFFEEEDFE) else Color.White),
        border = BorderStroke(if (isSelected) 2.dp else 1.dp, if (isSelected) Color(0xFF3C3489) else Color(0xFFF0F0F0))
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.Center) {
            Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = if (isSelected) Color(0xFF3C3489) else Color.Black)
            Text(desc, fontSize = 10.sp, color = Color.Gray, lineHeight = 12.sp)
        }
    }
}

@Composable
fun AccessToggle(title: String, desc: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Text(desc, fontSize = 12.sp, color = Color.Gray)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange, colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Color(0xFF3C3489)))
    }
}
