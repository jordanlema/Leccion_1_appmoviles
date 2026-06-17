package com.example.myapplication23

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.Composable
import com.example.myapplication23.ui.theme.MyApplication23Theme

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LibroAppPreview() {
    MyApplication23Theme {
        LibroListado(
            libros = librosIniciales,
            onNavigateToFormulario = {},
            onNavigateToInicio = {}
        )
    }
}

