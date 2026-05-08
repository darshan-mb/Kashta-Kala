package com.example.kashtakala.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kashtakala.data.local.UserPreferences
import androidx.compose.runtime.*
import com.example.kashtakala.ui.onboarding.OnboardingScreen
import com.example.kashtakala.ui.home.MainHomeScreen
import com.example.kashtakala.ui.chat.AIChatScreen

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Home : Screen("home")
    object Catalog : Screen("catalog")
    object Estimator : Screen("estimator")
    object Quotes : Screen("quotes")
    object Portfolio : Screen("portfolio")
    object Chat : Screen("chat")
    object Profile : Screen("profile")
    object Tools : Screen("tools")
    object QuotePreview : Screen("quote_preview")
}

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = Screen.Onboarding.route) {
        composable(Screen.Onboarding.route) {
            OnboardingScreen(onComplete = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Onboarding.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Home.route) {
            MainHomeScreen(onNavigateToChat = {
                navController.navigate(Screen.Chat.route)
            })
        }
        composable(Screen.Chat.route) {
            AIChatScreen(onBack = { navController.popBackStack() })
        }
    }
}
