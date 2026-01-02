package com.cotador.financas.dto

import com.cotador.financas.model.Category
import java.util.UUID

data class CategoryResponse(
    val id: UUID,
    val name: String
) {
    constructor(category: Category) : this(
        id = category.id!!,
        name = category.name
    )
}