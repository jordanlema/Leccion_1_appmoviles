package com.example.myapplication23

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibroForm(
    onLibroGuardado: (Libro) -> Unit,
    onNavigateBack: () -> Unit,
    libros: List<Libro>
) {
    // Estado de los campos del formulario con rememberSaveable para sobrevivir a rotación
    val titulo = rememberSaveable { mutableStateOf("") }
    val autor = rememberSaveable { mutableStateOf("") }
    val anio = rememberSaveable { mutableStateOf("") }
    val sinopsis = rememberSaveable { mutableStateOf("") }
    val imagenUrl = rememberSaveable { mutableStateOf("https://covers.openlibrary.org/b/id/7725303-M.jpg") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agregar Nuevo Libro") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Campo Título
            TextField(
                value = titulo.value,
                onValueChange = { titulo.value = it },
                label = { Text("Título") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Campo Autor
            TextField(
                value = autor.value,
                onValueChange = { autor.value = it },
                label = { Text("Autor") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Campo Año
            TextField(
                value = anio.value,
                onValueChange = { anio.value = it },
                label = { Text("Año") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Campo Sinopsis
            TextField(
                value = sinopsis.value,
                onValueChange = { sinopsis.value = it },
                label = { Text("Sinopsis") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                maxLines = 4
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Campo URL de Imagen
            TextField(
                value = imagenUrl.value,
                onValueChange = { imagenUrl.value = it },
                label = { Text("URL de Imagen (opcional)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Botón Guardar
            Button(
                onClick = {
                    if (titulo.value.isNotEmpty() && autor.value.isNotEmpty() &&
                        anio.value.isNotEmpty() && sinopsis.value.isNotEmpty()) {
                        val nuevoLibro = Libro(
                            id = (libros.maxOfOrNull { it.id } ?: 0) + 1,
                            titulo = titulo.value,
                            autor = autor.value,
                            anio = anio.value.toIntOrNull() ?: 2024,
                            sinopsis = sinopsis.value,
                            imagenUrl = imagenUrl.value.ifEmpty { "https://covers.openlibrary.org/b/id/7725303-M.jpg" }
                        )
                        onLibroGuardado(nuevoLibro)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text("Guardar Libro")
            }
        }
    }
}

