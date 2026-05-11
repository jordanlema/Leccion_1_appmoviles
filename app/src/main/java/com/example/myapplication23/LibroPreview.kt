package com.example.myapplication23

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import androidx.compose.material3.ExperimentalMaterial3Api
import com.example.myapplication23.ui.theme.MyApplication23Theme

// Preview de la pantalla de inicio
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun InicioScreenPreview() {
    MyApplication23Theme {
        InicioScreen(
            onNavigateToFormulario = {},
            onNavigateToListado = {}
        )
    }
}

// Preview del formulario
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun LibroFormPreview() {
    MyApplication23Theme {
        LibroForm(
            onLibroGuardado = {},
            onNavigateBack = {},
            libros = librosIniciales
        )
    }
}

// Preview del listado
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun LibroListadoPreview() {
    MyApplication23Theme {
        LibroListado(
            libros = librosIniciales,
            onNavigateToFormulario = {},
            onNavigateToInicio = {}
        )
    }
}

// Preview de un item individual
@Preview(showBackground = true)
@Composable
fun LibroItemPreview() {
    MyApplication23Theme {
        LibroItem(
            libro = librosIniciales[0]
        )
    }
}

