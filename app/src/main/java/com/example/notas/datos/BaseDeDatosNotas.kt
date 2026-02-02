package com.example.notas.datos

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Nota::class], version = 1, exportSchema = false)
abstract class BaseDeDatosNotas : RoomDatabase() {
    abstract fun notaDao(): NotaDao

    companion object {
        @Volatile
        private var INSTANCIA: BaseDeDatosNotas? = null

        fun obtenerBaseDeDatos(contexto: Context): BaseDeDatosNotas {
            return INSTANCIA ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    contexto.applicationContext,
                    BaseDeDatosNotas::class.java,
                    "notas_database"
                ).build()
                INSTANCIA = instancia
                instancia
            }
        }
    }
}
