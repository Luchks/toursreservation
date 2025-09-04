package pe.reserva.toursreservation.presentation.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import pe.reserva.toursreservation.presentation.ui.Home_mainScreen
import pe.reserva.toursreservation.presentation.ui.ProfileScreen
import pe.reserva.toursreservation.presentation.ui.ReservationScreen

@Composable
fun HomeScreen(navController: NavHostController) {
    val bottomNavController = rememberNavController()

    val tabs = listOf(
        BottomBarScreen.Home_main,
        BottomBarScreen.Reservation,
        BottomBarScreen.Profile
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
            startDestination = BottomBarScreen.Home_main.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(BottomBarScreen.Home_main.route) { Home_mainScreen() }
            composable(BottomBarScreen.Reservation.route) { ReservationScreen() }
            composable(BottomBarScreen.Profile.route) { ProfileScreen() }
        }
    }
}
