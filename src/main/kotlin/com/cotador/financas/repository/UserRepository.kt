package com.cotador.financas.repository

import com.cotador.financas.model.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID
import java.util.Optional

interface UserRepository : JpaRepository<User, UUID> {
    // O Spring cria o SQL disso sozinho só pelo nome do método!
    fun findByEmail(email: String): Optional<User>
}