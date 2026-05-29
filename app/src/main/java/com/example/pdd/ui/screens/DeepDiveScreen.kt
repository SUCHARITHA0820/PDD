package com.example.pdd.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeepDiveScreen(navController: NavController) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Themes", "Characters", "Context", "Symbolism", "Author's Style")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFDF9)) // Cream content
    ) {
        // Dark Indigo Hero Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1A1640))
                .padding(top = 48.dp, bottom = 24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.Start
                ) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                }
                
                Surface(
                    modifier = Modifier
                        .width(100.dp)
                        .height(150.dp),
                    shape = RoundedCornerShape(8.dp),
                    shadowElevation = 8.dp
                ) {
                    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF2C2859)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Book, contentDescription = null, tint = Color.White.copy(alpha = 0.5f), modifier = Modifier.size(48.dp))
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    "The Brothers Karamazov",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = PlayfairDisplay
                )
                Text(
                    "Fyodor Dostoevsky",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 14.sp
                )
            }
        }

        // Tab Strip
        ScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color(0xFF1A1640),
            contentColor = Color(0xFFFFD700), // Gold accent
            edgePadding = 16.dp,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = Color(0xFFFFD700)
                )
            },
            divider = {}
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, fontSize = 13.sp, fontWeight = FontWeight.Bold) },
                    selectedContentColor = Color(0xFFFFD700),
                    unselectedContentColor = Color.White.copy(alpha = 0.6f)
                )
            }
        }

        // Content Feed
        Box(modifier = Modifier.weight(1f)) {
            when (selectedTab) {
                0 -> ThemesFeed()
                1 -> CharactersFeed()
                2 -> ContextFeed()
                else -> PlaceholderFeed(tabs[selectedTab])
            }
        }

        // Persistent Follow-up Bar
        FollowUpBar()
    }
}

@Composable
fun ThemesFeed() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(2) { index ->
            AnalysisCard(
                title = if (index == 0) "Faith vs. Rationalism" else "Moral Responsibility",
                content = "This central theme is explored through the juxtaposition of the Karamazov brothers. Ivan represents the burden of rational thought and the 'all is permitted' philosophy, while Alyosha embodies spiritual grace and active love.\n\nThe conflict reaches its peak in the 'Rebellion' and 'Grand Inquisitor' chapters, where the logic of suffering is pitted against the necessity of faith without proof.",
                quote = "I do not want to change a single thing in you, for you are what you are.",
                showExplore = true
            )
        }
    }
}

@Composable
fun CharactersFeed() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(listOf("Ivan", "Alyosha", "Dmitri")) { char ->
            CharacterCard(
                name = char,
                traits = listOf("Intellectual", "Tormented", "Skeptical"),
                summary = "The second son of Fyodor Pavlovich. Ivan is a highly intelligent rationalist who struggles with the existence of suffering in a world supposedly governed by a benevolent God."
            )
        }
    }
}

@Composable
fun ContextFeed() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            ContextCard(
                title = "19th Century Russia",
                facts = listOf(
                    "Era of significant social and political reform",
                    "The emergence of Nihilism as a philosophical movement",
                    "Deeply rooted Orthodox Christian influence"
                )
            )
        }
    }
}

@Composable
fun AnalysisCard(title: String, content: String, quote: String, showExplore: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A1640))
                Icon(Icons.Default.BookmarkBorder, contentDescription = "Save", tint = Color(0xFFFFD700))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(content, fontSize = 14.sp, color = Color.DarkGray, lineHeight = 20.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Surface(
                color = Color(0xFFFAF8F3),
                shape = RoundedCornerShape(8.dp),
                border = BorderStroke(0.5.dp, Color(0xFFE0DCCF))
            ) {
                Text(
                    text = "\"$quote\"",
                    modifier = Modifier.padding(12.dp),
                    fontSize = 13.sp,
                    fontStyle = FontStyle.Italic,
                    color = Color(0xFF1A1640)
                )
            }
            if (showExplore) {
                Spacer(modifier = Modifier.height(16.dp))
                TextButton(
                    onClick = { },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Explore further", color = Color(0xFF1A1640), fontWeight = FontWeight.Bold)
                    Spacer(Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFF1A1640))
                }
            }
        }
    }
}

@Composable
fun CharacterCard(name: String, traits: List<String>, summary: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = CircleShape,
                color = Color(0xFF2C2859)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(name.take(1), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(name, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A1640))
                    Icon(Icons.Default.BookmarkBorder, contentDescription = "Save", tint = Color(0xFFFFD700))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    traits.forEach { trait ->
                        Surface(
                            color = Color(0xFFE1F5FE),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(trait, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), fontSize = 10.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(summary, fontSize = 13.sp, color = Color.DarkGray)
            }
        }
    }
}

@Composable
fun ContextCard(title: String, facts: List<String>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1A1640))
                Icon(Icons.Default.BookmarkBorder, contentDescription = "Save", tint = Color(0xFFFFD700))
            }
            Spacer(modifier = Modifier.height(16.dp))
            facts.forEachIndexed { index, fact ->
                Row {
                    Text("${index + 1}.", fontWeight = FontWeight.Bold, color = Color(0xFFFFD700))
                    Spacer(Modifier.width(12.dp))
                    Text(fact, fontSize = 14.sp, color = Color.DarkGray)
                }
                Spacer(Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun PlaceholderFeed(title: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Detailed Analysis for $title", color = Color.Gray)
    }
}

@Composable
fun FollowUpBar() {
    Surface(
        modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
        color = Color.White,
        tonalElevation = 8.dp,
        border = BorderStroke(1.dp, Color(0xFFF5F5F5))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = "",
                onValueChange = { },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask a follow-up...", fontSize = 14.sp) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )
            IconButton(onClick = { }, modifier = Modifier.background(Color(0xFF1A1640), CircleShape)) {
                Icon(Icons.Default.AutoAwesome, contentDescription = "Ask", tint = Color.White, modifier = Modifier.size(18.dp))
            }
        }
    }
}
