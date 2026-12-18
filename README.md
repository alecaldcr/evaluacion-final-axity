# Vehicle Rental System

Sistema de gestión de renta de vehículos desarrollado como proyecto final del programa de formación en desarrollo de software de Axity.

El proyecto está compuesto por una API REST desarrollada con Java y Spring Boot, una base de datos PostgreSQL y una aplicación web desarrollada con Angular.

Actualmente, el desarrollo contempla la administración de la información del sistema y la autenticación de empleados mediante JSON Web Token (JWT).

# 0. Instalación y ejecución del proyecto con Docker Compose

## Requisitos previos

Para ejecutar el proyecto únicamente se necesita:

- Docker Desktop instalado y en ejecución.
- Git para clonar el repositorio.

No es necesario instalar Java, Maven, Node.js, Angular ni PostgreSQL. Docker se encarga de construir y ejecutar los servicios.

## 0.1. Clonar el repositorio

```bash
git clone URL_DEL_REPOSITORIO
```

Ingresar a la carpeta del proyecto:

```bash
cd evaluacion-final-axity
```

## 0.2. Construir y ejecutar los servicios

Desde la carpeta raíz del proyecto, ejecutar:

```bash
docker compose up --build
```

Docker Compose construirá las imágenes y levantará los siguientes servicios:

| Servicio | Puerto |
|---|---|
| Frontend (Angular) | 4200 |
| Backend (Spring Boot) | 8080 |
| Base de datos (PostgreSQL) | 5432 |

Durante la primera ejecución:

1. PostgreSQL crea automáticamente el usuario `vehicle_app`.
2. Crea la base de datos `vehicle_rental`.
3. Ejecuta el script `renta_vehiculos_DDL.sql` para crear las tablas.
4. Ejecuta el script `renta_vehiculos_DML.sql` para insertar los datos iniciales.
5. Spring Boot se conecta a PostgreSQL.
6. Angular queda disponible para acceder al sistema.

**Importante:** Los scripts SQL se ejecutan automáticamente únicamente cuando PostgreSQL inicializa un volumen nuevo. En ejecuciones posteriores se conserva la información existente.

## 0.3. Acceder al sistema

Una vez que los contenedores estén levantados, abrir el navegador:

- Frontend: http://localhost:4200
- Backend: http://localhost:8080

### Usuario de prueba

| Campo | Credencial |
|---|---|
| Usuario | `lmartinez` |
| Contraseña | `LauraVR2026!` |

## 0.4. Detener los servicios

Para detener los contenedores sin eliminar la información de la base de datos:

```bash
docker compose down
```

## 0.5. Reiniciar la base de datos desde cero

Si se necesita ejecutar nuevamente los scripts DDL y DML desde una base de datos vacía:

```bash
docker compose down -v
docker compose up --build
```

**Advertencia:** El parámetro `-v` elimina el volumen de PostgreSQL y, por tanto, todos los datos almacenados. Los scripts de inicialización volverán a ejecutarse al crear el volumen nuevo.

---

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
│   │   │   │   ├── guards/
│   │   │   │   ├── interceptors/
│   │   │   │   └── services/
│   │   │   │
│   │   │   ├── features/
│   │   │   │   ├── auth/
│   │   │   │   │   └── login/
│   │   │   │   │
│   │   │   │   ├── categories/
│   │   │   │   ├── customers/
│   │   │   │   ├── dashboard/
│   │   │   │   ├── employees/
│   │   │   │   ├── layout/
│   │   │   │   │   └── main-layout/
│   │   │   │   ├── rentals/
│   │   │   │   ├── reports/
│   │   │   │   └── vehicles/
│   │   │   │
│   │   │   ├── shared/
│   │   │   │   ├── components/
│   │   │   │   └── models/
│   │   │   │
│   │   │   ├── app.config.ts
│   │   │   ├── app.routes.ts
│   │   │   └── app.ts
│   │   │
│   │   ├── environments/
│   │   │   └── environment.ts
│   │   │
│   │   └── styles.css
│   │
│   ├── angular.json
│   ├── package.json
│   └── tsconfig.json
│
├── compose.yaml
├── .gitignore
└── README.md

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

``` bash - Levanta el Backend desde backend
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
http://localhost:4200/login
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

### Credenciales de acceso

| Usuario | Contraseña |
|---|---|
| `admin` | `AdminVR2026!` |
| `lmartinez` | `LauraVR2026!` |
| `chernandez` | `CarlosVR2026!` |

## 8. Endpoints implementados e integración con el frontend

El backend expone los siguientes endpoints REST para la administración del sistema de renta de vehículos. El frontend Angular consume estos servicios mediante servicios HTTP.

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/auth/login` | Autenticación de empleados |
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

**Nota:** La existencia de un endpoint en esta tabla no implica que todas sus operaciones hayan sido probadas individualmente. La actualización de vehículos está implementada, pero queda pendiente su validación mediante Postman.

### 8.1. Integración con Angular

El frontend se organizó mediante componentes standalone y una arquitectura basada en funcionalidades.

Los módulos contemplados son:

- **Autenticación:** inicio de sesión de empleados.
- **Dashboard:** pantalla principal del sistema.
- **Vehículos:** administración de vehículos.
- **Clientes:** administración de clientes.
- **Empleados:** administración de empleados.
- **Categorías:** consulta y administración de categorías de vehículos.
- **Rentas:** gestión de rentas de vehículos.
- **Reportes:** estructura inicial del módulo.

La comunicación con el backend se realiza mediante `HttpClient` y servicios específicos para cada funcionalidad.

La dirección base de la API se configura mediante el archivo `environment.ts`.

## 9. Seguridad y configuración

El proyecto contempla los siguientes mecanismos:

### Backend

- Autenticación mediante Spring Security.
- Generación y validación de tokens JWT.
- Verificación de contraseñas mediante BCrypt.
- Protección de los endpoints que requieren autenticación.
- Configuración CORS para permitir la comunicación entre Angular y Spring Boot.
- Configuración de secretos mediante variables de entorno, evitando almacenarlos directamente en `application.properties`.

### Frontend

- Formulario de inicio de sesión.
- Servicio de autenticación (`AuthService`).
- Almacenamiento del token JWT en `sessionStorage`.
- Interceptor HTTP para adjuntar el token de autenticación a las solicitudes.
- Guard de autenticación (`authGuard`) para proteger las rutas privadas.
- Configuración de rutas mediante Angular Router.

La autenticación permite identificar a los empleados. Actualmente, el backend asigna la autoridad `ROLE_USER` a todos los empleados autenticados; todavía no existe una diferenciación de permisos por rol administrativo.

Las claves secretas, contraseñas y demás credenciales de configuración no deben publicarse en el repositorio.

## 10. Estado actual del desarrollo

El proyecto comprende los siguientes avances:

### 10.1. Backend

- Estructura inicial del proyecto Spring Boot.
- Configuración de PostgreSQL.
- Definición de entidades y repositorios.
- Implementación de servicios y controladores REST.
- Objetos DTO para solicitudes y respuestas.
- Manejo centralizado de excepciones.
- Configuración de Spring Security.
- Autenticación mediante JWT.
- Verificación de contraseñas mediante BCrypt.
- Configuración CORS.
- Pruebas de los endpoints mediante Postman.
- Ejecución de pruebas automatizadas con Maven.

### 10.2. Frontend

- Configuración inicial del proyecto Angular.
- Organización mediante componentes standalone.
- Configuración de rutas de navegación.
- Implementación del formulario de inicio de sesión.
- Creación del servicio de autenticación.
- Implementación del interceptor HTTP.
- Implementación del guard de autenticación.
- Configuración de la comunicación con el backend mediante `HttpClient`.
- Creación de servicios para las funcionalidades de vehículos, clientes, empleados, categorías y rentas.
- Creación de componentes para las funcionalidades anteriores.
- Implementación de la estructura visual principal (layout y dashboard).
- Almacenamiento del token JWT durante la sesión.

### 10.3. Aspectos pendientes

- Completar y validar las operaciones de cada módulo del frontend.
- Validar individualmente las operaciones HTTP pendientes.
- Completar la funcionalidad del módulo de reportes.
- Realizar pruebas integrales de navegación, autenticación y operaciones entre frontend y backend.

El proyecto continúa en desarrollo. La implementación de una interfaz o de un servicio no implica necesariamente que todas sus operaciones estén terminadas y validadas.

## 11. Autoría

Proyecto desarrollado como parte del programa de formación en desarrollo de software de Axity.