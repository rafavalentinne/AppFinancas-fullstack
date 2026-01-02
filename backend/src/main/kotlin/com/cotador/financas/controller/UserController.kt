package com.cotador.financas.controller

import com.cotador.financas.repository.UserRepository
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

// Pequeno DTO para não expor a senha no JSON
data class UserResponse(val id: UUID, val name: String, val email: String)

@RestController
@RequestMapping("/users")
class UserController(private val repository: UserRepository) {

    @GetMapping
    fun listar(): List<UserResponse> {
        return repository.findAll().map {
            UserResponse(it.id!!, it.name, it.email)
        }
    }
}