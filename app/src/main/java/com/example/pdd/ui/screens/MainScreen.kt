package com.example.pdd.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

sealed class BottomNavItem(val route: String, val icon: ImageVector, val selectedIcon: ImageVector, val label: String) {
    object Home : BottomNavItem("home_tab", Icons.Outlined.Home, Icons.Filled.Home, "Home")
    object Community : BottomNavItem("community_tab", Icons.Outlined.Groups, Icons.Filled.Groups, "Feed")
    object Library : BottomNavItem("library_tab", Icons.Outlined.CollectionsBookmark, Icons.Filled.CollectionsBookmark, "Library")
    object Companion : BottomNavItem("companion_tab", Icons.Outlined.AutoAwesome, Icons.Filled.AutoAwesome, "Companion")
    object Profile : BottomNavItem("profile_tab", Icons.Outlined.Person, Icons.Filled.Person, "Profile")
}

@Composable
fun MainScreen(rootNavController: NavController) {
    val bottomNavController = rememberNavController()
    val navBackStackEntry by bottomNavController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                val items = listOf(
                    BottomNavItem.Home,
                    BottomNavItem.Community,
                    BottomNavItem.Library,
                    BottomNavItem.Companion,
                    BottomNavItem.Profile
                )
                items.forEach { item ->
                    val isSelected = currentRoute == item.route
                    NavigationBarItem(
                        icon = { Icon(if (isSelected) item.selectedIcon else item.icon, contentDescription = item.label) },
                        label = { Text(item.label, fontSize = 10.sp) },
                        selected = isSelected,
                        onClick = {
                            if (currentRoute != item.route) {
                                bottomNavController.navigate(item.route) {
                                    popUpTo(bottomNavController.graph.startDestinationId) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color(0xFF3C3489),
                            selectedTextColor = Color(0xFF3C3489),
                            indicatorColor = Color(0xFFEEEDFE),
                            unselectedIconColor = Color(0xFF888780),
                            unselectedTextColor = Color(0xFF888780)
                        )
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = bottomNavController,
            startDestination = BottomNavItem.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(BottomNavItem.Home.route) {
                HomeScreen(bottomNavController)
            }
            composable(BottomNavItem.Community.route) {
                FriendFeedScreen(rootNavController)
            }
            composable(BottomNavItem.Library.route) {
                MyLibraryScreen(rootNavController)
            }
            composable(BottomNavItem.Companion.route) {
                CompanionChatScreen(rootNavController)
            }
            composable(BottomNavItem.Profile.route) {
                UserProfileScreen(rootNavController)
            }
            composable("discover_tab") {
                GenreExplorerScreen(rootNavController)
            }
        }
    }
}

@Composable
fun PlaceholderScreen(name: String) {
    Box(
        modifier = Modifier.fillMaxSize()
            .background(Color(0xFFFAF8F3)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "$name Screen", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF26215C))
    }
}
