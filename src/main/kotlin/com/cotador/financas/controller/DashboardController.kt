package com.cotador.financas.controller

import com.cotador.financas.dto.DashboardResponse
import com.cotador.financas.service.DashboardService
import org.springframework.web.bind.annotation.*
import java.util.UUID

@RestController
@RequestMapping("/dashboard")
class DashboardController(private val service: DashboardService) {

    @GetMapping("/{userId}")
    fun getSummary(@PathVariable userId: UUID): DashboardResponse {
        return service.getSummary(userId)
    }
}