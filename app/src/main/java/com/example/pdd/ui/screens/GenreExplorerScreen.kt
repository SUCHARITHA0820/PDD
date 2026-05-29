package com.example.pdd.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class Genre(
    val name: String,
    val bookCount: String,
    val subGenres: List<String>,
    val color: Color,
    val height: Dp
)

data class Book(
    val title: String,
    val author: String,
    val ratings: String,
    val genre: String,
    val isHiddenGem: Boolean = true
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenreExplorerScreen(navController: NavController? = null) {
    val genres = remember {
        listOf(
            Genre("Science Fiction", "12k books", listOf("Hard Sci-Fi", "Space Opera", "Cyberpunk", "Climate Fiction"), Color(0xFF6A5ACD), 180.dp),
            Genre("Mystery", "8k books", listOf("Noir", "Cozy Mystery", "Legal Thriller", "Whodunit"), Color(0xFF4682B4), 220.dp),
            Genre("Fantasy", "15k books", listOf("Epic Fantasy", "Urban Fantasy", "Grimdark", "Mythic"), Color(0xFF8B4513), 200.dp),
            Genre("Non-Fiction", "20k books", listOf("Biography", "Self-Help", "History", "Science"), Color(0xFF2E8B57), 160.dp),
            Genre("Romance", "10k books", listOf("Contemporary", "Historical", "Paranormal", "Regency"), Color(0xFFDB7093), 240.dp),
            Genre("Horror", "5k books", listOf("Gothic", "Psychological", "Slasher", "Supernatural"), Color(0xFF4B0082), 190.dp)
        )
    }

    val hiddenGems = remember {
        listOf(
            Book("The City We Became", "N.K. Jemisin", "8.2k ratings", "Science Fiction"),
            Book("Piranesi", "Susanna Clarke", "9.1k ratings", "Fantasy"),
            Book("The 7 Deaths of Evelyn Hardcastle", "Stuart Turton", "7.5k ratings", "Mystery"),
            Book("Mexican Gothic", "Silvia Moreno-Garcia", "6.8k ratings", "Horror")
        )
    }

    Scaffold(
        containerColor = Color(0xFFFAF8F3), // Warm parchment background
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Genre Explorer",
                        fontFamily = PlayfairDisplay,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF26215C)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController?.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF3C3489))
                    }
                },
                actions = {
                    IconButton(onClick = { navController?.navigate("mood_recommender") }) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = "Mood", tint = Color(0xFF3C3489))
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        }
    ) { paddingValues ->
        LazyVerticalStaggeredGrid(
            columns = StaggeredGridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalItemSpacing = 16.dp
        ) {
            items(genres) { genre ->
                GenreCard(genre)
            }

            item(span = StaggeredGridItemSpan.FullLine) {
                Spacer(modifier = Modifier.height(24.dp))
            }

            item(span = StaggeredGridItemSpan.FullLine) {
                HiddenGemsSection(hiddenGems)
            }
            
            item(span = StaggeredGridItemSpan.FullLine) {
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun GenreCard(genre: Genre) {
    var expanded by remember { mutableStateOf(false) }

    Surface(
        onClick = { expanded = !expanded },
        shape = RoundedCornerShape(24.dp),
        color = genre.color,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = genre.height),
        tonalElevation = 4.dp
    ) {
        Box {
            // Watercolor background effect
            WatercolorBackground(genre.color)

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxSize()
            ) {
                Text(
                    text = genre.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = genre.bookCount,
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )

                Spacer(modifier = Modifier.weight(1f))

                AnimatedVisibility(
                    visible = expanded,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Column {
                        Spacer(modifier = Modifier.height(12.dp))
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(vertical = 4.dp)
                        ) {
                            items(genre.subGenres) { subGenre ->
                                Surface(
                                    shape = CircleShape,
                                    color = Color.White.copy(alpha = 0.25f),
                                    border = null
                                ) {
                                    Text(
                                        text = subGenre,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                        color = Color.White,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WatercolorBackground(baseColor: Color) {
    Canvas(modifier = Modifier.fillMaxSize().alpha(0.3f)) {
        val width = size.width
        val height = size.height

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White, Color.Transparent),
                center = center.copy(x = width * 0.8f, y = height * 0.2f),
                radius = width * 0.6f
            ),
            center = center.copy(x = width * 0.8f, y = height * 0.2f),
            radius = width * 0.6f
        )
        
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(baseColor.copy(alpha = 0.5f), Color.Transparent),
                center = center.copy(x = width * 0.2f, y = height * 0.8f),
                radius = width * 0.8f
            ),
            center = center.copy(x = width * 0.2f, y = height * 0.8f),
            radius = width * 0.8f
        )
    }
}

@Composable
fun HiddenGemsSection(books: List<Book>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Color(0xFFFFBF00).copy(alpha = 0.12f)) // Rich Amber background
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.AutoAwesome,
                    contentDescription = null,
                    tint = Color(0xFFFFBF00),
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "AI-curated: Hidden Gems",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4E342E)
                )
            }
        }
        Text(
            text = "Unique voices with fewer than 10k ratings",
            fontSize = 12.sp,
            color = Color(0xFF795548),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(bottom = 4.dp)
        ) {
            items(books) { book ->
                BookGemCard(book)
            }
        }
    }
}

@Composable
fun BookGemCard(book: Book) {
    Card(
        modifier = Modifier.width(160.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFFEFEBE9), Color(0xFFD7CCC8))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = book.genre.take(1),
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White.copy(alpha = 0.5f)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = book.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                minLines = 2,
                color = Color(0xFF26215C)
            )
            Text(
                text = book.author,
                fontSize = 12.sp,
                color = Color(0xFF888780),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFFFFE082),
                modifier = Modifier.align(Alignment.Start)
            ) {
                Text(
                    text = "Fewer than 10k ratings",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    fontSize = 9.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFFBF360C)
                )
            }
        }
    }
}
