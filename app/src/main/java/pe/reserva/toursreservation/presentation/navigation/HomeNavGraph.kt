package pe.reserva.toursreservation.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import pe.reserva.toursreservation.presentation.home.HomeScreen
import pe.reserva.toursreservation.presentation.home.menu.Menu2Screen
fun NavGraphBuilder.homeNavGraph(navController: NavHostController) {
    navigation(
        startDestination = "home",
        route = "home_root"
    ) {
        composable("home") {
            HomeScreen(navController)
        }
        menu1NavGraph(navController)
        composable("menu2") { Menu2Screen(navController) }
    }
}
