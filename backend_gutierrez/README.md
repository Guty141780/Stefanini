# Backend Gutierrez

API REST para gestión de personas desarrollada con Spring Boot.

## Tecnologías

- Java 17
- Spring Boot 3.5.11
- Spring Data JPA
- MySQL
- MapStruct
- Lombok
- Swagger (SpringDoc OpenAPI)
- JUnit 5 + Mockito

## Requisitos

- Java 17+
- MySQL/MariaDB
- Maven

## Base de datos

Ejecutar el script `script_bd_gutierrez.sql` ubicado en la raíz del proyecto para crear la base de datos, la tabla y el usuario de conexión.

```sql
script_bd_gutierrez.sql
```

## Ejecución

```bash
mvn spring-boot:run
```

La API se levanta en `http://localhost:8080`

## Documentación API

Swagger UI disponible en: `http://localhost:8080/swagger-ui.html`

## Endpoints

| Método | Endpoint           | Descripción              |
|--------|--------------------|--------------------------|
| GET    | /api/persons       | Listar todas las personas|
| GET    | /api/persons/{id}  | Obtener persona por ID   |
| POST   | /api/persons       | Crear persona            |
| PUT    | /api/persons/{id}  | Actualizar persona       |
| DELETE | /api/persons/{id}  | Eliminar persona         |

## Tests

```bash
mvn test
```