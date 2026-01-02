package com.cotador.financas.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.UrlBasedCorsConfigurationSource
import org.springframework.web.filter.CorsFilter
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableWebSecurity
class SecurityConfig {

    @Bean
    fun filterChain(http: HttpSecurity): SecurityFilterChain {
        http
            // 1. Habilita o CORS com a nossa configuração
            .cors { it.configurationSource(corsConfigurationSource()) }

            // 2. Desabilita CSRF (necessário para POSTs funcionarem em APIs REST sem login de sessão)
            .csrf { it.disable() }

            // 3. Libera geral (por enquanto, para desenvolvimento)
            .authorizeHttpRequests {
                it.anyRequest().permitAll()
            }

        return http.build()
    }

    @Bean
    fun corsConfigurationSource(): UrlBasedCorsConfigurationSource {
        val configuration = CorsConfiguration()

        // AQUI É O PULO DO GATO 🐱
        // "*" significa: Aceito conexões de QUALQUER lugar (React, Angular, Mobile, Postman)
        configuration.allowedOrigins = listOf("*")

        // Quais métodos HTTP eu deixo passar?
        configuration.allowedMethods = listOf("GET", "POST", "PUT", "DELETE", "OPTIONS")

        // Quais cabeçalhos eu deixo passar? (Authorization, Content-Type, etc)
        configuration.allowedHeaders = listOf("*")

        val source = UrlBasedCorsConfigurationSource()
        source.registerCorsConfiguration("/**", configuration)
        return source
    }
}