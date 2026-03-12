# ProyectosApp - Gestión de Proyectos y Tareas

Esta aplicación Android permite gestionar proyectos y sus tareas asociadas, desarrollada con **Jetpack Compose** y **Room**. El proyecto implementa una relación de uno a muchos (1:N) y sigue la arquitectura **MVVM**.

##  Estructura del Proyecto

Basado en la ruta de archivos configurada (`com.example.myapplication`), la estructura es la siguiente:

- **MainActivity.kt**: Punto de entrada y navegación.
- **data/**:
    - **dao/**: `ProjectDao.kt` (CRUD Proyectos) y `TaskDao.kt` (CRUD Tareas).
    - **database/**: `AppDatabase.kt` (Configuración de Room).
    - **model/**: `Project.kt` (Entidad Padre) y `Task.kt` (Entidad Hijo).
- **ui/**:
    - **navigation/**: Configuración de rutas.
    - **screens/**: Interfaces (Listas y Formularios).
    - **theme/**: Estilo visual (Colores).
    - **viewmodel/**: Lógica de negocio (ViewModels).

##  Conceptos Clave Implementados

* **Arquitectura MVVM**: Separación clara entre la interfaz (UI), el ViewModel y la base de datos (Room).
* **Relación 1:N**: Cada tarea está vinculada a un proyecto mediante una **ForeignKey** con eliminación en cascada (`CASCADE`).
* **Jetpack Compose**: UI moderna y reactiva que se actualiza automáticamente.
* **CRUD Completo**: Implementación de funciones para Crear, Leer, Actualizar y Eliminar en ambas entidades.

##  Solución de Errores Comunes (Debugging)

Durante el desarrollo se corrigieron los siguientes puntos técnicos vistos en consola:
1.  **Importación de iconos**: Se agregó `androidx.compose.material.icons.filled.Edit` para habilitar el botón de edición.
2.  **Sincronización de Temas**: Se ajustaron las referencias en `Theme.kt` para que coincidan con la paleta de colores en `Color.kt` (`Purple40`, `PurpleGrey40`, `Pink40`).

##  Ubicación de la Base de Datos

La base de datos SQLite se genera en la siguiente ruta del dispositivo:
`/data/data/com.example.myapplication/databases/AppDatabase`