# E-Commerce API

REST API completa para plataforma de comercio electrónico, construida con Spring Boot y PostgreSQL.

## Tech Stack

- **Java 21** + **Spring Boot 4.1**
- **Spring Security** + **JWT** (autenticación stateless)
- **Spring Data JPA** + **Hibernate**
- **PostgreSQL** (Neon)
- **Docker**
- **Swagger UI** (documentación)

## Funcionalidades

- Registro e inicio de sesión con JWT
- Roles: `USER` y `ADMIN`
- CRUD de productos y categorías (admin)
- Carrito de compras por usuario
- Gestión de órdenes con estados (PENDIENTE, CONFIRMADO, ENVIADO, ENTREGADO, CANCELADO)
- Soft delete de productos
- Documentación automática con Swagger

## Endpoints principales

| Método | Ruta | Acceso |
|--------|------|--------|
| POST | `/auth/register` | Público |
| POST | `/auth/login` | Público |
| GET | `/products` | Público |
| POST | `/products` | Admin |
| GET | `/cart` | Usuario |
| POST | `/cart/add` | Usuario |
| POST | `/orders/checkout` | Usuario |
| GET | `/orders/all` | Admin |

Documentación completa en `/swagger-ui.html`

## Correr localmente

```bash
git clone https://github.com/Diego51602/ecommerce-api-
./mvnw spring-boot:run
```

## Demo

Frontend: https://ecommerce-frontend-rose-gamma.vercel.app

Credenciales admin: `admin@ecommerce.com` / `admin123`
