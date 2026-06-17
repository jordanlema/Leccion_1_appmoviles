package com.example.myapplication23

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun LibroApp(libroViewModel: LibroViewModel = viewModel()) {
    // Colectamos el estado del ViewModel
    val uiState by libroViewModel.uiState.collectAsStateWithLifecycle()

    // El estado de navegación se mantiene local como se solicitó
    val pantallaActual = rememberSaveable { mutableStateOf("Inicio") }

    // Mostrar la pantalla correspondiente basada en el estado de navegación
    when (pantallaActual.value) {
        "Inicio" -> InicioScreen(
            onNavigateToFormulario = { pantallaActual.value = "Formulario" },
            onNavigateToListado = { pantallaActual.value = "Listado" }
        )
        "Formulario" -> LibroForm(
            titulo = uiState.tituloInput,
            autor = uiState.autorInput,
            anio = uiState.anioInput,
            sinopsis = uiState.sinopsisInput,
            imagenUrl = uiState.imagenUrlInput,
            onTituloChange = { libroViewModel.onTituloChange(it) },
            onAutorChange = { libroViewModel.onAutorChange(it) },
            onAnioChange = { libroViewModel.onAnioChange(it) },
            onSinopsisChange = { libroViewModel.onSinopsisChange(it) },
            onImagenUrlChange = { libroViewModel.onImagenUrlChange(it) },
            onLibroGuardado = {
                libroViewModel.agregarLibro()
                pantallaActual.value = "Listado"
            },
            onNavigateBack = {
                libroViewModel.limpiarFormulario()
                pantallaActual.value = "Listado"
            }
        )
        "Listado" -> LibroListado(
            libros = uiState.listaLibros,
            onNavigateToFormulario = { pantallaActual.value = "Formulario" },
            onNavigateToInicio = { pantallaActual.value = "Inicio" }
        )
    }
}
