package com.example.pdd.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun MoodRecommenderScreen(navController: NavController) {
    var step by remember { mutableIntStateOf(1) }
    var selectedMoods by remember { mutableStateOf(setOf<String>()) }
    var userNote by remember { mutableStateOf("") }

    val backgroundColor = animateColorAsState(
        targetValue = if (step == 3) Color(0xFFF3E5F5) else Color(0xFFFFFDF9),
        animationSpec = tween(500)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor.value)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { 
                    if (step > 1) step-- else navController.popBackStack()
                }) {
                    Icon(Icons.Default.Close, contentDescription = "Close")
                }
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(3) { i ->
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                .size(if (step == i + 1) 12.dp else 8.dp)
                                .clip(CircleShape)
                                .background(if (step >= i + 1) Color(0xFF3C3489) else Color.LightGray)
                        )
                    }
                }
                Spacer(Modifier.width(48.dp)) // Placeholder to center dots
            }

            Spacer(Modifier.height(32.dp))

            AnimatedContent(
                targetState = step,
                transitionSpec = {
                    slideInHorizontally { it } + fadeIn() togetherWith slideOutHorizontally { -it } + fadeOut()
                }
            ) { currentStep ->
                when (currentStep) {
                    1 -> MoodStep(selectedMoods) { mood ->
                        selectedMoods = if (selectedMoods.contains(mood)) {
                            selectedMoods - mood
                        } else {
                            selectedMoods + mood
                        }
                    }
                    2 -> NoteStep(userNote, { userNote = it })
                    3 -> ThinkingStep { step = 4 }
                    4 -> ResultsStep { step = 1; selectedMoods = emptySet(); userNote = "" }
                }
            }
        }

        // Bottom Navigation
        if (step < 3) {
            Button(
                onClick = { step++ },
                enabled = selectedMoods.isNotEmpty(),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(24.dp)
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3C3489))
            ) {
                Text(if (step == 1) "Next" else "Find My Reads", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(8.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
fun MoodStep(selectedMoods: Set<String>, onMoodToggle: (String) -> Unit) {
    val moods = listOf(
        "Curious" to "🤔", "Sad" to "😔", "Energized" to "⚡",
        "Anxious" to "😟", "Bored" to "😐", "Romantic" to "💖",
        "Angry" to "😤", "Peaceful" to "🌿", "Nostalgic" to "🎞️"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "How are you feeling right now?",
            fontSize = 24.sp,
            fontFamily = PlayfairDisplay,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(32.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(moods) { (label, emoji) ->
                MoodCard(label, emoji, selectedMoods.contains(label)) {
                    onMoodToggle(label)
                }
            }
        }
    }
}

@Composable
fun MoodCard(label: String, emoji: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        color = if (isSelected) Color(0xFFEEEDFE) else Color.White,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, if (isSelected) Color(0xFF3C3489) else Color(0xFFF0F0F0)),
        modifier = Modifier.aspectRatio(1f)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(8.dp)
        ) {
            Text(emoji, fontSize = 32.sp)
            Spacer(Modifier.height(8.dp))
            Text(label, fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color(0xFF26215C))
        }
    }
}

@Composable
fun NoteStep(note: String, onNoteChange: (String) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "Tell me more (optional)",
            fontSize = 24.sp,
            fontFamily = PlayfairDisplay,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(16.dp))
        Text(
            "Specific context helps AI find the perfect match",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(32.dp))
        OutlinedTextField(
            value = note,
            onValueChange = onNoteChange,
            modifier = Modifier.fillMaxWidth().height(160.dp),
            placeholder = { Text("e.g. I just got promoted and want something to celebrate with") },
            shape = RoundedCornerShape(16.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )
    }
}

@Composable
fun ThinkingStep(onComplete: () -> Unit) {
    val steps = listOf("Reading your mood…", "Matching to 4M titles…", "Curating your stack…")
    var currentStepIdx by remember { mutableIntStateOf(0) }
    
    LaunchedEffect(Unit) {
        repeat(steps.size) { i ->
            currentStepIdx = i
            delay(1500)
        }
        onComplete()
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val infiniteTransition = rememberInfiniteTransition()
        val rotation by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = -30f,
            animationSpec = infiniteRepeatable(
                animation = tween(1000, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            )
        )

        Box(contentAlignment = Alignment.Center) {
            Icon(
                Icons.AutoMirrored.Filled.MenuBook,
                contentDescription = null,
                tint = Color(0xFF3C3489),
                modifier = Modifier.size(80.dp).rotate(rotation)
            )
        }
        
        Spacer(Modifier.height(48.dp))
        
        Text(
            text = steps[currentStepIdx],
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF3C3489)
        )
    }
}

@Composable
fun ResultsStep(onReset: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            "Your Mood Stack",
            fontSize = 24.sp,
            fontFamily = PlayfairDisplay,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(32.dp))
        
        Column(verticalArrangement = Arrangement.spacedBy((-40).dp)) {
            repeat(3) { i ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp * i)
                        .height(180.dp),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = (4 - i).dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Row(modifier = Modifier.padding(16.dp)) {
                        Box(
                            modifier = Modifier
                                .size(width = 80.dp, height = 120.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color(0xFFEEEDFE))
                        )
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text("Book Title $i", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Text("Author Name", fontSize = 13.sp, color = Color.Gray)
                            Spacer(Modifier.height(12.dp))
                            Surface(color = Color(0xFFEEEDFE), shape = RoundedCornerShape(8.dp)) {
                                Text(
                                    "Matches your 'Curious' mood with a touch of nostalgia.",
                                    modifier = Modifier.padding(8.dp),
                                    fontSize = 11.sp,
                                    lineHeight = 16.sp,
                                    color = Color(0xFF3C3489)
                                )
                            }
                        }
                    }
                }
            }
        }
        
        Spacer(Modifier.height(48.dp))
        
        TextButton(onClick = onReset) {
            Text("Try a different mood", color = Color.Gray, fontWeight = FontWeight.Bold)
        }
    }
}
