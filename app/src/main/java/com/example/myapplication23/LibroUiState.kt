package com.example.myapplication23

data class LibroUiState(
    val listaLibros: List<Libro> = librosIniciales,
    val tituloInput: String = "",
    val autorInput: String = "",
    val anioInput: String = "",
    val sinopsisInput: String = "",
    val imagenUrlInput: String = "https://covers.openlibrary.org/b/id/7725303-M.jpg"
)
