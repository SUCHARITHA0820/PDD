package com.example.pdd.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var showFilters by remember { mutableStateOf(false) }
    val recentSearches = remember { mutableStateListOf("Dune", "History of Art", "Ted Chiang") }
    val sheetState = rememberModalBottomSheetState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showFilters = true },
                containerColor = Color(0xFF3C3489),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.FilterList, contentDescription = "Filters")
            }
        },
        containerColor = Color(0xFFFAF8F3)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // SEARCH HEADER
            SearchChatInput(
                query = searchQuery,
                onQueryChange = { searchQuery = it }
            )

            if (searchQuery.isEmpty()) {
                InitialSearchState(
                    recentSearches = recentSearches,
                    onRecentClear = { recentSearches.clear() },
                    onSuggestionClick = { searchQuery = it }
                )
            } else {
                SearchResultsContent(
                    query = searchQuery,
                    onDismissRewrite = { /* Handle dismiss */ }
                )
            }
        }

        if (showFilters) {
            ModalBottomSheet(
                onDismissRequest = { showFilters = false },
                sheetState = sheetState,
                containerColor = Color.White
            ) {
                FilterBottomSheetContent()
            }
        }
    }
}

@Composable
fun SearchChatInput(query: String, onQueryChange: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
            .height(56.dp)
            .background(Color.White, RoundedCornerShape(28.dp))
            .border(1.dp, Color(0xFFD3D1C7), RoundedCornerShape(28.dp))
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF3C3489))
            Spacer(Modifier.width(12.dp))
            TextField(
                value = query,
                onValueChange = onQueryChange,
                placeholder = { 
                    Text(
                        "Ask anything — author, theme, vibe…", 
                        fontSize = 15.sp,
                        color = Color(0xFF888780)
                    ) 
                },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                ),
                singleLine = true
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InitialSearchState(
    recentSearches: List<String>,
    onRecentClear: () -> Unit,
    onSuggestionClick: (String) -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 24.dp)) {
        Text(
            "Try asking:",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF26215C)
        )
        Spacer(Modifier.height(12.dp))
        val suggestions = listOf(
            "a sad book set in Paris",
            "sci-fi under 300 pages",
            "something like Project Hail Mary"
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            suggestions.forEach { suggestion ->
                SuggestionChip(suggestion, onClick = { onSuggestionClick(suggestion) })
            }
        }

        if (recentSearches.isNotEmpty()) {
            Spacer(Modifier.height(32.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Recent Searches",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF26215C)
                )
                TextButton(onClick = onRecentClear) {
                    Text("Clear", color = Color(0xFF888780), fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(8.dp))
            recentSearches.forEach { search ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.History, contentDescription = null, tint = Color(0xFFD3D1C7), modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(12.dp))
                    Text(search, color = Color(0xFF534AB7), fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun SuggestionChip(text: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFEEEDFE),
        border = BorderStroke(1.dp, Color(0xFFCECBF6))
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            fontSize = 13.sp,
            color = Color(0xFF3C3489)
        )
    }
}

@Composable
fun SearchResultsContent(query: String, onDismissRewrite: () -> Unit) {
    Column {
        // AI QUERY REWRITE BANNER
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            color = Color(0xFF3C3489),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Stars, contentDescription = null, tint = Color(0xFFD4A843), modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Searching for: melancholic French literary fiction",
                    color = Color.White,
                    fontSize = 12.sp,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onDismissRewrite, modifier = Modifier.size(16.dp)) {
                    Icon(Icons.Default.Close, contentDescription = null, tint = Color.White)
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(5) {
                SearchResultCard()
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun SearchResultCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp)) {
            // Book Cover
            Box(
                modifier = Modifier
                    .size(width = 70.dp, height = 100.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFEEEDFE))
            )

            Spacer(Modifier.width(16.dp))

            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        "Book Title",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF26215C)
                    )
                    Spacer(Modifier.width(8.dp))
                    Surface(
                        color = Color(0xFFFAF1D9),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            "Fiction",
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            fontSize = 10.sp,
                            color = Color(0xFF633806),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Text("Author Name", fontSize = 13.sp, color = Color(0xFF888780))
                
                Spacer(Modifier.height(12.dp))
                
                // AI Note
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Stars, contentDescription = null, tint = Color(0xFF7F77DD), modifier = Modifier.size(12.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        "Matches your mood for 'solitude'",
                        fontSize = 11.sp,
                        fontStyle = FontStyle.Italic,
                        color = Color(0xFF534AB7)
                    )
                }
            }
        }
    }
}

@Composable
fun FilterBottomSheetContent() {
    Column(
        modifier = Modifier
            .padding(24.dp)
            .fillMaxWidth()
    ) {
        Text("Search Filters", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF26215C))
        Spacer(Modifier.height(24.dp))
        
        FilterSlider("Year", "1900 - 2024")
        FilterSlider("Pages", "0 - 1000+")
        FilterSlider("Rating", "4.0+")
        
        Spacer(Modifier.height(16.dp))
        Text("Genres", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color(0xFF26215C))
        Spacer(Modifier.height(12.dp))
        
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Sci-Fi", "Classic", "Poetry").forEach {
                FilterChip(
                    selected = it == "Sci-Fi",
                    onClick = { },
                    label = { Text(it) }
                )
            }
        }
        Spacer(Modifier.height(40.dp))
        
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3C3489)),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Apply Filters")
        }
    }
}

@Composable
fun FilterSlider(label: String, valueLabel: String) {
    Column(modifier = Modifier.padding(bottom = 20.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(valueLabel, fontSize = 14.sp, color = Color(0xFF3C3489))
        }
        Slider(
            value = 0.5f,
            onValueChange = { },
            colors = SliderDefaults.colors(
                thumbColor = Color(0xFFD4A843),
                activeTrackColor = Color(0xFF3C3489)
            )
        )
    }
}
