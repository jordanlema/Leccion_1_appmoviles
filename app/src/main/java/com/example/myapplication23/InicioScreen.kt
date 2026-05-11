package com.example.myapplication23

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InicioScreen(
    onNavigateToFormulario: () -> Unit,
    onNavigateToListado: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gestión de Libros") }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Bienvenido a la App de Libros",
                style = TextStyle(fontSize = 24.sp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Gestiona tu colección de libros favoritos",
                style = TextStyle(fontSize = 16.sp)
            )

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = onNavigateToListado,
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Ver Listado de Libros")
            }

            Button(
                onClick = onNavigateToFormulario,
                modifier = Modifier.padding(8.dp)
            ) {
                Text("Agregar Nuevo Libro")
            }
        }
    }
}

