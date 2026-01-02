package com.cotador.financas.service

import com.cotador.financas.dto.DashboardResponse
import com.cotador.financas.model.TransactionType
import com.cotador.financas.repository.TransactionRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.util.UUID

@Service
class DashboardService(private val transactionRepository: TransactionRepository) {

    @Transactional(readOnly = true)
    fun getSummary(userId: UUID): DashboardResponse {
        // 1. Soma todas as RECEITAS (se for null, vira 0.00)
        val incomes = transactionRepository.sumAmountByType(userId, TransactionType.INCOME)
            ?: BigDecimal.ZERO

        // 2. Soma todas as DESPESAS (se for null, vira 0.00)
        val expenses = transactionRepository.sumAmountByType(userId, TransactionType.EXPENSE)
            ?: BigDecimal.ZERO

        // 3. Calcula o saldo (Receitas - Despesas)
        val balance = incomes.subtract(expenses)

        return DashboardResponse(
            totalIncomes = incomes,
            totalExpenses = expenses,
            balance = balance
        )
    }
}