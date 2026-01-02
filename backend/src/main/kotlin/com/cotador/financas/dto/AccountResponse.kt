package com.cotador.financas.dto

import com.cotador.financas.model.Account
import java.util.UUID

data class AccountResponse(
    val id: UUID,
    val name: String,
    val currency: String
) {
    constructor(account: Account) : this(
        id = account.id!!,
        name = account.name,
        currency = account.currency
    )
}