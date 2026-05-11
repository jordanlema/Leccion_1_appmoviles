# Documentación de la Aplicación de Gestión de Libros

## Estructura del Proyecto

La aplicación está compuesta por los siguientes archivos Kotlin:

### 1. **Libro.kt** - Modelo de Datos
- **Data Class**: `Libro` con atributos:
  - `id: Int` - Identificador único
  - `titulo: String` - Título del libro
  - `autor: String` - Nombre del autor
  - `anio: Int` - Año de publicación
  - `sinopsis: String` - Descripción del libro
  - `imagenRes: Int` - Recurso drawable

- **Lista de Libros Dummy**: `librosIniciales` con 3 libros de ejemplo:
  1. Cien años de soledad - Gabriel García Márquez (1967)
  2. Don Quijote - Miguel de Cervantes (1605)
  3. El Quijote del Siglo XXI - Autor Moderno (2024)

### 2. **LibroApp.kt** - Componente Principal (State Hoisting)
- Gestiona el estado global de la aplicación
- Utiliza `remember { mutableStateListOf<Libro>() }` para la lista de libros
- Maneja la navegación entre 3 pantallas
- Implementa la función `agregarLibro()` para agregar nuevos libros

### 3. **InicioScreen.kt** - Pantalla de Inicio
- Componente de bienvenida
- Botón "Ver Listado de Libros"
- Botón "Agregar Nuevo Libro"
- TopAppBar con título "Gestión de Libros"

### 4. **LibroForm.kt** - Formulario de Creación
- TextFields para:
  - Título
  - Autor
  - Año
  - Sinopsis
- Validación de campos no vacíos
- Botón "Guardar Libro"
- Navegación de retorno
- State Hoisting: todos los estados se manejan en el composable

### 5. **LibroListado.kt** - Pantalla de Listado
- LazyColumn con lista de libros
- Composable `LibroItem` que muestra:
  - Título (en negrita)
  - Autor
  - Año
  - Sinopsis (máx 2 líneas)
- FloatingActionButton con icono "+" para agregar libros
- Material Design 3 Card para cada elemento
- Previews de ejemplo

### 6. **MainActivity.kt** - Actividad Principal
- Inicializa la aplicación
- Llama a `LibroApp()` dentro del tema personalizado
- Habilita Edge-to-Edge

### 7. **LibroAppPreview.kt** - Previews
- Componentes de vista previa (Preview) para el desarrollo

## Características Implementadas

✅ **Modelo de Datos Completo**
- Data class `Libro` con 6 atributos
- Lista inicial de 3 libros dummy

✅ **Navegación**
- 3 pantallas principales: Inicio, Formulario, Listado
- Navegación fluida entre pantallas
- Botones de retorno

✅ **Estado Global (State Hoisting)**
- Gestión de estado en `LibroApp()` sin ViewModels
- `mutableStateListOf` para lista reactiva
- Actualización automática de UI

✅ **UI Material Design 3**
- Scaffold con TopAppBar
- TextField para entrada de datos
- Card para presentación de elementos
- FloatingActionButton
- IconButton para navegación

✅ **Validación**
- Verificación de campos no vacíos
- Asignación automática de ID
- Año por defecto si no se puede convertir

## Estructura de Archivos

```
com/example/myapplication23/
├── Libro.kt                 (Modelo de datos)
├── LibroApp.kt              (Componente principal)
├── InicioScreen.kt          (Pantalla de inicio)
├── LibroForm.kt             (Formulario)
├── LibroListado.kt          (Listado y Card)
├── LibroAppPreview.kt       (Previews)
└── MainActivity.kt          (Actividad principal)
```

## Cómo Usar

1. **Pantalla de Inicio**: 
   - Muestra opciones para ver el listado o agregar un nuevo libro

2. **Agregar Libro**:
   - Completar todos los campos
   - Presionar "Guardar Libro"
   - Se agrega automáticamente a la lista

3. **Ver Listado**:
   - Muestra todos los libros en Cards
   - Presionar FAB (+) para agregar un nuevo libro
   - Presionar atrás para volver a inicio

## Dependencias

La aplicación usa las dependencias estándar de Jetpack Compose:
- androidx.compose.ui
- androidx.compose.material3
- androidx.compose.foundation
- androidx.activity.compose

Todas ya están configuradas en `build.gradle.kts`

