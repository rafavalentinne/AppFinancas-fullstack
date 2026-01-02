# 💰 App Finanças Fullstack

Um sistema completo de controle financeiro pessoal, desenvolvido de ponta a ponta (Fullstack). O projeto consiste em um aplicativo Android nativo moderno e uma API robusta no backend.

## 📱 Visão Geral do Projeto

O objetivo do App Finanças é permitir o gerenciamento simples e rápido de despesas e receitas. O usuário pode visualizar seu saldo atualizado em tempo real e registrar novas transações que são persistidas em um banco de dados relacional.

### ✨ Funcionalidades Principais
- **Dashboard Interativo:** Visualização de Saldo Total, Receitas e Despesas.
- **Cadastro de Transações:** Adição de gastos via modal flutuante.
- **Atualização em Tempo Real:** O app reflete instantaneamente as mudanças no banco de dados.
- **Integração Fullstack:** Comunicação via API REST entre o dispositivo móvel e o servidor.

---

## 🛠️ Tecnologias Utilizadas

O projeto foi dividido em dois módulos principais dentro deste repositório:

### 📱 Mobile (Android)
Localizado na pasta `/frontend`.
- **Linguagem:** Kotlin
- **Interface (UI):** Jetpack Compose (UI Declarativa Moderna)
- **Networking:** Retrofit & OkHttp
- **Arquitetura:** MVVM (Model-View-ViewModel) / Clean Architecture basics
- **Design:** Material Design 3

### 🧠 Backend (API)
Localizado na pasta `/backend`.
- **Framework:** Spring Boot
- **Banco de Dados:** PostgreSQL
- **Containerização:** Docker & Docker Compose
- **Documentação:** Swagger / OpenAPI
- **Linguagem:** Java/Kotlin

---

## 📂 Estrutura do Repositório

```text
/
├── backend/    # Código fonte da API (Spring Boot)
└── frontend/     # Código fonte do App Android (Gradle)