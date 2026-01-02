package com.cotador.financas.controller

import com.cotador.financas.dto.AccountResponse
import com.cotador.financas.service.AccountService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/accounts")
class AccountController(private val service: AccountService) {

    @GetMapping
    fun listar(): List<AccountResponse> {
        return service.listAll()
    }
}