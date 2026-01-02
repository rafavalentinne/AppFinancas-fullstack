package com.cotador.financas.service

import com.cotador.financas.dto.TransactionRequest
import com.cotador.financas.dto.TransactionResponse
import com.cotador.financas.model.Transaction
import com.cotador.financas.repository.AccountRepository
import com.cotador.financas.repository.CategoryRepository
import com.cotador.financas.repository.TransactionRepository
import com.cotador.financas.repository.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.LocalDate
import java.util.UUID

@Service
class TransactionService(
    private val transactionRepository: TransactionRepository,
    private val accountRepository: AccountRepository,
    private val categoryRepository: CategoryRepository,
    private val userRepository: UserRepository
) {

    @Transactional
    fun create(request: TransactionRequest): TransactionResponse {
        val account = accountRepository.findById(request.accountId)
            .orElseThrow { IllegalArgumentException("Conta não encontrada") }

        val category = categoryRepository.findById(request.categoryId)
            .orElseThrow { IllegalArgumentException("Categoria não encontrada") }

        val user = userRepository.findById(request.userId)
            .orElseThrow { IllegalArgumentException("Usuário não encontrado") }

        val transaction = Transaction(
            user = user,
            account = account,
            category = category,
            type = request.type,
            amount = request.amount,
            description = request.description,
            occurredAt = request.date
        )

        val saved = transactionRepository.save(transaction)
        return TransactionResponse(saved)
    }

    // --- ATUALIZADO COM FILTRO DE DATAS ---
    @Transactional(readOnly = true)
    fun listAll(userId: UUID, start: LocalDate?, end: LocalDate?): List<TransactionResponse> {

        // Regra de Negócio: Se não passar data, pega o mês atual inteiro
        val startDate = start ?: LocalDate.now().withDayOfMonth(1)
        val endDate = end ?: LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth())

        return transactionRepository.findByUserIdAndOccurredAtBetween(userId, startDate, endDate)
            .map { TransactionResponse(it) }
    }
}