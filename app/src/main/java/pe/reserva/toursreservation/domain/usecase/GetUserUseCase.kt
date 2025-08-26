package pe.reserva.toursreservation.domain.usecase

import pe.reserva.toursreservation.domain.model.User
import pe.reserva.toursreservation.domain.repository.UserRepository

class GetUserUseCase(private val repository: UserRepository) {
    fun execute(): User = repository.getUser()
}
