package com.cotador.financas.dto

import com.cotador.financas.model.Transaction
import com.cotador.financas.model.TransactionType
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

data class TransactionRequest(
    @field:NotNull val accountId: UUID,
    @field:NotNull val categoryId: UUID,
    @field:NotNull val userId: UUID, // Em app real, pegaríamos do Token JWT
    @field:NotNull @field:Positive val amount: BigDecimal,
    @field:NotNull val type: TransactionType,
    val description: String?,
    @field:NotNull val date: LocalDate
)