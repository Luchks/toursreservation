package pe.reserva.toursreservation.presentation.home.menu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

@Composable
fun Menu1DetailScreen(navController: NavHostController, id: String?) {
    Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Detalle de item: $id")
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver")
        }
    }
}
