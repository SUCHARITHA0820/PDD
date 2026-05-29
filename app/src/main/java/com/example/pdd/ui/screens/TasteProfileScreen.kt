package com.example.pdd.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.TrendingUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.pdd.viewmodel.OnboardingViewModel

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun TasteProfileScreen(navController: NavController, viewModel: OnboardingViewModel = hiltViewModel()) {

    val selectedGenres = viewModel.selectedGenres
    val moodValue by viewModel.moodValue.collectAsState()
    val authorQuery by viewModel.authorQuery.collectAsState()
    val selectedAuthors = viewModel.selectedAuthors
    val authorSuggestions by viewModel.authorSuggestions.collectAsState()

    data class Genre(val name: String, val icon: ImageVector)
    val genres = listOf(
        Genre("Literary Fiction", Icons.Outlined.AutoStories),
        Genre("Science Fiction", Icons.Outlined.RocketLaunch),
        Genre("Mystery", Icons.Outlined.Search),
        Genre("Romance", Icons.Outlined.Favorite),
        Genre("History", Icons.Outlined.AccountBalance),
        Genre("Self-Help", Icons.Outlined.Lightbulb),
        Genre("Fantasy", Icons.Outlined.AutoAwesome),
        Genre("Biography", Icons.Outlined.Person),
        Genre("Horror", Icons.Outlined.DarkMode),
        Genre("Business", Icons.AutoMirrored.Outlined.TrendingUp),
        Genre("Poetry", Icons.Outlined.Edit),
        Genre("Comics", Icons.Outlined.Draw)
    )

    Scaffold(
        topBar = {
            LinearProgressIndicator(
                progress = { 0.5f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp),
                color = Color(0xFF3C3489),
                trackColor = Color(0xFFD3D1C7)
            )
        },
        containerColor = Color(0xFFFAF8F3)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            // HEADER:
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.AutoAwesome,
                    contentDescription = null,
                    tint = Color(0xFF7F77DD),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "What do you love to read?",
                    fontSize = 22.sp,
                    fontFamily = PlayfairDisplay,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF26215C)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Your AI companion will learn from this",
                fontSize = 13.sp,
                color = Color(0xFF888780)
            )
            Spacer(modifier = Modifier.height(24.dp))

            // GENRE GRID:
            Text(
                text = "CHOOSE YOUR GENRES",
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                color = Color(0xFF888780),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                genres.forEach { genre ->
                    val selected = genre.name in selectedGenres
                    FilterChip(
                        selected = selected,
                        onClick = {
                            if (selected) selectedGenres.remove(genre.name)
                            else selectedGenres.add(genre.name)
                        },
                        label = { Text(genre.name, fontSize = 13.sp) },
                        leadingIcon = { Icon(genre.icon, null, modifier = Modifier.size(16.dp)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF3C3489),
                            selectedLabelColor = Color(0xFFCECBF6),
                            selectedLeadingIconColor = Color(0xFFCECBF6),
                            containerColor = Color(0xFFEEEDFE),
                            labelColor = Color(0xFF534AB7)
                        ),
                        shape = RoundedCornerShape(50)
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            // MOOD SLIDER:
            Text(
                text = "READING MOOD",
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                color = Color(0xFF888780),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            Slider(
                value = moodValue,
                onValueChange = viewModel::setMood,
                colors = SliderDefaults.colors(
                    thumbColor = Color(0xFFD4A843),
                    activeTrackColor = Color(0xFF3C3489),
                    inactiveTrackColor = Color(0xFFD3D1C7)
                )
            )
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("Light & Fun", fontSize = 11.sp, color = Color(0xFF888780))
                Text("Dark & Dense", fontSize = 11.sp, color = Color(0xFF888780))
            }
            Spacer(modifier = Modifier.height(24.dp))

            // AUTHOR AUTOCOMPLETE:
            Text(
                text = "FAVOURITE AUTHORS",
                fontSize = 11.sp,
                letterSpacing = 1.sp,
                color = Color(0xFF888780),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            
            Box {
                OutlinedTextField(
                    value = authorQuery,
                    onValueChange = viewModel::setAuthorQuery,
                    placeholder = { Text("Type an author name...", color = Color(0xFF888780)) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFFD4A843),
                        unfocusedBorderColor = Color(0xFFD3D1C7),
                        focusedLabelColor = Color(0xFFD4A843)
                    )
                )
                
                if (authorSuggestions.isNotEmpty()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 64.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Column {
                            authorSuggestions.forEach { suggestion ->
                                DropdownMenuItem(
                                    text = { Text(suggestion) },
                                    onClick = { viewModel.addAuthor(suggestion) }
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                selectedAuthors.forEach { author ->
                    AssistChip(
                        onClick = { viewModel.removeAuthor(author) },
                        label = { Text(author, fontSize = 12.sp) },
                        trailingIcon = { Icon(Icons.Default.Close, null, modifier = Modifier.size(14.dp)) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = Color(0xFFFAEEDA),
                            labelColor = Color(0xFF633806)
                        ),
                        shape = RoundedCornerShape(50)
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.AutoAwesome,
                    contentDescription = null,
                    tint = Color(0xFF7F77DD),
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "Our AI refines these as you read",
                    fontSize = 11.sp,
                    color = Color(0xFF888780),
                    fontStyle = FontStyle.Italic
                )
            }
            Spacer(modifier = Modifier.height(40.dp))

            // CTA BUTTON:
            val canContinue = selectedGenres.size >= 3
            Button(
                onClick = { navController.navigate("reading_habits") },
                enabled = canContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3C3489),
                    contentColor = Color(0xFFCECBF6),
                    disabledContainerColor = Color(0xFFD3D1C7),
                    disabledContentColor = Color(0xFF888780)
                )
            ) {
                Text("Continue", fontSize = 15.sp, fontWeight = FontWeight.Medium)
            }
            
            if (!canContinue) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Select at least 3 genres to continue",
                    fontSize = 12.sp,
                    color = Color(0xFFD85A30),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
