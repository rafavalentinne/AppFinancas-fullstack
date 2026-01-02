package com.cotador.financas.model

// Tipos de Conta (Checking = Corrente, Investment = Investimento, etc)
enum class AccountType {
    CHECKING,
    SAVINGS,
    INVESTMENT,
    CASH,
    CREDIT_CARD
}

// Tipos de Categoria (Income = Receita, Expense = Despesa)
enum class CategoryType {
    INCOME,
    EXPENSE
}

// Tipos de Transação (Income = Entrada, Expense = Saída, Transfer = Transferência)
enum class TransactionType {
    INCOME,
    EXPENSE,
    TRANSFER
}