package com.example.pdd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pdd.ui.screens.AchievementsScreen
import com.example.pdd.ui.screens.AiSettingsScreen
import com.example.pdd.ui.screens.AiSummaryScreen
import com.example.pdd.ui.screens.BookClubsScreen
import com.example.pdd.ui.screens.BookDetailScreen
import com.example.pdd.ui.screens.BookNotesScreen
import com.example.pdd.ui.screens.ChapterChatScreen
import com.example.pdd.ui.screens.DeepDiveScreen
import com.example.pdd.ui.screens.EditProfileScreen
import com.example.pdd.ui.screens.FriendFeedScreen
import com.example.pdd.ui.screens.HighlightsScreen
import com.example.pdd.ui.screens.LoginScreen
import com.example.pdd.ui.screens.MainScreen
import com.example.pdd.ui.screens.MoodRecommenderScreen
import com.example.pdd.ui.screens.MyLibraryScreen
import com.example.pdd.ui.screens.OnboardingCarouselScreen
import com.example.pdd.ui.screens.ReadingGoalsScreen
import com.example.pdd.ui.screens.ReadingHabitsScreen
import com.example.pdd.ui.screens.ReadingListScreen
import com.example.pdd.ui.screens.ReadingStatsScreen
import com.example.pdd.ui.screens.ReadingTimerScreen
import com.example.pdd.ui.screens.ShareQuoteScreen
import com.example.pdd.ui.screens.ShelvesScreen
import com.example.pdd.ui.screens.SignupScreen
import com.example.pdd.ui.screens.SplashScreen
import com.example.pdd.ui.screens.TasteProfileScreen
import com.example.pdd.ui.screens.UserProfileScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(navController)
        }
        composable("onboarding_carousel") {
            OnboardingCarouselScreen(navController)
        }
        composable("signup") {
            SignupScreen(navController)
        }
        composable("login") {
            LoginScreen(navController)
        }
        composable("taste_profile") {
            TasteProfileScreen(navController)
        }
        composable("reading_habits") {
            ReadingHabitsScreen(navController)
        }
        composable("home") {
            MainScreen(navController)
        }
        composable("book_detail") {
            BookDetailScreen(navController)
        }
        composable("deep_dive") {
            DeepDiveScreen(navController)
        }
        composable("chapter_chat") {
            ChapterChatScreen(navController)
        }
        composable("ai_summary") {
            AiSummaryScreen(navController)
        }
        composable("mood_recommender") {
            MoodRecommenderScreen(navController)
        }
        composable("highlights") {
            HighlightsScreen(navController)
        }
        composable("reading_timer") {
            ReadingTimerScreen(navController)
        }
        composable("book_notes") {
            BookNotesScreen(navController)
        }
        composable("reading_stats") {
            ReadingStatsScreen(navController)
        }
        composable("my_library") {
            MyLibraryScreen(navController)
        }
        composable("shelves") {
            ShelvesScreen(navController)
        }
        composable("reading_list") {
            ReadingListScreen(navController)
        }
        composable("reading_goals") {
            ReadingGoalsScreen(navController)
        }
        composable("achievements") {
            AchievementsScreen(navController)
        }
        composable("book_clubs") {
            BookClubsScreen(navController)
        }
        composable("share_quote") {
            ShareQuoteScreen(navController)
        }
        composable("ai_settings") {
            AiSettingsScreen(navController)
        }
        composable("user_profile") {
            UserProfileScreen(navController)
        }
        composable("edit_profile") {
            EditProfileScreen(navController)
        }
    }
}
