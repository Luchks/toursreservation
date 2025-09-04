package pe.reserva.toursreservation.presentation.home.menu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@Composable
fun Menu1Screen(navController: NavHostController) {
    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Menu 1 List Screen")
        Button(onClick = { navController.navigate("menu1_detail/42") }) {
            Text("Ir a detalle")
        }
    }
}
