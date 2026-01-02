package com.cotador.financas.controller

import com.cotador.financas.dto.TransactionRequest
import com.cotador.financas.dto.TransactionResponse
import com.cotador.financas.service.TransactionService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import java.time.LocalDate
import java.util.UUID

@RestController
@RequestMapping("/transactions")
class TransactionController(
    private val service: TransactionService
) {

    // --- ATUALIZADO: Aceita parâmetros na URL ---
    // Exemplo: /transactions/SEU_ID?start=2024-01-01&end=2024-01-31
    @GetMapping("/{userId}")
    fun listar(
        @PathVariable userId: UUID,
        @RequestParam(required = false) start: LocalDate?,
        @RequestParam(required = false) end: LocalDate?
    ): List<TransactionResponse> {
        return service.listAll(userId, start, end)
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun criar(@RequestBody @Valid request: TransactionRequest): TransactionResponse {
        return service.create(request)
    }
}