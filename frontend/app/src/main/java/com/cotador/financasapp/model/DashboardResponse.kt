package com.cotador.financasapp.model

data class DashboardResponse(
    val totalIncomes: Double,
    val totalExpenses: Double,
    val balance: Double
)