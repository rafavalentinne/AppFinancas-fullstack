package com.cotador.financas.service

import com.cotador.financas.dto.CategoryResponse
import com.cotador.financas.repository.CategoryRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CategoryService(private val repository: CategoryRepository) {

    @Transactional(readOnly = true)
    fun listAll(): List<CategoryResponse> {
        return repository.findAll()
            .map { CategoryResponse(it) }
    }
}