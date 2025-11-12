package com.miempresa.examfin.repository

import com.miempresa.examfin.data.local.CursoDao
import com.miempresa.examfin.data.local.CursoEntity
import com.miempresa.examfin.data.remote.CursoApiService

class CursoRepository(
    private val dao: CursoDao,
    private val api: CursoApiService
) {
    suspend fun getCursosLocal() = dao.getAll()

    suspend fun sincronizar(): Result<List<CursoEntity>> {
        return try {
            dao.deleteAll()
            val cursos = api.getCursos().map {
                CursoEntity(it.id, it.nombre, it.docente, it.creditos, it.ciclo)
            }
            dao.insertAll(cursos)
            Result.success(cursos)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}