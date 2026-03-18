# 📚 API REST de Gestión de Biblioteca

Este proyecto es una API RESTful desarrollada con **Java y Spring Boot**, diseñada para gestionar el inventario y los autores de una biblioteca.

El objetivo principal de este proyecto es demostrar el dominio en la creación de arquitecturas backend escalables (N-Capas), el manejo de bases de datos relacionales avanzadas y la implementación de buenas prácticas como el testing automático.

## 🛠️ Tecnologías Utilizadas

* **Framework:** Spring Boot 3 / Java 21
* **Base de Datos:** PostgreSQL
* **ORM:** Spring Data JPA / Hibernate
* **Testing:** JUnit 5, Mockito, MockMvc
* **Herramientas:** Maven, Postman, pgAdmin

## 🚀 Características Principales

* **Arquitectura N-Capas:** Separación clara de responsabilidades (Controllers, Services, Repositories).
* **Relaciones en Base de Datos:** Manejo de relaciones 1:N (`@OneToMany`, `@ManyToOne`) entre Autores y Libros, resolviendo la recursividad infinita de JSON mediante `@JsonIgnoreProperties`.
* **Integridad de Datos:** Uso de `CascadeType.ALL` para asegurar la eliminación en cascada segura (borrar un autor elimina sus libros asociados, pero no deja registros huérfanos).
* **Testing Automatizado:** * Tests Unitarios para la capa de Servicio (`@InjectMocks`, `@Mock`).
    * Tests de Integración Web para la capa de Controladores simulando peticiones HTTP con `MockMvc` (`@WebMvcTest`).

## ⚙️ Estructura de Endpoints (CRUD)

La API permite realizar operaciones CRUD completas tanto para `Autores` como para `Libros`.

### Autores (`/api/autores`)
* `GET /api/autores` - Lista todos los autores (y sus libros anidados).
* `POST /api/autores` - Crea un nuevo autor.
* `PUT /api/autores/{id}` - Actualiza un autor existente.
* `DELETE /api/autores/{id}` - Elimina un autor (y sus libros en cascada).

### Libros (`/api/libros`)
* `GET /api/libros` - Lista todos los libros.
* `POST /api/libros` - Crea un nuevo libro (requiere pasar el `id` del autor).
* `PUT /api/libros/{id}` - Actualiza un libro.
* `DELETE /api/libros/{id}` - Elimina un libro de la base de datos.