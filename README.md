# API de Gestión de Ejercicios (Exercise Controller)

Esta sección del proyecto se encarga de gestionar el catálogo de ejercicios físicos, permitiendo realizar operaciones CRUD y búsquedas filtradas por grupos musculares o nombres.

## 🚀 Endpoints

La ruta base para todos los endpoints es: `/exercises`

### 1. Guardar Ejercicio
*   **URL:** `/save`
*   **Método:** `POST`
*   **Cuerpo (JSON):** Objeto `ExerciseDto`
*   **Respuesta Exitosa:** `201 Created` con el objeto creado.

### 2. Actualizar Ejercicio
*   **URL:** `/update/{id}`
*   **Método:** `PUT`
*   **Parámetros:** `id` (Long) en la URL.
*   **Cuerpo (JSON):** Objeto `ExerciseDto` con los nuevos datos.
*   **Respuesta Exitosa:** `200 OK`.

### 3. Eliminar Ejercicio
*   **URL:** `/delete/{id}`
*   **Método:** `DELETE`
*   **Parámetros:** `id` (Long) en la URL.
*   **Respuesta Exitosa:** `204 No Content`.

### 4. Buscar por Grupo
*   **URL:** `/findByGroup`
*   **Método:** `GET`
*   **Parámetros Query:** `group` (Ej: `SUPERIOR`, `INFERIOR`, etc.)
*   **Respuesta Exitosa:** `200 OK` con lista de ejercicios.

### 5. Buscar por Músculo Objetivo
*   **URL:** `/findByMuscle`
*   **Método:** `GET`
*   **Parámetros Query:** `targetMuscle` (Ej: `BICEPS`, `CUADRICEPS`, etc.)
*   **Respuesta Exitosa:** `200 OK` con lista de ejercicios.

### 6. Buscar por Nombre
*   **URL:** `/findByNameLike`
*   **Método:** `GET`
*   **Parámetros Query:** `name` (String)
*   **Respuesta Exitosa:** `200 OK` con lista de ejercicios que coincidan parcialmente.

## 🛠️ Tecnologías Utilizadas
*   **Java 17+**
*   **Spring Boot** (Web, Data JPA)
*   **Arquitectura DTO** para la transferencia de datos.

---
*Nota: Todos los endpoints devuelven un error `500 Internal Server Error` en caso de fallos inesperados en el servidor.*
