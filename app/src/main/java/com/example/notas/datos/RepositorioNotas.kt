package com.example.notas.datos

import kotlinx.coroutines.flow.Flow

class RepositorioNotas(private val notaDao: NotaDao) {
    val todasLasNotas: Flow<List<Nota>> = notaDao.obtenerTodasLasNotas()

    suspend fun obtenerNota(id: Int): Nota? = notaDao.obtenerNotaPorId(id)

    suspend fun insertar(nota: Nota) = notaDao.insertarNota(nota)

    suspend fun eliminar(nota: Nota) = notaDao.eliminarNota(nota)
}
