package com.example.pdd.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Bedtime
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material.icons.outlined.WbTwilight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.pdd.viewmodel.OnboardingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingHabitsScreen(navController: NavController, viewModel: OnboardingViewModel = hiltViewModel()) {

    val selectedDailyTime by viewModel.selectedDailyTime.collectAsState()
    val selectedTimes = viewModel.selectedTimes
    val selectedFormat by viewModel.selectedFormat.collectAsState()
    val selectedPace by viewModel.selectedPace.collectAsState()

    Scaffold(
        topBar = {
            Column {
                LinearProgressIndicator(
                    progress = { 1f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp),
                    color = Color(0xFF1D9E75),
                    trackColor = Color(0xFFD3D1C7)
                )
                TopAppBar(
                    title = { },
                    navigationIcon = {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFFAF8F3))
                )
            }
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
            Text(
                text = "Build your reading routine",
                fontSize = 22.sp,
                fontFamily = PlayfairDisplay,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF26215C)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "This helps PageMind tailor your experience",
                fontSize = 13.sp,
                color = Color(0xFF888780)
            )
            Spacer(modifier = Modifier.height(28.dp))

            // SECTION 1 — DAILY TIME:
            Text(
                text = "HOW MUCH DO YOU READ DAILY?",
                fontSize = 10.sp,
                letterSpacing = 1.sp,
                color = Color(0xFF888780),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("15 min", "30 min", "1 hr", "2 hrs+")) { option ->
                    val selected = option == selectedDailyTime
                    Surface(
                        onClick = { viewModel.setDailyTime(option) },
                        shape = RoundedCornerShape(50),
                        color = if (selected) Color(0xFF3C3489) else Color(0xFFEEEDFE),
                        border = BorderStroke(if (selected) 0.dp else 1.dp, Color(0xFFD3D1C7)),
                        modifier = Modifier.height(44.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 20.dp)) {
                            Text(
                                text = option,
                                fontSize = 14.sp,
                                fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
                                color = if (selected) Color(0xFFCECBF6) else Color(0xFF534AB7)
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(28.dp))

            // SECTION 2 — TIME OF DAY:
            Text(
                text = "WHEN DO YOU USUALLY READ?",
                fontSize = 10.sp,
                letterSpacing = 1.sp,
                color = Color(0xFF888780),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                val times = listOf(
                    Triple("Morning", Icons.Outlined.WbSunny, "Morning"),
                    Triple("Evening", Icons.Outlined.WbTwilight, "Evening"),
                    Triple("Night", Icons.Outlined.Bedtime, "Night")
                )
                times.forEach { (label, icon, key) ->
                    val selected = key in selectedTimes
                    Surface(
                        onClick = { if (selected) selectedTimes.remove(key) else selectedTimes.add(key) },
                        modifier = Modifier
                            .weight(1f)
                            .height(80.dp),
                        shape = RoundedCornerShape(14.dp),
                        color = if (selected) Color(0xFFEEEDFE) else Color.White,
                        border = BorderStroke(
                            if (selected) 1.5.dp else 0.5.dp,
                            if (selected) Color(0xFF7F77DD) else Color(0xFFD3D1C7)
                        )
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                modifier = Modifier.size(22.dp),
                                tint = if (selected) Color(0xFF3C3489) else Color(0xFF888780)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = label,
                                fontSize = 13.sp,
                                fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
                                color = if (selected) Color(0xFF3C3489) else Color(0xFF888780)
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(28.dp))

            // SECTION 3 — FORMAT:
            Text(
                text = "PREFERRED FORMAT",
                fontSize = 10.sp,
                letterSpacing = 1.sp,
                color = Color(0xFF888780),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                val formats = listOf("Physical", "eBook", "Audiobook")
                formats.forEachIndexed { i, format ->
                    SegmentedButton(
                        shape = SegmentedButtonDefaults.itemShape(index = i, count = formats.size),
                        selected = format == selectedFormat,
                        onClick = { viewModel.setFormat(format) },
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = Color(0xFF3C3489),
                            activeContentColor = Color(0xFFCECBF6),
                            inactiveContainerColor = Color.White,
                            inactiveContentColor = Color(0xFF534AB7)
                        )
                    ) {
                        Text(format, fontSize = 13.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))

            // SECTION 4 — PACE:
            Text(
                text = "READING PACE",
                fontSize = 10.sp,
                letterSpacing = 1.sp,
                color = Color(0xFF888780),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                val paces = listOf("Slow & Deep", "Balanced", "Fast")
                paces.forEachIndexed { i, pace ->
                    SegmentedButton(
                        shape = SegmentedButtonDefaults.itemShape(index = i, count = paces.size),
                        selected = pace == selectedPace,
                        onClick = { viewModel.setPace(pace) },
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = Color(0xFF3C3489),
                            activeContentColor = Color(0xFFCECBF6),
                            inactiveContainerColor = Color.White,
                            inactiveContentColor = Color(0xFF534AB7)
                        )
                    ) {
                        Text(pace, fontSize = 13.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(36.dp))

            // CTA:
            Button(
                onClick = {
                    viewModel.saveOnboarding()
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3C3489),
                    contentColor = Color(0xFFCECBF6)
                )
            ) {
                Text("Start My Journey", fontSize = 16.sp, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
