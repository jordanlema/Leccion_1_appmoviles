package com.example.myapplication23

data class Libro(
    val id: Int,
    val titulo: String,
    val autor: String,
    val anio: Int,
    val sinopsis: String,
    val imagenUrl: String  // URL o ruta de la imagen
)

// Datos dummy iniciales con URLs de imágenes
val librosIniciales = listOf(
    Libro(
        id = 1,
        titulo = "Cien años de soledad",
        autor = "Gabriel García Márquez",
        anio = 1967,
        sinopsis = "Una saga familiar en el pueblo ficticio de Macondo, donde se entrelazan la magia y la realidad.",
        imagenUrl = "https://covers.openlibrary.org/b/id/7725303-M.jpg"
    ),
    Libro(
        id = 2,
        titulo = "Don Quijote",
        autor = "Miguel de Cervantes",
        anio = 1605,
        sinopsis = "Las aventuras de un hidalgo que pierde la razón y se cree un caballero andante.",
        imagenUrl = "https://covers.openlibrary.org/b/id/7725345-M.jpg"
    ),
    Libro(
        id = 3,
        titulo = "1984",
        autor = "George Orwell",
        anio = 1949,
        sinopsis = "Una novela distópica sobre un régimen totalitario de control total.",
        imagenUrl = "https://covers.openlibrary.org/b/id/7725379-M.jpg"
    )
)

