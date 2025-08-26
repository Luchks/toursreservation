package pe.reserva.toursreservation.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import pe.reserva.toursreservation.domain.model.User
import pe.reserva.toursreservation.domain.usecase.GetUserUseCase
import pe.reserva.toursreservation.data.repository.UserRepositoryImpl

class UserViewModel : ViewModel() {

    private val repository = UserRepositoryImpl()
    private val getUserUseCase = GetUserUseCase(repository)

    private val _user = MutableLiveData<User>()
    val user: LiveData<User> get() = _user

    fun loadUser() {
        _user.value = getUserUseCase.execute()
    }
}
