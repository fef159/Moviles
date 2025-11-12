package com.miempresa.examfin.data.remote

import retrofit2.http.GET

data class Curso(
    val id: Int,
    val nombre: String,
    val docente: String,
    val creditos: Int,
    val ciclo: String
)

interface CursoApiService {
    @GET("cursos")
    suspend fun getCursos(): List<Curso>
}