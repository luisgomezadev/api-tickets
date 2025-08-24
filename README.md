# Tickets API

API RESTful desarrollada en **Java + Spring Boot** para la gestión de tickets.  
Incluye CRUD, paginación, filtrado, DTOs y manejo global de excepciones.

## Características
- Crear, editar, eliminar y listar tickets.
- Paginación y ordenamiento por fecha de creación.
- Filtro por `usuario`.
- Manejo global de excepciones (`@ControllerAdvice`).
- Validación automática de enums y errores personalizados (`404`, `400`, `500`).
- Base de datos MySQL.

---

## Requisitos previos
- **Java 17**
- **Maven 3.9+**
- **MySQL**

## Configuración de MySQL

1. Crear la base de datos llamada `tickets`:
```sql
CREATE DATABASE tickets;
```

2. Configurar conexión en `src/main/resources/application.properties`:
```bash
spring.datasource.url=jdbc:mysql://localhost:3306/tickets?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_CONTRASEÑA
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
spring.jpa.properties.hibernate.format_sql=true
```
