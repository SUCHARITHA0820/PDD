package com.example.pdd.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun BookDetailScreen(navController: NavController) {
    val scrollState = rememberScrollState()
    val isStickyVisible = scrollState.value > 600

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFFAF8F3))
                .verticalScroll(scrollState)
        ) {
            // HERO SECTION
            HeroSection(navController)

            // CONTENT SHEET
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    // Metadata Row
                    MetadataRow()

                    Spacer(modifier = Modifier.height(24.dp))

                    // AI Insight Card
                    AiInsightCard()

                    Spacer(modifier = Modifier.height(24.dp))

                    // Primary Actions
                    PrimaryActions(navController)

                    Spacer(modifier = Modifier.height(32.dp))

                    // Synopsis (Collapsible logic could be added)
                    Text(
                        text = "Synopsis",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF26215C)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "In a mysterious forgotten library, a young man discovers a book that changes his life forever. Set in post-war Barcelona, this is a tale of love, loss, and the enduring power of literature...",
                        fontSize = 15.sp,
                        color = Color(0xFF888780),
                        lineHeight = 22.sp
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Why You'll Love This
                    WhyYoullLoveThis()

                    Spacer(modifier = Modifier.height(32.dp))

                    // Readers Also Loved
                    RelatedBooksSection()

                    Spacer(modifier = Modifier.height(32.dp))

                    // User Reviews
                    ReviewsSection()
                    
                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        }

        // Sticky Bottom CTA
        AnimatedVisibility(
            visible = isStickyVisible,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it }),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            StickyCtaBar()
        }
    }
}

@Composable
fun HeroSection(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(450.dp)
    ) {
        // Blurred Background
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF3C3489)) // Fallback
                .blur(20.dp)
        ) {
            // In a real app, use an Image with blur
        }

        // Gradient Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Black.copy(0.3f), Color.Transparent, Color(0xFFFAF8F3).copy(0.8f)),
                        startY = 0f,
                        endY = 1500f
                    )
                )
        )

        // Navigation Back
        IconButton(
            onClick = { navController.popBackStack() },
            modifier = Modifier
                .statusBarsPadding()
                .padding(8.dp)
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
        }

        // Floating Cover & Title Info
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier
                    .width(160.dp)
                    .height(240.dp),
                shape = RoundedCornerShape(12.dp),
                shadowElevation = 16.dp
            ) {
                Box(modifier = Modifier.fillMaxSize().background(Color(0xFFEEEDFE)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Book, contentDescription = null, modifier = Modifier.size(64.dp), tint = Color(0xFF3C3489))
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "The Shadow of the Wind",
                fontSize = 24.sp,
                fontFamily = PlayfairDisplay,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF26215C),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Text(
                text = "Carlos Ruiz Zafón",
                fontSize = 16.sp,
                color = Color(0xFF888780),
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                repeat(5) { i ->
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = if (i < 4) Color(0xFFD4A843) else Color(0xFFD3D1C7),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "4.8 (2.4k reviews)",
                    fontSize = 13.sp,
                    color = Color(0xFF888780)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MetadataRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        FlowRow(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Literary Fiction", "Mystery").forEach { genre ->
                SuggestionChip(
                    onClick = { },
                    label = { Text(genre, fontSize = 11.sp) },
                    shape = RoundedCornerShape(50)
                )
            }
        }
        
        Row {
            Column(horizontalAlignment = Alignment.End) {
                Text("Pages", fontSize = 10.sp, color = Color(0xFF888780))
                Text("487", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text("Published", fontSize = 10.sp, color = Color(0xFF888780))
                Text("2001", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun AiInsightCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEEEDFE)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = Color(0xFF3C3489), modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("AI Insight", color = Color(0xFF3C3489), fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "This novel is more than just a mystery; it's a love letter to the power of stories themselves. Its significance lies in how it weaves Barcelona's gothic atmosphere with a deep exploration of intellectual legacy. If you appreciate intricate plotting and rich, atmospheric prose, this will resonate deeply with your reading history.",
                fontSize = 14.sp,
                color = Color(0xFF534AB7),
                fontStyle = FontStyle.Italic,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun PrimaryActions(navController: NavController) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(
                onClick = { },
                modifier = Modifier.weight(1f).height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.dp, Color(0xFFD3D1C7))
            ) {
                Icon(Icons.Default.LibraryAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Add to Library", color = Color(0xFF26215C))
            }
            
            Button(
                onClick = { navController.navigate("reading_timer") },
                modifier = Modifier.weight(1f).height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3C3489))
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Start Reading")
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(
                onClick = { navController.navigate("deep_dive") },
                modifier = Modifier.weight(1f).height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1640))
            ) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("AI Deep Dive")
            }

            Button(
                onClick = { navController.navigate("chapter_chat") },
                modifier = Modifier.weight(1f).height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7B1FA2))
            ) {
                Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Chapter Chat")
            }
        }

        // New Reader Tools Row
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ToolButton(
                onClick = { navController.navigate("ai_summary") },
                icon = Icons.Default.Description,
                label = "AI Summary",
                modifier = Modifier.weight(1f)
            )
            ToolButton(
                onClick = { navController.navigate("highlights") },
                icon = Icons.Default.BorderColor,
                label = "Highlights",
                modifier = Modifier.weight(1f)
            )
            ToolButton(
                onClick = { navController.navigate("book_notes") },
                icon = Icons.Default.EditNote,
                label = "Notes",
                modifier = Modifier.weight(1f)
            )
            ToolButton(
                onClick = { navController.navigate("share_quote") },
                icon = Icons.Default.FormatQuote,
                label = "Share",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun ToolButton(onClick: () -> Unit, icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, modifier: Modifier = Modifier) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Color(0xFFEEEDFE)),
        contentPadding = PaddingValues(horizontal = 4.dp)
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color(0xFF534AB7))
        Spacer(Modifier.width(4.dp))
        Text(label, fontSize = 10.sp, color = Color(0xFF534AB7), fontWeight = FontWeight.Bold)
    }
}

@Composable
fun WhyYoullLoveThis() {
    Column {
        Text(
            text = "Why you'll love this",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF26215C)
        )
        Spacer(modifier = Modifier.height(16.dp))
        
        val reasons = listOf(
            "Atmospheric setting in 1940s Barcelona",
            "A fast-paced mystery within a mystery",
            "Beautifully crafted prose about the love of books"
        )
        
        reasons.forEach { reason ->
            Row(modifier = Modifier.padding(bottom = 12.dp)) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF1D9E75), modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = reason, fontSize = 14.sp, color = Color(0xFF888780))
            }
        }
    }
}

@Composable
fun RelatedBooksSection() {
    Column {
        Text(
            text = "Readers also loved",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF26215C)
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            items(4) {
                Box(
                    modifier = Modifier
                        .size(width = 100.dp, height = 150.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFEEEDFE)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Book, contentDescription = null, tint = Color(0xFF3C3489).copy(0.2f))
                }
            }
        }
    }
}

@Composable
fun ReviewsSection() {
    Column {
        Text(
            text = "User Reviews",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF26215C)
        )
        Spacer(modifier = Modifier.height(16.dp))
        
        repeat(2) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(0.5.dp, Color(0xFFD3D1C7)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Sarah Jenkins", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        SentimentBadge("Loved")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "An absolute masterpiece. The way Zafón describes the Cemetery of Forgotten Books gave me chills...",
                        fontSize = 13.sp,
                        color = Color(0xFF888780)
                    )
                }
            }
        }
    }
}

@Composable
fun SentimentBadge(sentiment: String) {
    val (color, bgColor) = when (sentiment) {
        "Loved" -> Color(0xFF1D9E75) to Color(0xFFE8F5E9)
        "Mixed" -> Color(0xFFD4A843) to Color(0xFFFFF8E1)
        else -> Color(0xFFD85A30) to Color(0xFFFFEBEE)
    }
    
    Surface(
        color = bgColor,
        shape = RoundedCornerShape(50)
    ) {
        Text(
            text = sentiment,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Composable
fun StickyCtaBar() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        tonalElevation = 8.dp,
        shadowElevation = 16.dp
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .navigationBarsPadding(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Shadow of the Wind", fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
                Text("Start Reading Now", fontSize = 12.sp, color = Color(0xFF3C3489))
            }
            Button(
                onClick = { },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3C3489))
            ) {
                Text("Read")
            }
        }
    }
}
