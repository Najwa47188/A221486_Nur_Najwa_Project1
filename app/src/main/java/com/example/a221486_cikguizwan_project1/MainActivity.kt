package com.example.a221486_cikguizwan_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Kita guna MaterialTheme terus supaya error 'Unresolved Theme' hilang
            MaterialTheme {
                val navController = rememberNavController()
                val fitViewModel: FitViewModel = viewModel()
                val snackbarHostState = remember { SnackbarHostState() }

                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    bottomBar = { AppBottomNavigation(navController) }
                ) { innerPadding ->
                    // Semua NavHost mesti di dalam Scaffold block untuk elak context error
                    NavHost(
                        navController = navController,
                        startDestination = "me",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("me") {
                            MeScreen(fitViewModel, navController, snackbarHostState)
                        }
                        composable("together") {
                            TogetherScreen(fitViewModel, navController)
                        }
                        composable("summary") {
                            SummaryScreen(fitViewModel, navController)
                        }
                        composable("more") {
                            MoreScreen(navController)
                        }
                        composable("profile_display") {
                            ProfileDisplayScreen(fitViewModel, navController)
                        }
                        composable("edit_profile") {
                            EditProfileScreen(fitViewModel, navController)
                        }
                        composable("details/{activityName}") { backStackEntry ->
                            val activityName = backStackEntry.arguments?.getString("activityName")
                            HealthDetailScreen(activityName, navController)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AppBottomNavigation(navController: NavHostController) {
    NavigationBar(containerColor = Color.White) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        NavigationBarItem(
            selected = currentRoute == "me",
            onClick = { navController.navigate("me") { launchSingleTop = true } },
            icon = { Icon(Icons.Default.Person, null) },
            label = { Text("Me") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF8BC34A), indicatorColor = Color.Transparent)
        )

        NavigationBarItem(
            selected = currentRoute == "together",
            onClick = { navController.navigate("together") { launchSingleTop = true } },
            icon = { Icon(Icons.Default.Face, null) },
            label = { Text("Together") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF8BC34A), indicatorColor = Color.Transparent)
        )

        NavigationBarItem(
            selected = currentRoute == "summary",
            onClick = { navController.navigate("summary") { launchSingleTop = true } },
            icon = { Icon(Icons.AutoMirrored.Filled.List, null) },
            label = { Text("Summary") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF8BC34A), indicatorColor = Color.Transparent)
        )

        NavigationBarItem(
            selected = currentRoute == "more" || currentRoute == "profile_display" || currentRoute == "edit_profile",
            onClick = { navController.navigate("more") { launchSingleTop = true } },
            icon = { Icon(Icons.Default.Menu, null) },
            label = { Text("More") },
            colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF8BC34A), indicatorColor = Color.Transparent)
        )
    }
}