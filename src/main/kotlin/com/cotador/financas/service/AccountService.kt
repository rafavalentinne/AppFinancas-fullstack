package com.cotador.financas.service

import com.cotador.financas.dto.AccountResponse
import com.cotador.financas.repository.AccountRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class AccountService(private val repository: AccountRepository) {

    @Transactional(readOnly = true)
    fun listAll(): List<AccountResponse> {
        return repository.findAll()
            .map { AccountResponse(it) }
    }
}