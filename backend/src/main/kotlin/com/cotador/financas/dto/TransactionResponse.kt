package com.cotador.financas.dto

import com.cotador.financas.model.Transaction
import com.cotador.financas.model.TransactionType
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

data class TransactionResponse(
    val id: UUID,
    val description: String?,
    val amount: BigDecimal,
    val type: TransactionType,
    val date: LocalDate,
    val categoryName: String,
    val accountName: String
) {
    // Construtor secundário para facilitar a conversão
    constructor(t: Transaction) : this(
        id = t.id!!,
        description = t.description,
        amount = t.amount,
        type = t.type,
        date = t.occurredAt,
        categoryName = t.category.name,
        accountName = t.account.name
    )
}