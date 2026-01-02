package com.cotador.financas.config

import com.cotador.financas.model.*
import com.cotador.financas.repository.*
import org.springframework.boot.CommandLineRunner
import org.springframework.context.annotation.Configuration
import java.math.BigDecimal
import java.time.LocalDate

@Configuration
class DataSeeder(
    private val userRepository: UserRepository,
    private val accountRepository: AccountRepository,
    private val categoryRepository: CategoryRepository,
    private val transactionRepository: TransactionRepository
) : CommandLineRunner {

    // A CORREÇÃO FOI AQUI EMBAIXO: "String" sem a interrogação (?)
    override fun run(vararg args: String) {

        // Se já tiver usuários, não faz nada
        if (userRepository.count() > 0) {
            println("O banco já possui dados. Seeder ignorado.")
            return
        }

        println("Iniciando carga de dados de teste...")

        // 1. Criar Usuário
        val user = User(
            name = "Mestre do Kotlin",
            email = "admin@financas.com",
            passwordHash = "123456"
        )
        val savedUser = userRepository.save(user)

        // 2. Criar Conta (Nubank)
        val account = Account(
            user = savedUser,
            name = "Conta Nubank",
            type = AccountType.CHECKING,
            currency = "BRL"
        )
        val savedAccount = accountRepository.save(account)

        // 3. Criar Categoria (Alimentação)
        val category = Category(
            user = savedUser,
            name = "iFood / Restaurantes",
            type = CategoryType.EXPENSE
        )
        val savedCategory = categoryRepository.save(category)

        // 4. Criar Transação (Uma pizza de teste)
        val transaction = Transaction(
            user = savedUser,
            account = savedAccount,
            category = savedCategory,
            type = TransactionType.EXPENSE,
            amount = BigDecimal("89.90"),
            description = "Pizza de Comemoração",
            occurredAt = LocalDate.now()
        )
        transactionRepository.save(transaction)

        println("--------------------------------------------------")
        println("✅ SUCESSO! Dados de teste inseridos no banco.")
        println("   Usuário: ${savedUser.name}")
        println("   Conta: ${savedAccount.name}")
        println("   Transação: ${transaction.description} - R$ ${transaction.amount}")
        println("--------------------------------------------------")
    }
}