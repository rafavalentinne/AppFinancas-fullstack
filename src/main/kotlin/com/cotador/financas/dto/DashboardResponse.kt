package com.cotador.financas.dto

import java.math.BigDecimal

data class DashboardResponse(
    val totalIncomes: BigDecimal,
    val totalExpenses: BigDecimal,
    val balance: BigDecimal
)