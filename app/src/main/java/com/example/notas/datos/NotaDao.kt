package com.example.notas.datos

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface NotaDao {
    @Query("SELECT * FROM notas ORDER BY fecha DESC")
    fun obtenerTodasLasNotas(): Flow<List<Nota>>

    @Query("SELECT * FROM notas WHERE id = :id")
    suspend fun obtenerNotaPorId(id: Int): Nota?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarNota(nota: Nota)

    @Delete
    suspend fun eliminarNota(nota: Nota)
}
