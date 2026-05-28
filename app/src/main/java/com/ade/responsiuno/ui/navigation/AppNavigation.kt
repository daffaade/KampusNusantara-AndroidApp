package com.ade.responsiuno.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import UniversitasViewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import com.ade.responsiuno.ui.screens.HomeScreen
import com.ade.responsiuno.ui.screens.DaftarScreen
import com.ade.responsiuno.ui.screens.DetailScreen
import com.ade.responsiuno.ui.screens.ProfilScreen


sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Home   : Screen("home",   "Home",   Icons.Default.Home)
    object Daftar : Screen("daftar", "Daftar", Icons.Default.List)
    object Profil : Screen("profil", "Profil", Icons.Default.Person)
}

@Composable
fun AppNavigation(navController: NavHostController, viewModel: UniversitasViewModel) {
    val items = listOf(Screen.Home, Screen.Daftar, Screen.Profil)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.label) },
                        label = { Text(screen.label) },
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = Screen.Home.route) {
            composable(Screen.Home.route)   { HomeScreen() }
            composable(Screen.Daftar.route) {
                DaftarScreen(viewModel) { id ->
                    navController.navigate("detail/$id")
                }
            }
            composable("detail/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
                val uni = id?.let { viewModel.getById(it) }
                if (uni != null) DetailScreen(uni, navController)
            }
            composable(Screen.Profil.route) { ProfilScreen() }
        }
    }
}