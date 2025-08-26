package pe.reserva.toursreservation.domain.repository

import pe.reserva.toursreservation.domain.model.User

interface UserRepository {
    fun getUser(): User
}
