package com.example.pdd.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.pdd.R

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFAF8F3))
            .verticalScroll(rememberScrollState())
            .padding(bottom = 80.dp) // Space for bottom nav
    ) {
        // TOP: Greeting & AI Indicator
        HeaderSection(userName = "Suchi", navController = navController)

        // CONTINUE READING CARD
        ContinueReadingSection(navController)

        // CURATED FOR YOU
        HorizontalBookSection(title = "Curated for You", showMatchScore = true, navController = navController)

        // AI PROMPT CARD
        AiPromptCard()

        // TRENDING THIS WEEK
        HorizontalBookSection(title = "Trending this week", showMatchScore = false, navController = navController)
        
        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
private fun HeaderSection(userName: String, navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 64.dp, start = 24.dp, end = 24.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Good evening, $userName ✦",
                fontFamily = PlayfairDisplay,
                fontSize = 24.sp,
                color = Color(0xFF26215C),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                color = Color(0xFFEEEDFE),
                shape = RoundedCornerShape(50),
                modifier = Modifier.height(28.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = Color(0xFF3C3489),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "PageMind is learning",
                        color = Color(0xFF3C3489),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        IconButton(
            onClick = { navController.navigate("discover_tab") },
            modifier = Modifier.background(Color(0xFFEEEDFE), CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Discover",
                tint = Color(0xFF3C3489)
            )
        }
    }
}

@Composable
private fun ContinueReadingSection(navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .clickable { navController.navigate("book_detail") },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .height(140.dp)
        ) {
            // Book Cover Placeholder
            Surface(
                modifier = Modifier
                    .width(90.dp)
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(12.dp)),
                color = Color(0xFF3C3489)
            ) {
                Icon(
                    imageVector = Icons.Outlined.AutoStories,
                    contentDescription = null,
                    tint = Color(0xFFCECBF6),
                    modifier = Modifier.padding(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "The Shadow of the Wind",
                        fontSize = 18.sp,
                        fontFamily = PlayfairDisplay,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF26215C),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Carlos Ruiz Zafón",
                        fontSize = 14.sp,
                        color = Color(0xFF888780)
                    )
                }

                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "68% progress",
                            fontSize = 12.sp,
                            color = Color(0xFF3C3489),
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "12 min left today",
                            fontSize = 11.sp,
                            color = Color(0xFF1D9E75),
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { 0.68f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(50)),
                        color = Color(0xFFD4A843),
                        trackColor = Color(0xFFFAF1D9)
                    )
                }
            }
        }
    }
}

@Composable
private fun HorizontalBookSection(title: String, showMatchScore: Boolean, navController: NavController) {
    Column(modifier = Modifier.padding(top = 32.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontFamily = PlayfairDisplay,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF26215C)
            )
            Text(
                text = "See all",
                fontSize = 13.sp,
                color = Color(0xFF3C3489),
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(5) { index ->
                BookCard(showMatchScore, navController)
            }
        }
    }
}

@Composable
private fun BookCard(showMatchScore: Boolean, navController: NavController) {
    Column(modifier = Modifier.width(120.dp).clickable { navController.navigate("book_detail") }) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(16.dp)),
            color = Color(0xFFEEEDFE)
        ) {
            if (showMatchScore) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Surface(
                        modifier = Modifier
                            .padding(8.dp)
                            .align(Alignment.TopEnd),
                        color = Color(0xFF3C3489),
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = "${92 + index % 5}%",
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Book Title Here",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF26215C),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = "Author Name",
            fontSize = 12.sp,
            color = Color(0xFF888780),
            maxLines = 1
        )
    }
}

private var index = 0 // For mock score variation

@Composable
private fun AiPromptCard() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 32.dp, start = 24.dp, end = 24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF3C3489)),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = Color(0xFFD4A843),
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Reading Goal",
                    color = Color(0xFFCECBF6),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Based on your pace, finish Dune by Friday?",
                color = Color.White,
                fontSize = 17.sp,
                fontFamily = PlayfairDisplay,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(20.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = { },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4A843)),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("Yes", color = Color(0xFF26215C), fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color(0xFFCECBF6).copy(alpha = 0.5f)),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("No", color = Color.White)
                }
            }
        }
    }
}
