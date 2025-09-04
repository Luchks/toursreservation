package pe.reserva.toursreservation.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import pe.reserva.toursreservation.presentation.viewmodel.UserViewModel

@Composable
fun Home_mainScreen(
    modifier: Modifier = Modifier,
    userViewModel: UserViewModel = viewModel()) {
    val user = userViewModel.user.observeAsState()

    user.value?.let {
        Text(text = "Hola ${it.name}")
    } ?: Text(text = "Cargando usuario...")
}
