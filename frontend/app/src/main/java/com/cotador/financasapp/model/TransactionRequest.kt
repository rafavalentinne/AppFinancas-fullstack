package com.cotador.financasapp.model

data class TransactionRequest(
    val userId: String,
    val accountId: String,
    val categoryId: String,
    val type: String,
    val amount: Double,
    val description: String,
    val date: String
)