# 🎮 Finance Fantasy — Backend

API REST para una aplicación de finanzas personales con estética *gamer / pixel art*. Gestiona usuarios con autenticación segura (Spring Security + JWT) y un CRUD completo de transacciones (ingresos y gastos) asociadas a cada usuario, con resúmenes mensuales e histórico.

> Parte del proyecto **Finance Fantasy**. El frontend vive en un repositorio/carpeta aparte (`finance-fantasy-frontend`).

---

## Stack

| Categoría        | Tecnología                                  |
|------------------|---------------------------------------------|
| Lenguaje         | Java 25                                      |
| Framework        | Spring Boot 4.1.0                             |
| Seguridad        | Spring Security + JWT (jjwt 0.13)            |
| Persistencia     | Spring Data JPA (Hibernate)                  |
| Base de datos    | PostgreSQL (producción) · H2 (tests)         |
| Validación       | Spring Boot Starter Validation               |
| Utilidades       | Lombok                                        |
| Build            | Maven (con Maven Wrapper)                     |
| Testing          | JUnit 5 · Spring Security Test · H2          |

---

##  Arquitectura

Arquitectura en capas (controller → service → repository) con DTOs de entrada/salida y mappers, para no exponer entidades directamente:

- **Controller** — expone los endpoints REST y delega en los servicios.
- **Service** — lógica de negocio (interfaz + implementación).
- **Repository** — acceso a datos vía Spring Data JPA.
- **DTO** — objetos de request/response desacoplados de las entidades.
- **Mapper** — conversión entidad ↔ DTO.
- **Security** — filtro JWT, generación/validación de tokens y configuración de seguridad.
- **Exception** — manejo global de errores con respuestas consistentes.

---

## Estructura de carpetas

```
finance-fantasy-backend/
├── src/
│   ├── main/
│   │   ├── java/com/financefantasy/backend/
│   │   │   ├── BackendApplication.java          # Punto de entrada Spring Boot
│   │   │   ├── config/
│   │   │   │   └── CorsConfig.java               # Configuración CORS
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java           # Registro y login
│   │   │   │   ├── TransactionController.java    # CRUD + resúmenes
│   │   │   │   └── UserController.java           # Perfil del usuario
│   │   │   ├── dto/
│   │   │   │   ├── request/                      # LoginRequest, RegisterRequest, TransactionRequest
│   │   │   │   └── response/                     # AuthResponse, ErrorResponse, Transaction/Monthly...
│   │   │   ├── entity/
│   │   │   │   ├── User.java
│   │   │   │   ├── Transaction.java
│   │   │   │   └── enums/
│   │   │   │       ├── Category.java             # Categorías (Mercado, Salidas, Nómina...)
│   │   │   │       └── TransactionType.java      # INGRESO / GASTO
│   │   │   ├── exception/
│   │   │   │   ├── EmailAlreadyExistsException.java
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   └── GlobalExceptionHandler.java   # Manejo centralizado de errores
│   │   │   ├── mapper/
│   │   │   │   ├── TransactionMapper.java
│   │   │   │   └── UserMapper.java
│   │   │   ├── repository/
│   │   │   │   ├── TransactionRepository.java
│   │   │   │   └── UserRepository.java
│   │   │   ├── security/
│   │   │   │   ├── SecurityConfig.java           # Cadena de filtros de seguridad
│   │   │   │   ├── JwtService.java               # Genera y valida los JWT
│   │   │   │   ├── JwtAuthenticationFilter.java  # Intercepta y valida el token por request
│   │   │   │   └── CustomUserDetailsService.java # Carga el usuario para autenticación
│   │   │   └── service/
│   │   │       ├── TransactionService.java
│   │   │       ├── UserService.java
│   │   │       └── impl/                         # Implementaciones de los servicios
│   │   └── resources/
│   │       ├── application.properties            # Config base (perfil, JPA, CORS)
│   │       ├── application-local.properties      # Config local (NO se versiona)
│   │       └── application-local.properties.example
│   └── test/
│       └── java/com/financefantasy/backend/
│           ├── repository/TransactionRepositoryTest.java
│           └── service/TransactionServiceImplTest.java
├── pom.xml
└── mvnw / mvnw.cmd                               # Maven Wrapper
```

---

## Endpoints principales

Todas las rutas bajo `/api/transactions` y `/api/users` requieren un JWT válido en el header:
`Authorization: Bearer <token>`.

### Autenticación — `/api/auth`

| Método | Ruta        | Descripción                          | Auth |
|--------|-------------|--------------------------------------|------|
| POST   | `/register` | Registra un usuario (nombre, email, contraseña) | ❌ |
| POST   | `/login`    | Inicia sesión y devuelve un JWT      | ❌ |

### Transacciones — `/api/transactions`

| Método | Ruta                | Descripción                                              | Auth |
|--------|---------------------|---------------------------------------------------------|------|
| POST   | `/`                 | Crea una transacción                                     | ✅ |
| GET    | `/`                 | Lista transacciones. Filtros: `?year`, `?month`, `?category` | ✅ |
| GET    | `/{id}`             | Obtiene una transacción por id                           | ✅ |
| PUT    | `/{id}`             | Edita una transacción                                    | ✅ |
| DELETE | `/{id}`             | Elimina una transacción                                  | ✅ |
| GET    | `/summary`          | Resumen mensual: `?year`, `?month` (ingresos, gastos, balance) | ✅ |
| GET    | `/summary/history`  | Histórico de meses: `?months=12` (por defecto)           | ✅ |

### Usuario — `/api/users`

| Método | Ruta   | Descripción                     | Auth |
|--------|--------|---------------------------------|------|
| GET    | `/me`  | Perfil del usuario autenticado  | ✅ |
| DELETE | `/me`  | Elimina la cuenta del usuario   | ✅ |

**Categorías disponibles:**
Gastos → `MERCADO`, `SALIDAS`, `HOGAR`, `TRANSPORTE`, `CUIDADO_PERSONAL`, `SHOPPING`, `OTRO`.
Ingresos → `NOMINA`, `EXTRAS`.

---

## Puesta en marcha

### Requisitos previos
- Java 25 (JDK)
- PostgreSQL en ejecución
- Maven (o usa el wrapper incluido `./mvnw`)

### 1. Crear la base de datos
```sql
CREATE DATABASE finance_fantasy;
```

### 2. Configurar variables locales
Copia el archivo de ejemplo y rellena tus valores:
```bash
cp src/main/resources/application-local.properties.example src/main/resources/application-local.properties
```
Necesitarás definir, entre otros: usuario y contraseña de PostgreSQL, el secreto JWT (`jwt.secret`) y la expiración del token (`jwt.expiration`).

> ⚠️ `application-local.properties` contiene credenciales y **no debe subirse a Git**.

### 3. Ejecutar la aplicación
```bash
./mvnw spring-boot:run
```
La API queda disponible en `http://localhost:8080`.

### 4. Ejecutar los tests
```bash
./mvnw test
```

---

## Seguridad

- Autenticación **stateless** basada en JWT: cada request protegida se valida en `JwtAuthenticationFilter`.
- Contraseñas cifradas (BCrypt) antes de persistirse.
- Cada transacción queda vinculada al usuario autenticado; un usuario solo accede a sus propios datos.
- CORS configurado para el origen del frontend (`http://localhost:5173` en desarrollo).

---

## Autora

[Viviana Andrango](https://github.com/alvi103-png)