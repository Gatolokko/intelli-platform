# SmartGym

SmartGym es una aplicación web desarrollada con Spring Boot para la gestión básica de clientes, planes y membresías de un gimnasio.

El proyecto forma parte de un ejercicio práctico de desarrollo y despliegue que incluye PostgreSQL, GitHub, Docker, AWS EC2, dominio y HTTPS.

## Funcionalidades actuales

- Página web moderna con Bootstrap.
- Navegación entre las secciones del sistema.
- API REST para gestionar clientes.
- Operaciones CRUD:
    - Crear clientes.
    - Consultar clientes.
    - Actualizar clientes.
    - Eliminar clientes.
- Persistencia de información en PostgreSQL.
- Arquitectura por capas.

## Tecnologías

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Bootstrap 5
- HTML5
- CSS3
- JavaScript
- Postman
- Git y GitHub

## Arquitectura del proyecto

```text
src/main/java/com/example/awsdemo
├── config
├── controller
├── dto
├── exception
├── model
├── repository
├── service
└── AwsRestApiApplication.java
```

La aplicación sigue la arquitectura:

```text
Controller → Service → Repository → PostgreSQL
```

## Requisitos

Antes de ejecutar el proyecto se requiere:

- Java 17 o superior
- Maven
- PostgreSQL 17
- IntelliJ IDEA o un editor compatible
- Git

## Base de datos

Crear la base de datos en PostgreSQL:

```sql
CREATE DATABASE smartgym_db;
```

La configuración predeterminada utiliza:

```text
Base de datos: smartgym_db
Puerto PostgreSQL: 5432
Puerto de la aplicación: 8081
```

Las variables disponibles son:

```text
DB_URL
DB_USERNAME
DB_PASSWORD
SERVER_PORT
```

## Ejecutar localmente

Clonar el repositorio:

```bash
git clone https://github.com/Gatolokko/intelli-platform.git
```

Entrar al proyecto:

```bash
cd intelli-platform
```

Compilar:

```bash
./mvnw clean compile
```

Ejecutar:

```bash
./mvnw spring-boot:run
```

Abrir en el navegador:

```text
http://localhost:8081
```

## API REST

### Listar clientes

```http
GET /api/clientes
```

### Consultar un cliente

```http
GET /api/clientes/{id}
```

### Crear un cliente

```http
POST /api/clientes
Content-Type: application/json
```

Ejemplo:

```json
{
  "nombre": "Ana Torres",
  "correo": "ana@smartgym.com",
  "telefono": "0966666666",
  "plan": "Mensual",
  "activo": true
}
```

### Actualizar un cliente

```http
PUT /api/clientes/{id}
Content-Type: application/json
```

### Eliminar un cliente

```http
DELETE /api/clientes/{id}
```

## Swagger

Con la aplicación ejecutándose, la documentación de la API estará disponible en:

```text
http://localhost:8081/swagger-ui.html
```

## Fases del proyecto

- [x] Fase 1: página web moderna con Bootstrap.
- [x] Fase 2: API REST con GET, POST, PUT y DELETE.
- [x] Fase 3: PostgreSQL y Spring Data JPA.
- [ ] Fase 4: publicación y documentación en GitHub.
- [ ] Fase 5: imagen y contenedor Docker.
- [ ] Fase 6: despliegue en AWS EC2.
- [ ] Fase 7: dominio y certificado HTTPS.

## Autor

Antonio Cajamarca

Proyecto académico y práctico de despliegue de aplicaciones con Spring Boot.