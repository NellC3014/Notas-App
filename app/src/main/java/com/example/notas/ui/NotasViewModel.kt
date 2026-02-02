package com.example.notas.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.notas.datos.Nota
import com.example.notas.datos.RepositorioNotas
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NotasViewModel(private val repositorio: RepositorioNotas) : ViewModel() {

    val todasLasNotas = repositorio.todasLasNotas

    private val _notaActual = MutableStateFlow<Nota?>(null)
    val notaActual: StateFlow<Nota?> = _notaActual.asStateFlow()

    fun seleccionarNota(id: Int?) {
        if (id == null) {
            _notaActual.value = Nota(titulo = "", contenido = "")
        } else {
            viewModelScope.launch {
                _notaActual.value = repositorio.obtenerNota(id)
            }
        }
    }

    fun actualizarTitulo(nuevoTitulo: String) {
        _notaActual.value = _notaActual.value?.copy(titulo = nuevoTitulo)
    }

    fun actualizarContenido(nuevoContenido: String) {
        _notaActual.value = _notaActual.value?.copy(contenido = nuevoContenido)
    }

    fun guardarNota() {
        _notaActual.value?.let { nota ->
            if (nota.titulo.isNotBlank() || nota.contenido.isNotBlank()) {
                viewModelScope.launch {
                    repositorio.insertar(nota.copy(fecha = System.currentTimeMillis()))
                }
            }
        }
    }

    fun eliminarNota(nota: Nota) {
        viewModelScope.launch {
            repositorio.eliminar(nota)
        }
    }
}

class NotasViewModelFactory(private val repositorio: RepositorioNotas) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NotasViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return NotasViewModel(repositorio) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
