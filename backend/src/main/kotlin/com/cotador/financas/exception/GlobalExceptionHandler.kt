package com.cotador.financas.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice // Isso diz: "Eu escuto todos os Controllers do projeto"
class GlobalExceptionHandler {

    // Captura erros de validação (ex: ID não encontrado)
    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegalArgument(ex: IllegalArgumentException): ResponseEntity<ErrorResponse> {
        val erro = ErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(), // 400
            message = ex.message ?: "Erro de validação"
        )
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro)
    }

    // Captura qualquer outro erro genérico (Safety Net)
    @ExceptionHandler(Exception::class)
    fun handleGeneric(ex: Exception): ResponseEntity<ErrorResponse> {
        val erro = ErrorResponse(
            status = HttpStatus.INTERNAL_SERVER_ERROR.value(), // 500
            message = "Ocorreu um erro inesperado. Contate o suporte."
        )
        // Em produção, aqui logaríamos o erro real (ex.printStackTrace)
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro)
    }
}