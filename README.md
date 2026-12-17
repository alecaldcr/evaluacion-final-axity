# Vehicle Rental System

Sistema de gestión de renta de vehículos desarrollado como proyecto final del programa de formación en desarrollo de software de Axity.

El proyecto está compuesto por una API REST desarrollada con Java y Spring Boot, una base de datos PostgreSQL y una aplicación web desarrollada con Angular.

Actualmente, el desarrollo contempla la administración de la información del sistema y la autenticación de empleados mediante JSON Web Token (JWT).

## 1. Tecnologías utilizadas

### Backend
- Java 21 LTS
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Maven
- JSON Web Token (JWT)
- BCrypt para la verificación y codificación de contraseñas.

### Base de datos
- PostgreSQL 17
- SQL
- Docker
- Docker Compose

### Frontend
- Angular 22
- TypeScript
- HTML5
- CSS3
- Node.js
- npm

### Herramientas de desarrollo
- IntelliJ IDEA
- Visual Studio Code
- Postman
- Git
- GitHub

## 2. Estructura del proyecto

```text
vehicle-rental-system/
│
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/vehiclerental/backend/
│   │   │   │       ├── config/
│   │   │   │       ├── controller/
│   │   │   │       ├── dto/
│   │   │   │       ├── entity/
│   │   │   │       ├── exception/
│   │   │   │       ├── repository/
│   │   │   │       ├── security/
│   │   │   │       └── service/
│   │   │   │
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   │
│   │   └── test/
│   │
│   └── pom.xml
│
├── database/
│   ├── ddl/
│   └── dml/
│
├── frontend/
│   ├── src/
│   │   ├── app/
│   │   │   ├── core/
│   │   │   ├── features/
│   │   │   │   └── auth/
│   │   │   │       ├── auth.service.ts
│   │   │   │       └── login/
│   │   │   ├── shared/
│   │   │   │   └── models/
│   │   │   └── environments/
│   │   │
│   │   └── styles.css
│   │
│   ├── angular.json
│   └── package.json
│
├── docker-compose.yml
├── .gitignore
└── README.md
```

## 3. Requisitos previos

Para ejecutar el proyecto se requieren las siguientes herramientas:

| Herramienta | Versión |
|---|---|
| Java JDK | 21 LTS |
| Maven | 3.10 o compatible |
| PostgreSQL | 17 |
| Docker | Compatible con Docker Compose |
| Node.js | 24.x |
| npm | 11.x |
| Angular CLI | 22.x |
| Git | Versión reciente |

## 4. Base de datos

El proyecto utiliza PostgreSQL como sistema de gestión de base de datos.

La base de datos se denomina:

```text
vehicle_rental
```

Los scripts SQL están organizados en dos directorios:

- `database/ddl/`: instrucciones de definición de la estructura de la base de datos.
- `database/dml/`: instrucciones de manipulación e inserción de datos.

La configuración de conexión se encuentra en el archivo `application.properties` del backend.

La URL de conexión contempla la siguiente configuración:

```properties
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/vehicle_rental}
```

El proyecto incluye un archivo `docker-compose.yml` para la configuración de los servicios mediante Docker Compose.

Para iniciar los servicios:

```bash
docker compose up -d
```

Para consultar los contenedores activos:

```bash
docker ps
```

## 5. Backend

El backend está desarrollado con Java y Spring Boot bajo una arquitectura organizada por responsabilidades.

### Organización de paquetes

| Paquete | Responsabilidad |
|---|---|
| config | Configuración de la aplicación y seguridad |
| controller | Exposición de los endpoints REST |
| dto | Objetos de transferencia de datos |
| entity | Entidades relacionadas con la base de datos |
| exception | Manejo de excepciones |
| repository | Acceso y persistencia de datos |
| security | Autenticación y gestión de JWT |
| service | Lógica de negocio |

### Ejecución

Desde la carpeta `backend`:

```bash
mvn spring-boot:run
```

El servidor utiliza el puerto 8080 en la configuración de desarrollo.

Dirección base:

```text
http://localhost:8080
```

### Ejecución de pruebas

Para ejecutar las pruebas automatizadas:

```bash
mvn clean test
```

## 6. Frontend

La aplicación web está desarrollada con Angular y utiliza componentes standalone.

La comunicación con el backend se configura mediante el archivo:

```text
frontend/src/environments/environment.ts
```

Configuración de desarrollo:

```typescript
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api',
};
```

### Instalación de dependencias

Desde la carpeta `frontend`:

```bash
npm install
```

### Ejecución

```bash
ng serve
```

La aplicación estará disponible en:

```text
http://localhost:4200
```

## 7. Autenticación

El sistema utiliza Spring Security para proteger los recursos de la API y JWT para gestionar la autenticación.

### Flujo de autenticación

1. El empleado introduce su usuario y contraseña en el formulario de inicio de sesión.
2. Angular envía las credenciales al backend.
3. Spring Security realiza la autenticación.
4. Las contraseñas se verifican utilizando BCrypt.
5. Si las credenciales son válidas, el backend genera un token JWT.
6. Angular recibe el token y lo almacena en `sessionStorage`.
7. El interceptor HTTP agrega el token a las solicitudes protegidas mediante el encabezado `Authorization`.

### Endpoint de autenticación

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/auth/login` | Autenticación de empleados |

### Ejemplo de solicitud

```json
{
  "usuario": "usuario_empleado",
  "contrasenia": "contraseña"
}
```

### Ejemplo de respuesta

```json
{
  "token": "JWT_GENERADO",
  "tipo": "Bearer"
}
```

Las credenciales de autenticación se envían mediante una solicitud HTTP POST.

El token se utiliza para autenticar las solicitudes posteriores a los recursos protegidos.

## 8. Endpoints implementados

La siguiente tabla describe los endpoints existentes en los controladores del backend.

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/auth/login` | Autenticación |
| POST | `/api/customers` | Registrar cliente |
| GET | `/api/customers` | Consultar clientes |
| GET | `/api/customers/{id}` | Consultar cliente por ID |
| POST | `/api/employees` | Registrar empleado |
| GET | `/api/employees/{id}` | Consultar empleado por ID |
| DELETE | `/api/employees/{id}` | Eliminar empleado |
| GET | `/api/categories` | Consultar categorías |
| GET | `/api/categories/{id}` | Consultar categoría por ID |
| POST | `/api/categories` | Registrar categoría |
| DELETE | `/api/categories/{id}` | Eliminar categoría |
| GET | `/api/vehicles` | Consultar vehículos |
| GET | `/api/vehicles/{id}` | Consultar vehículo por ID |
| POST | `/api/vehicles` | Registrar vehículo |
| PUT | `/api/vehicles/{id}` | Actualizar vehículo |
| DELETE | `/api/vehicles/{id}` | Eliminar vehículo |
| GET | `/api/rentals/{id}` | Consultar renta por ID |
| POST | `/api/rentals` | Registrar renta |
| DELETE | `/api/rentals/{id}` | Eliminar renta |

**Nota:** La existencia de un endpoint en esta tabla no implica que todas las operaciones hayan sido probadas individualmente. La actualización de vehículos está implementada, pero queda pendiente su validación mediante Postman.

## 9. Seguridad y configuración

El proyecto contempla los siguientes mecanismos:

- Autenticación mediante Spring Security.
- Generación y validación de JWT.
- Verificación de contraseñas mediante BCrypt.
- Interceptor HTTP para adjuntar el token de autenticación.
- Protección de recursos que requieren autenticación.
- Configuración CORS para la comunicación entre frontend y backend.

Las claves secretas, contraseñas y demás credenciales de configuración no deben publicarse en el repositorio.

## 10. Estado actual del desarrollo

La etapa documentada comprende:

- Estructura inicial del proyecto.
- Configuración del backend.
- Configuración de PostgreSQL.
- Entidades y repositorios.
- Servicios y controladores REST.
- Objetos DTO para solicitudes y respuestas.
- Manejo centralizado de excepciones.
- Configuración de Spring Security.
- Autenticación mediante JWT.
- Cifrado y verificación de contraseñas mediante BCrypt.
- Configuración inicial del frontend Angular.
- Formulario de inicio de sesión.
- Comunicación entre Angular y Spring Boot.
- Almacenamiento del token de autenticación en sesión.

El proyecto continúa en desarrollo y las funcionalidades adicionales se incorporarán progresivamente.

## 11. Autoría

Proyecto desarrollado como parte del programa de formación en desarrollo de software de Axity.