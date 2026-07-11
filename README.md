# TiendaTech API 

API REST para la plataforma de comercio electrónico ShopNow, construida con Spring Boot siguiendo una arquitectura de microservicios.

## Integrante

| Benjamín Sandoval | Jefe de Proyecto / Desarrollador |

## Arquitectura

El sistema sigue el patrón **Controller → Service → Repository** por cada dominio, con autenticación mediante **JWT** y documentación interactiva con **Swagger/OpenAPI**.

## Microservicios implementados

| # | Microservicio | Ruta base |
|---|--------------|-----------|
| 1 | Usuarios | `/api/v1/usuarios` |
| 2 | Productos | `/api/v1/productos` |
| 3 | Categorías | `/api/v1/categorias` |
| 4 | Pedidos | `/api/v1/pedidos` |
| 5 | Carrito | `/api/v1/carrito` |
| 6 | Pagos | `/api/v1/pagos` |
| 7 | Inventario | `/api/v1/inventario` |
| 8 | Envíos | `/api/v1/envios` |
| 9 | Reseñas | `/api/v1/resenas` |
| 10 | Notificaciones | `/api/v1/notificaciones` |

## Tecnologías

- Java 21
- Spring Boot 4.0.6
- Spring Security + JWT
- Spring Data JPA + Hibernate
- MySQL
- Swagger / SpringDoc OpenAPI
- Spring HATEOAS
- JUnit 5 + Mockito
- Maven

## Ejecución local

### Requisitos previos
- Java 21
- MySQL Laragon
- IntelliJ IDEA

### Pasos

1. Clona el repositorio:
```bash
git clone https://github.com/BenjaminSandoval1/tiendatech-api.git
```

2. Crea la base de datos en MySQL:
```sql
CREATE DATABASE tiendatech;
```

3. Configura tus credenciales en `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    username: tu_usuario
    password: tu_password
```

4. Corre la aplicación desde IntelliJ ejecutando `TiendatechApiApplication`

5. Accede a Swagger UI: http://localhost:8080/swagger-ui/index.html

## Autenticación

1. Regístrate en `POST /api/v1/usuarios/registro`
2. Haz login en `POST /api/v1/usuarios/login` y copia el token
3. En Swagger, clic en **Authorize** 🔓 y pega el token
4. Ahora puedes usar todos los endpoints protegidos

## Pruebas unitarias

```bash
mvn test
```
Pruebas unitarias sobre la capa de Service (UsuarioService, ProductoService, CategoriaService) usando JUnit 5 + Mockito.
