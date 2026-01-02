package com.cotador.financas.controller

import com.cotador.financas.dto.CategoryResponse
import com.cotador.financas.service.CategoryService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/categories")
class CategoryController(private val service: CategoryService) {

    @GetMapping
    fun listar(): List<CategoryResponse> {
        return service.listAll()
    }
}