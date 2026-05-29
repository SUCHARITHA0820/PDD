package com.example.pdd.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShareQuoteScreen(navController: NavController) {
    var selectedTemplate by remember { mutableStateOf("Parchment") }
    var selectedFont by remember { mutableStateOf("Playfair") }
    var selectedColor by remember { mutableStateOf(Color(0xFFFAF1D9)) }

    val templates = listOf("Parchment", "Dark Mode", "Minimal", "Illustrated", "Brand", "Handwritten")
    val fonts = listOf("Playfair", "Cormorant", "DM Serif", "Georgia")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Share Quote", fontFamily = PlayfairDisplay, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    TextButton(onClick = { }) { Text("Preview", fontWeight = FontWeight.Bold) }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color.White
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Quote Card Preview
            QuoteCardPreview(
                template = selectedTemplate,
                font = selectedFont,
                bgColor = selectedColor
            )

            Spacer(Modifier.height(32.dp))

            // Templates
            SectionTitle("Template Style")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(templates) { template ->
                    TemplateItem(
                        name = template,
                        isSelected = selectedTemplate == template,
                        onClick = { selectedTemplate = template }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Font Selector
            SectionTitle("Font Family")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(fonts) { font ->
                    FilterChip(
                        selected = selectedFont == font,
                        onClick = { selectedFont = font },
                        label = { Text(font) }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Colors
            SectionTitle("Background Color")
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(listOf(Color(0xFFFAF1D9), Color(0xFFE3F2FD), Color(0xFFF1F8E9), Color(0xFF3C3489), Color(0xFF212121))) { color ->
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(color)
                            .border(if (selectedColor == color) 2.dp else 0.dp, Color.Black, CircleShape)
                            .clickable { selectedColor = color }
                    )
                }
            }
            
            Spacer(Modifier.height(40.dp))
            
            // Bottom Action Bar
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                ActionButton(Icons.Outlined.Download, "Download")
                ActionButton(Icons.Outlined.Share, "Instagram")
                ActionButton(Icons.Outlined.ContentCopy, "Copy Link")
                ActionButton(Icons.Outlined.AutoFixHigh, "Stories")
            }
        }
    }
}

@Composable
fun QuoteCardPreview(template: String, font: String, bgColor: Color) {
    Card(
        modifier = Modifier
            .aspectRatio(1f)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    if (template == "Brand") Brush.verticalGradient(listOf(Color(0xFF3C3489), Color(0xFF6A5ACD)))
                    else Brush.verticalGradient(listOf(bgColor, bgColor))
                )
                .padding(32.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    Icons.Default.FormatQuote,
                    contentDescription = null,
                    tint = if (template == "Dark Mode" || template == "Brand") Color.White.copy(alpha = 0.3f) else Color.Black.copy(alpha = 0.1f),
                    modifier = Modifier.size(48.dp)
                )
                Text(
                    "The only way out of the labyrinth of suffering is to forgive.",
                    fontFamily = PlayfairDisplay,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = if (template == "Dark Mode" || template == "Brand") Color.White else Color(0xFF26215C),
                    lineHeight = 36.sp
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    "— Looking for Alaska, John Green",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (template == "Dark Mode" || template == "Brand") Color.White.copy(alpha = 0.7f) else Color.Gray
                )
            }
            
            // Footer
            Row(
                modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    "PageMind",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    letterSpacing = 2.sp,
                    color = if (template == "Dark Mode" || template == "Brand") Color.White.copy(alpha = 0.5f) else Color.Gray.copy(alpha = 0.5f)
                )
            }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        color = Color.Gray,
        modifier = Modifier.padding(bottom = 12.dp).fillMaxWidth()
    )
}

@Composable
fun TemplateItem(name: String, isSelected: Boolean, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(width = 80.dp, height = 100.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(if (isSelected) Color(0xFFEEEDFE) else Color(0xFFF5F5F5))
                .border(if (isSelected) 2.dp else 0.dp, Color(0xFF3C3489), RoundedCornerShape(8.dp))
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Text(name.take(1), fontWeight = FontWeight.Bold, fontSize = 24.sp, color = if (isSelected) Color(0xFF3C3489) else Color.Gray)
        }
        Spacer(Modifier.height(4.dp))
        Text(name, fontSize = 11.sp, color = if (isSelected) Color(0xFF3C3489) else Color.Gray)
    }
}

@Composable
fun ActionButton(icon: ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            shape = CircleShape,
            color = Color(0xFFF5F5F5),
            modifier = Modifier.size(48.dp).clickable { }
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = label, modifier = Modifier.size(20.dp))
            }
        }
        Spacer(Modifier.height(4.dp))
        Text(label, fontSize = 10.sp, color = Color.Gray)
    }
}
