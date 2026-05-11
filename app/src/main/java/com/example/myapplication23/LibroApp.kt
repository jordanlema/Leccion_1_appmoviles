package com.example.myapplication23

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf

@Composable
fun LibroApp() {
    // Estado global de la lista de libros
    val libros = remember { mutableStateListOf<Libro>(*librosIniciales.toTypedArray()) }

    // Estado para manejar la navegación
    val pantallaActual = remember { mutableStateOf("Inicio") }

    // Función para agregar un nuevo libro
    val agregarLibro: (Libro) -> Unit = { nuevoLibro ->
        libros.add(nuevoLibro)
        pantallaActual.value = "Listado"
    }

    // Mostrar la pantalla correspondiente basada en el estado de navegación
    when (pantallaActual.value) {
        "Inicio" -> InicioScreen(
            onNavigateToFormulario = { pantallaActual.value = "Formulario" },
            onNavigateToListado = { pantallaActual.value = "Listado" }
        )
        "Formulario" -> LibroForm(
            onLibroGuardado = agregarLibro,
            onNavigateBack = { pantallaActual.value = "Listado" },
            libros = libros
        )
        "Listado" -> LibroListado(
            libros = libros,
            onNavigateToFormulario = { pantallaActual.value = "Formulario" },
            onNavigateToInicio = { pantallaActual.value = "Inicio" }
        )
    }
}

