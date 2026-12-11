# App Recetas

Aplicación Android nativa desarrollada en **Kotlin** para la gestión de recetas y exploración por categorías. Implementa autenticación de usuario, navegación mediante **Navigation Component** (`DrawerLayout` + `BottomNavigationView` + `Toolbar`) y operaciones **CRUD** completas sobre `RecyclerView`.

## Funcionalidades

- **Login y sesión:** Validación de campos obligatorios, verificación de doble contraseña y envío del usuario activo mediante `Intent` para mostrarlo en la cabecera del menú lateral.
- **Navegación integrada:** Sincronización de `NavController` con menú lateral desplegable (Drawer), barra de navegación inferior (`BottomNavigationView`), barra superior (`Toolbar`) y cierre de sesión.
- **Pantalla principal (Home):** Distribución proporcional `20% / 80%` con `ConstraintLayout`:
    - **Carrusel horizontal de categorías:** `RecyclerView` horizontal con imagen y título propios por categoría.
    - **Listado de recetas:** `RecyclerView` vertical con tarjetas personalizadas y botones para **añadir**, **editar** y **eliminar** recetas mediante diálogos.
- **Secciones adicionales:** Pantallas de **Perfil** y **Acerca de** accesibles desde los menús de navegación.

## Tecnologías

- **Lenguaje:** Kotlin
- **UI & Layouts:** XML, `ConstraintLayout`, Material Design 3 (`MaterialCardView`, `NavigationView`, `BottomNavigationView`)
- **Arquitectura y componentes:** ViewBinding, Jetpack Navigation Component, `RecyclerView` (Adapters y ViewHolders)

## Estructura del proyecto

    app/src/main/
    ├── java/com/example/recetas/
    │   ├── data/               # Fuente de datos de recetas
    │   ├── domain/             # Modelo de datos (Receta)
    │   └── ui/
    │       ├── categorias/     # CategoriasFragment y AdapterCategoria
    │       ├── home/           # HomeFragment (layout 20% / 80%)
    │       ├── info/           # InfoFragment
    │       ├── perfil/         # PerfilFragment
    │       ├── recetas/        # RecetasFragment, Adapter, ViewHolder y diálogos CRUD
    │       ├── LoginActivity.kt
    │       └── MainActivity.kt
    └── res/
        ├── drawable/           # Recursos gráficos e imágenes
        ├── layout/             # Vistas XML de Activities, Fragments, ítems y cabecera
        ├── menu/               # Menús de Drawer, BottomNavigation y Toolbar
        └── navigation/         # Grafo de navegación (nav_graph.xml)

## Ejecución

1. Clonar el repositorio y abrir el proyecto en **Android Studio**.
2. Sincronizar Gradle y ejecutar en un emulador o dispositivo Android (API 26 o superior).
3. Iniciar sesión con las credenciales de prueba:
    - **Usuario:** `admin`
    - **Contraseña:** `1234`

## Autoría

**Paula Ribot** — 2º DAM (Programación Multimedia y Dispositivos Móviles)