package com.cotador.financas.repository

import com.cotador.financas.model.Transaction
import com.cotador.financas.model.TransactionType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository
import java.math.BigDecimal
import java.time.LocalDate
import java.util.UUID

@Repository
interface TransactionRepository : JpaRepository<Transaction, UUID> {

    // Método básico (legado, mantido por compatibilidade)
    fun findByUserId(userId: UUID): List<Transaction>

    // --- NOVO: O Poderoso Filtro por Datas ---
    // O Spring traduz isso para:
    // SELECT * FROM transactions WHERE user_id = ? AND occurred_at BETWEEN ? AND ?
    fun findByUserIdAndOccurredAtBetween(
        userId: UUID,
        start: LocalDate,
        end: LocalDate
    ): List<Transaction>

    // --- Dashboard: Soma valores por tipo (Receita/Despesa) ---
    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.user.id = :userId AND t.type = :type")
    fun sumAmountByType(userId: UUID, type: TransactionType): BigDecimal?
}