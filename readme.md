# Foro Hub - Challenge Alura

## Descripción
Este proyecto es un **Foro Hub** desarrollado como parte del **Challenge de Alura**.  
Es una **aplicación de backend** en **Java con Spring Boot** que permite gestionar **tópicos de discusión** en un foro.  
Los usuarios pueden **crear, listar, buscar, actualizar y eliminar** tópicos mediante **REST API**, y la seguridad se gestiona mediante **JWT**.  
La información se persiste en **PostgreSQL** para consultas rápidas y confiables.

---

## Funcionalidades

La aplicación ofrece las siguientes funcionalidades:

1. **Crear un nuevo tópico**
    - Endpoint: `POST /topicos`
    - Permite registrar un nuevo tópico con título, contenido, autor y fecha de creación.

2. **Listar todos los tópicos**
    - Endpoint: `GET /topicos`
    - Muestra todos los tópicos almacenados en la base de datos.

3. **Listar los 10 tópicos más recientes**
    - Endpoint: `GET /topicos/recientes`
    - Permite consultar los últimos 10 tópicos según la fecha de creación.

4. **Buscar tópicos por título**
    - Endpoint: `GET /topicos/buscar?titulo=<texto>`
    - Permite filtrar tópicos cuyo título contenga un texto específico (case-insensitive).

5. **Actualizar un tópico**
    - Endpoint: `PUT /topicos/{id}`
    - Permite modificar título, contenido, autor o fecha de un tópico existente.

6. **Eliminar un tópico**
    - Endpoint: `DELETE /topicos/{id}`
    - Elimina un tópico de la base de datos según su ID.

7. **Autenticación y generación de token JWT**
    - Endpoint: `POST /auth/login`
    - Se envía `username` y `password`, se valida y devuelve un token JWT para acceder a rutas protegidas.

---

## Tecnologías utilizadas

- **Java 17/21**
- **Spring Boot 3.x**
- **Spring Data JPA** para persistencia en PostgreSQL
- **PostgreSQL** como gestor de base de datos
- **Maven** para gestión de dependencias
- **Spring Security con JWT** para autenticación y autorización
- **Librerías opcionales**: DevTools, Jackson

---

## Estructura del proyecto

- `model` → Clase `Topico` (entidad JPA)
- `repository` → Interface `TopicoRepository`
- `service` → Clase `TopicoService` (lógica de negocio)
- `controller` → Clase `TopicoController` (endpoints REST)
- `security` → JWTFilter, TokenService, SecurityConfig
- `service` → UserDetailsServiceImpl para manejo de usuarios
- `controller` → AuthController para login y token JWT

---

## Configuración de la base de datos

1. Instalar PostgreSQL.
2. Crear base de datos `foro_hub`.
3. Crear usuario con permisos sobre la base.
4. Configurar `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/foro_hub
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
