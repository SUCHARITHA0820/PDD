package com.example.pdd.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiSummaryScreen(navController: NavController) {
    var selectedView by remember { mutableStateOf(0) } // 0: By Chapter, 1: Full Book, 2: Key Takeaways
    var selectedLength by remember { mutableStateOf("Standard") }
    val views = listOf("By Chapter", "Full Book", "Key Takeaways")
    val lengths = listOf("Brief", "Standard", "Detailed")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Summary", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.VolumeUp, contentDescription = "Read Aloud")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFAF9F6))
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
                color = Color.White,
                tonalElevation = 8.dp,
                shadowElevation = 16.dp
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { },
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Share")
                    }
                    Button(
                        onClick = { },
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3C3489))
                    ) {
                        Icon(Icons.Default.BookmarkBorder, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Save Summary")
                    }
                }
            }
        },
        containerColor = Color(0xFFFAF9F6)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Segmented Toggle
            SingleChoiceSegmentedButtonRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                views.forEachIndexed { index, label ->
                    SegmentedButton(
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = views.size),
                        onClick = { selectedView = index },
                        selected = selectedView == index,
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = Color(0xFFEEEDFE),
                            activeContentColor = Color(0xFF3C3489)
                        )
                    ) {
                        Text(label, fontSize = 12.sp)
                    }
                }
            }

            // Length Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Length:", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                lengths.forEach { length ->
                    FilterChip(
                        selected = selectedLength == length,
                        onClick = { selectedLength = length },
                        label = { Text(length) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF3C3489),
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            // Spoiler Badge
            Surface(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                color = Color(0xFFFFE082).copy(alpha = 0.3f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Shield, contentDescription = null, tint = Color(0xFFBF360C), modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Spoiler-aware mode on", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFFBF360C))
                }
            }

            // Main Content
            Box(modifier = Modifier.weight(1f)) {
                when (selectedView) {
                    0 -> ChapterTimeline()
                    1 -> FullBookSummary()
                    2 -> KeyTakeawaysView()
                }
            }
        }
    }
}

@Composable
fun ChapterTimeline() {
    val chapters = listOf(
        "Introduction to Arrakis" to "Paul and his family arrive on the desert planet.",
        "The Bene Gesserit Test" to "Reverend Mother Gaius Helen Mohiam tests Paul with the gom jabbar.",
        "Betrayal in the Dark" to "Doctor Yueh's treachery leads to the fall of House Atreides."
    )
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(chapters.size) { index ->
            ChapterSummaryCard(index + 1, chapters[index].first, chapters[index].second)
        }
    }
}

@Composable
fun ChapterSummaryCard(number: Int, title: String, summary: String) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = Color(0xFFEEEDFE),
                    shape = CircleShape,
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(number.toString(), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF3C3489))
                    }
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    title,
                    fontSize = 16.sp,
                    fontFamily = PlayfairDisplay,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null,
                    tint = Color.Gray
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = summary,
                fontSize = 14.sp,
                color = Color.DarkGray,
                maxLines = if (expanded) Int.MAX_VALUE else 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun FullBookSummary() {
    LazyColumn(contentPadding = PaddingValues(16.dp)) {
        item {
            Text(
                "A sprawling epic of politics, religion, and ecology set on the desert planet Arrakis. Paul Atreides must lead a rebellion against the Galactic Empire to reclaim his family's honor and secure the universe's most precious resource: the spice melange.",
                fontSize = 15.sp,
                lineHeight = 24.sp,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
fun KeyTakeawaysView() {
    val takeaways = listOf(
        "Power and Corruption" to "The novel explores how absolute power can lead to moral decay and the inevitable burden of leadership.",
        "Ecological Interdependence" to "Herbert highlights the delicate balance of an ecosystem and how human intervention can have unforeseen consequences.",
        "The Danger of Messiahs" to "A critical look at the human tendency to follow charismatic leaders blindly."
    )
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(takeaways) { (title, detail) ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row {
                        Text("✦", color = Color(0xFFD4A843), fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(8.dp))
                        Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF26215C))
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(detail, fontSize = 14.sp, color = Color.Gray, lineHeight = 20.sp)
                }
            }
        }
    }
}
