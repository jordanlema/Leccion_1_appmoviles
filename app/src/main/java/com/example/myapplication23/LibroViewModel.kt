package com.example.myapplication23

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LibroViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LibroUiState())
    val uiState: StateFlow<LibroUiState> = _uiState.asStateFlow()

    fun onTituloChange(valor: String) {
        _uiState.update { it.copy(tituloInput = valor) }
    }

    fun onAutorChange(valor: String) {
        _uiState.update { it.copy(autorInput = valor) }
    }

    fun onAnioChange(valor: String) {
        _uiState.update { it.copy(anioInput = valor) }
    }

    fun onSinopsisChange(valor: String) {
        _uiState.update { it.copy(sinopsisInput = valor) }
    }

    fun onImagenUrlChange(valor: String) {
        _uiState.update { it.copy(imagenUrlInput = valor) }
    }

    fun limpiarFormulario() {
        _uiState.update {
            it.copy(
                tituloInput = "",
                autorInput = "",
                anioInput = "",
                sinopsisInput = "",
                imagenUrlInput = "https://covers.openlibrary.org/b/id/7725303-M.jpg"
            )
        }
    }

    fun agregarLibro() {
        val currentState = _uiState.value
        if (currentState.tituloInput.isNotEmpty() && currentState.autorInput.isNotEmpty() &&
            currentState.anioInput.isNotEmpty() && currentState.sinopsisInput.isNotEmpty()
        ) {
            val nuevoLibro = Libro(
                id = (currentState.listaLibros.maxOfOrNull { it.id } ?: 0) + 1,
                titulo = currentState.tituloInput,
                autor = currentState.autorInput,
                anio = currentState.anioInput.toIntOrNull() ?: 2024,
                sinopsis = currentState.sinopsisInput,
                imagenUrl = currentState.imagenUrlInput.ifEmpty { "https://covers.openlibrary.org/b/id/7725303-M.jpg" }
            )
            _uiState.update { it.copy(listaLibros = it.listaLibros + nuevoLibro) }
            limpiarFormulario()
        }
    }
}
