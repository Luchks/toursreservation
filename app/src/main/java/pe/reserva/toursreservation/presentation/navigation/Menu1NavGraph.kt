package pe.reserva.toursreservation.presentation.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import pe.reserva.toursreservation.presentation.home.menu.Menu1Screen
import pe.reserva.toursreservation.presentation.home.menu.Menu1DetailScreen

fun NavGraphBuilder.menu1NavGraph(navController: NavHostController) {
    navigation(
        startDestination = "menu1_list",
        route = "menu1"
    ) {
        composable("menu1_list") { Menu1Screen(navController) }
        composable("menu1_detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            Menu1DetailScreen(navController, id)
        }
    }
}
