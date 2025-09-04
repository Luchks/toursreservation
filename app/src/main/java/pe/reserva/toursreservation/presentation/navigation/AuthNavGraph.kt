package pe.reserva.toursreservation.presentation.navigation


import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import pe.reserva.toursreservation.presentation.login.LoginScreen

fun NavGraphBuilder.authNavGraph(navController: NavHostController) {
    navigation(
        startDestination = "login",
        route = "auth"
    ) {
        composable("login") {
            LoginScreen(onLoginSuccess = {
                navController.navigate("home_root") {
                    popUpTo("auth") { inclusive = true }
                }
            })
        }
    }
}

