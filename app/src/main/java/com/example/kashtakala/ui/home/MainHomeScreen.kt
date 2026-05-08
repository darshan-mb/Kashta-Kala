package com.example.kashtakala.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.kashtakala.ui.catalog.CatalogScreen
import com.example.kashtakala.ui.navigation.Screen
import com.example.kashtakala.ui.estimator.EstimatorScreen
import com.example.kashtakala.ui.portfolio.PortfolioScreen
import com.example.kashtakala.ui.chat.AIChatScreen
import com.example.kashtakala.ui.tools.ToolsScreen
import com.example.kashtakala.ui.quotes.QuoteBuilderScreen
import com.example.kashtakala.ui.quotes.QuotePreviewScreen
import com.example.kashtakala.ui.quotes.QuoteViewModel
import com.example.kashtakala.ui.profile.ProfileScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.text.font.FontWeight

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Catalog : BottomNavItem(Screen.Catalog.route, Icons.Default.List, "Catalog")
    object Estimator : BottomNavItem(Screen.Estimator.route, Icons.Default.Edit, "Estimator")
    object Quotes : BottomNavItem(Screen.Quotes.route, Icons.Default.Info, "Quotes")
    object Portfolio : BottomNavItem(Screen.Portfolio.route, Icons.Default.AccountBox, "Portfolio")
    object Tools : BottomNavItem(Screen.Tools.route, Icons.Default.Build, "Tools")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainHomeScreen(
    onNavigateToChat: () -> Unit
) {
    val navController = rememberNavController()
    val quoteViewModel: QuoteViewModel = hiltViewModel()
    val items = listOf(
        BottomNavItem.Catalog,
        BottomNavItem.Estimator,
        BottomNavItem.Quotes,
        BottomNavItem.Portfolio,
        BottomNavItem.Tools
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Kashta-Kala",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    ) 
                },
                actions = {
                    IconButton(onClick = onNavigateToChat) {
                        Icon(
                            Icons.AutoMirrored.Filled.Chat,
                            contentDescription = "AI Chat",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(onClick = { navController.navigate(Screen.Profile.route) }) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = null) },
                        label = { Text(item.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == item.route } == true,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Catalog.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Catalog.route) { 
                CatalogScreen(onAskKala = onNavigateToChat) 
            }
            composable(Screen.Estimator.route) { EstimatorScreen() }
            composable(Screen.Quotes.route) { 
                QuoteBuilderScreen(
                    viewModel = quoteViewModel,
                    onPreview = { navController.navigate(Screen.QuotePreview.route) }
                ) 
            }
            composable(Screen.QuotePreview.route) {
                QuotePreviewScreen(
                    viewModel = quoteViewModel,
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Portfolio.route) { PortfolioScreen(onAddProject = {}) }
            composable(Screen.Tools.route) { ToolsScreen() }
            composable(Screen.Profile.route) { 
                ProfileScreen(onBack = { navController.popBackStack() }) 
            }
        }
    }
}

@Composable
fun PortfolioScreenPlaceholder() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Portfolio Screen")
    }
}
