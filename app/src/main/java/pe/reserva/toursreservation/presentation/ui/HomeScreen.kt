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
import pe.reserva.toursreservation.presentation.navigation.BottomNavItem

@Composable
fun HomeScreen(navController: NavHostController) {
    val tabs = listOf(
        BottomNavItem("home_main", "Inicio", Icons.Default.Home),
        BottomNavItem("reservation", "Reservacion", Icons.Default.AddCircle),
        BottomNavItem("profile", "Perfil", Icons.Default.Person)
    )
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.title) },
                        label = { Text(item.title) },
                        selected = selectedTab == index,
                        onClick = { selectedTab = index }
                    )
                }
            }
        }
    ) { padding ->
        when (selectedTab) {
            0 -> MainScreen(modifier = Modifier.padding(padding))
            1 -> ReservationScreen(modifier = Modifier.padding(padding))
            2 -> ProfileScreen(modifier = Modifier.padding(padding))
        }
    }
}

