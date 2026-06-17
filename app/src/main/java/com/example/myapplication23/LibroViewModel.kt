package com.example.myapplication23

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LibroViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LibroUiState())
    val uiState: StateFlow<LibroUiState> = _uiState.asStateFlow()

    fun agregarLibro(nuevoLibro: Libro) {
        _uiState.update { currentState ->
            currentState.copy(
                listaLibros = currentState.listaLibros + nuevoLibro
            )
        }
    }
}
