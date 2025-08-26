package pe.reserva.toursreservation.data.repository

import pe.reserva.toursreservation.domain.model.User
import pe.reserva.toursreservation.domain.repository.UserRepository
import pe.reserva.toursreservation.data.model.UserEntity
class UserRepositoryImpl : UserRepository {
    override fun getUser(): User {
        // Aquí normalmente harías un fetch desde DB o API
    val entity = UserEntity(1, "Luis")
        return User(entity.id, entity.name)
    }
}
