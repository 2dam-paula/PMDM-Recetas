# App Recetas

Aplicación Android nativa desarrollada en **Kotlin** para la gestión de recetas y exploración por categorías. Implementa autenticación de usuario, navegación mediante **Navigation Component** (`DrawerLayout` + `BottomNavigationView` + `Toolbar`) y operaciones **CRUD** completas sobre `RecyclerView`.

## Historial de cambios y evolución

- **v1.1 — Estructura base del proyecto:**
    - Configuración inicial de la aplicación, modelo de datos (`Receta`), repositorio (`Repository`) y listado base en `RecyclerView`.
- **v1.2 — CRUD completo y doble listado:**
    - Implementación de operaciones `get`, `add`, `update` y `delete` en `DaoRecetas` mediante `DialogFragments` personalizados.
    - Incorporación de doble listado (carrusel horizontal de categorías y listado vertical de recetas).
- **Actualización final — Navegación multi-componente, login y rediseño visual:**
    - Creación de `LoginActivity` con validación de campos, doble contraseña y envío del usuario activo mediante `Intent` a `MainActivity`.
    - Integración de `Navigation Component` (`nav_graph.xml`) sincronizando `NavController` con `DrawerLayout` (cabecera dinámica y cierre de sesión), `BottomNavigationView` y `Toolbar`, añadiendo los fragmentos de `Perfil` y `Acerca de`.
    - Ajuste proporcional `20% / 80%` en `HomeFragment`, carga de imágenes propias por categoría (`Pair<String, Int>`) y rediseño moderno de las tarjetas (`item_receta.xml`).

## Funcionalidades principales

- **Login y sesión:** Validación de credenciales (`admin` / `1234`), actualización dinámica de `nav_header.xml` con el usuario conectado y cierre de sesión funcional.
- **Navegación integrada:** Acceso fluido entre **Inicio**, **Perfil** y **Acerca de** desde el menú lateral desplegable, la barra inferior y la barra superior.
- **Exploración y CRUD de recetas:** Carrusel horizontal de categorías en la parte superior y listado vertical con creación, edición y eliminación de recetas mediante diálogos.

## Tecnologías

- **Lenguaje:** Kotlin
- **UI & Layouts:** XML, `ConstraintLayout`, Material Design 3 (`MaterialCardView`, `NavigationView`, `BottomNavigationView`)
- **Arquitectura y componentes:** ViewBinding, Jetpack Navigation Component, `RecyclerView` (Adapters y ViewHolders)

## Estructura del proyecto

    app/src/main/
    ├── java/com/example/recetas/
    │   ├── data/               # DaoRecetas, InterfaceDao y Repository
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