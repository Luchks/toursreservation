package pe.reserva.toursreservation.presentation.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import pe.reserva.toursreservation.presentation.navigation.BottomNavItem

@Composable
fun HomeScreen(navController: NavHostController) {
    val bottomNavController = rememberNavController()

    val tabs = listOf(
        BottomNavItem("home_main", "Inicio", Icons.Default.Home),
        BottomNavItem("reservation", "Reservacion", Icons.Default.AddCircle),
        BottomNavItem("profile", "Perfil", Icons.Default.Person)
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val currentRoute = bottomNavController.currentBackStackEntryFlow
                    .collectAsState(initial = bottomNavController.currentBackStackEntry)
                    .value?.destination?.route

                tabs.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) },
                        selected = currentRoute == item.route,
                        onClick = {
                            bottomNavController.navigate(item.route) {
                                launchSingleTop = true
                                restoreState = true
                                popUpTo(bottomNavController.graph.startDestinationId) {
                                    saveState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = bottomNavController,
            startDestination = "home_main",
            modifier = Modifier.padding(padding)
        ) {
            composable("home_main") { MainScreen() }
            composable("reservation") { ReservationScreen() }
            composable("profile") { ProfileScreen() }
        }
    }
}
