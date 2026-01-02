package com.cotador.financasapp.data

import com.cotador.financasapp.model.DashboardResponse
import com.cotador.financasapp.model.TransactionRequest // <--- IMPORTANTE
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @GET("dashboard/{userId}")
    suspend fun getDashboard(@Path("userId") userId: String): DashboardResponse

    // --- NOVO: ENVIAR TRANSAÇÃO ---
    @POST("transactions")
    suspend fun createTransaction(@Body request: TransactionRequest): DashboardResponse // O backend retorna algo, mas podemos ignorar ou reusar
}

object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2:8080/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}