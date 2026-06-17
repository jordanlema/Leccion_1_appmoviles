package com.example.myapplication23

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LibroApp(libroViewModel: LibroViewModel = viewModel()) {
    // Colectamos el estado del ViewModel
    val uiState by libroViewModel.uiState.collectAsStateWithLifecycle()

    // El estado de navegación se mantiene local como se solicitó
    val pantallaActual = rememberSaveable { mutableStateOf("Inicio") }

    // Función para agregar un libro y navegar
    val agregarLibro: (Libro) -> Unit = { nuevoLibro ->
        libroViewModel.agregarLibro(nuevoLibro)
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
            libros = uiState.listaLibros
        )
        "Listado" -> LibroListado(
            libros = uiState.listaLibros,
            onNavigateToFormulario = { pantallaActual.value = "Formulario" },
            onNavigateToInicio = { pantallaActual.value = "Inicio" }
        )
    }
}
