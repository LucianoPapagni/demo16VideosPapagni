# Proyecto Demo - API REST con Spring Boot

## Descripción
Este proyecto es una API RESTful desarrollada con **Spring Boot** y **Java**. Implementa un modelo de arquitectura en capas (Controladores, Servicios, Repositorios) y utiliza clases e interfaces genéricas (`BaseController`, `BaseService`, `BaseRepository`) para reducir significativamente la duplicación de código en las operaciones CRUD. Además, incluye soporte para auditoría de entidades (historial de cambios) mediante **Hibernate Envers**.

## Tecnologías Utilizadas
* **Java**
* **Spring Boot** (v4.0.6)
* **Spring Data JPA** / Hibernate
* **Hibernate Envers** (Auditoría de datos)
* **Lombok** (Reducción de código boilerplate como getters, setters y constructores)
* **MySQL** (Base de datos relacional)
* **Gradle** (Gestor de dependencias y construcción)

## Estructura del Dominio (Entidades)
El modelo de datos gestiona información sobre personas, sus domicilios y sus libros preferidos o de autoría:
* `Persona`: Entidad principal con relaciones hacia `Domicilio` (OneToOne) y `Libro` (OneToMany).
* `Domicilio` y `Localidad`: Gestión de ubicaciones geográficas.
* `Libro` y `Autor`: Relación de muchos a muchos (ManyToMany) para la gestión de literatura.
* Todas las entidades heredan de una clase abstracta genérica `Base` (que provee el atributo `id`) y están auditadas con la anotación `@Audited`.

## Características Principales
1. **CRUD Genérico Avanzado**: Gracias a la herencia de las clases e interfaces `Base`, la creación de nuevos controladores, servicios y repositorios completos requiere muy pocas líneas de código.
2. **Paginación**: Soporte nativo para consultas paginadas en todos los controladores.
3. **Búsquedas Personalizadas**: El `PersonaRepository` demuestra el uso avanzado de Spring Data mediante la creación de consultas de tres formas diferentes: Inferencia de nombres de métodos (`findByNombreContaining...`), **JPQL**, y **Consultas Nativas (SQL)** para búsquedas filtradas por nombre o apellido.
4. **Auditoría (Envers)**: Configuración personalizada (`CustomRevisionListener` y entidad `Revision`) para interceptar y registrar el historial completo de cambios de cada registro en las tablas de auditoría generadas automáticamente.

## Configuración y Ejecución

### Requisitos Previos
* **MySQL**: La aplicación espera una base de datos MySQL ejecutándose en `localhost:3306`.
* Es necesario tener creada una base de datos llamada `db_persona` (las credenciales por defecto configuradas son: usuario `root` y sin contraseña).

### Pasos para inicializar
1. Clona o descarga el repositorio localmente.
2. Si tus credenciales de MySQL son diferentes, actualízalas en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=TU_USUARIO
   spring.datasource.password=TU_PASSWORD

### Endpoints Principales

Todos los controladores exponen rutas estándar para GET, POST, PUT y DELETE.

* Personas: `/api/v1/personas`

  * Búsqueda simple: `GET /api/v1/personas/search?filtro={valor}`

  * Búsqueda paginada: `GET /api/v1/personas/searchPaged?filtro={valor}&page=0&size=10`

* Autores: `/api/v1/autores`

* Localidades: `/api/v1/localidades`
