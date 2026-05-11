# 📚 Aplicación de Gestión de Libros - Jetpack Compose

Una aplicación Android moderna construida con **Jetpack Compose** sin usar ViewModels. Implementa gestión de estado completa con **State Hoisting**.

## 📋 Características

- ✅ **Modelo de Datos Completo**: Data class `Libro` con 6 propiedades
- ✅ **3 Pantallas Funcionales**: Inicio, Formulario, Listado
- ✅ **Gestión de Estado**: Sin ViewModels, usando `remember` y `mutableStateListOf`
- ✅ **Material Design 3**: Componentes modernos y actualizados
- ✅ **State Hoisting**: Patrón correcto de manejo de estado
- ✅ **Validación**: Campos validados antes de guardar
- ✅ **Datos de Ejemplo**: 3 libros precargados

## 🏗️ Estructura del Proyecto

```
src/main/java/com/example/myapplication23/
├── Libro.kt                 # Data class y datos dummy
├── LibroApp.kt              # Componente principal con navegación
├── InicioScreen.kt          # Pantalla de inicio
├── LibroForm.kt             # Formulario para agregar libros
├── LibroListado.kt          # Listado con Cards
├── MainActivity.kt          # Actividad principal
├── LibroAppPreview.kt       # Preview completo
└── ScreenPreviews.kt        # Previews adicionales
```

## 🚀 Comenzar

### Requisitos
- Android Studio 4.2 o superior
- Android SDK 24 o superior
- Kotlin 1.8 o superior

### Instrucciones de Compilación

1. **Clonar o descargar el proyecto**
   ```bash
   cd MyApplication23
   ```

2. **Compilar desde Android Studio**
   - File → Sync Now
   - Build → Make Project

3. **Ejecutar en emulador o dispositivo**
   - Run → Run 'app'

### Características de Compilación
- **Build Tool**: Gradle 8.x
- **Compose Runtime**: Latest stable
- **Material Design**: Material 3

## 📱 Guía de Uso

### Pantalla 1: Inicio
- Muestra opciones principales
- **"Ver Listado"**: Navega a la lista de libros
- **"Agregar"**: Abre el formulario

### Pantalla 2: Formulario (LibroForm)
- **Campos**:
  - Título (obligatorio)
  - Autor (obligatorio)
  - Año (obligatorio)
  - Sinopsis (obligatorio)
- **Validación**: Todos los campos son requeridos
- **Guardar**: Se agrega a la lista y vuelve al listado

### Pantalla 3: Listado (LibroListado)
- Muestra todos los libros en **Cards** (Material Design 3)
- Cada card contiene:
  - Título (negrita)
  - Autor
  - Año
  - Sinopsis (máx 2 líneas)
- **FAB (+)**: Botón flotante para agregar nuevo libro

## 📊 Datos de Ejemplo

La aplicación incluye 3 libros predefinidos:

| Título | Autor | Año |
|--------|-------|-----|
| Cien años de soledad | Gabriel García Márquez | 1967 |
| Don Quijote | Miguel de Cervantes | 1605 |
| El Quijote del Siglo XXI | Autor Moderno | 2024 |

## 🎨 Diseño

- **Material Design 3**: Componentes modernos
- **Colores personalizados**: Tema en `ui/theme/`
- **Layout responsivo**: Se adapta a diferentes tamaños
- **Cards con elevation**: Efecto de profundidad

## 🔧 State Hoisting Implementado

El estado se maneja en el nivel más alto (`LibroApp`):

```kotlin
@Composable
fun LibroApp() {
    // Estado global
    val libros = remember { mutableStateListOf<Libro>(...) }
    val pantallaActual = remember { mutableStateOf("Inicio") }
    
    // Función para agregar libros
    val agregarLibro: (Libro) -> Unit = { nuevoLibro ->
        libros.add(nuevoLibro)
        pantallaActual.value = "Listado"
    }
    
    // Las pantallas reciben estado como parámetros
    when (pantallaActual.value) {
        "Inicio" -> InicioScreen(...)
        "Formulario" -> LibroForm(...)
        "Listado" -> LibroListado(...)
    }
}
```

## 📝 API del Modelo

```kotlin
data class Libro(
    val id: Int,              // ID único
    val titulo: String,       // Título del libro
    val autor: String,        // Nombre del autor
    val anio: Int,            // Año de publicación
    val sinopsis: String,     // Descripción
    val imagenRes: Int        // Recurso drawable
)
```

## 🎯 Validaciones

- ✅ Título no puede estar vacío
- ✅ Autor no puede estar vacío
- ✅ Año no puede estar vacío
- ✅ Sinopsis no puede estar vacía
- ✅ Año se convierte a Int, default 2024 si falla

## 🌐 Dependencias Principales

- `androidx.compose.ui`
- `androidx.compose.material3`
- `androidx.activity.compose`
- `androidx.compose.foundation`

Todas las dependencias ya están configuradas en `build.gradle.kts`

## 📖 Previews Disponibles

La aplicación incluye varios `@Preview`:

- `LibroAppPreview()` - Aplicación completa
- `LibroListadoPreview()` - Pantalla de listado
- `LibroItemPreview()` - Card individual
- `LibroFormPreview()` - Formulario
- `InicioScreenPreview()` - Pantalla de inicio

Úsalos en el editor de Android Studio para desarrollo rápido.

## 🐛 Troubleshooting

### "Function 'LibroApp' cannot be resolved"
- Asegúrate de estar importando correctamente
- Verifica que LibroApp.kt esté en el mismo paquete

### "Preview no funciona"
- Haz clic en "Refresh" en el panel de Preview
- Recompila el proyecto

### "Campos vacíos al guardar"
- Verifica la validación en LibroForm.kt
- Todos los campos deben tener texto

## 📄 Archivos de Documentación

- `DOCUMENTACION.md` - Documentación técnica detallada
- `RESUMEN_IMPLEMENTACION.md` - Checklist y resumen de requisitos
- `README.md` - Este archivo

## 🔐 Notas de Implementación

1. **Sin ViewModels**: Se usa `remember` para estado local
2. **State Hoisting**: Todos los estados se pasan como parámetros
3. **Material Design 3**: Componentes modernos de Material
4. **Lazy Loading**: Se usa LazyColumn para listas eficientes
5. **Composables Funcionales**: Arquitectura moderna de Compose

## 📞 Soporte

Para problemas o preguntas:
- Verifica la sintaxis de Kotlin
- Revisa la documentación de Jetpack Compose
- Consulta la guía Material Design 3

---

**Última actualización**: Mayo 2026  
**Versión**: 1.0  
**Estado**: ✅ COMPLETADO Y LISTO PARA EVALUACIÓN

