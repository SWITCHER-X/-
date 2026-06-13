package com.nexus.android.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.nexus.android.ui.screens.*

sealed class Screen(val route: String) {
    data object Chat : Screen("chat")
    data object History : Screen("history")
    data object Memory : Screen("memory")
    data object Usage : Screen("usage")
    data object Settings : Screen("settings")
    data object Templates : Screen("templates")
}

@Composable
fun NexusNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screen.Chat.route) {
        composable(Screen.Chat.route) { ChatScreen() }
        composable(Screen.History.route) { HistoryScreen() }
        composable(Screen.Memory.route) { MemoryScreen() }
        composable(Screen.Usage.route) { UsageScreen() }
        composable(Screen.Settings.route) { SettingsScreen() }
        composable(Screen.Templates.route) { TemplatesScreen() }
    }
}
