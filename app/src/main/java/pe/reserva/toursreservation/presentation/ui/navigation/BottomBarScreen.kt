package pe.reserva.toursreservation.presentation.ui.navigation


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomBarScreen(val route: String, val title: String, val icon: ImageVector) {
    object Home_main : BottomBarScreen("home_main", "Inicio", Icons.Default.Home)
    object Reservation : BottomBarScreen("reservation", "Reservacion", Icons.Default.AddCircle)
    object Profile : BottomBarScreen("profile", "Perfil", Icons.Default.Person)
}
