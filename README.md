# Ludoteca Tan - Backend

API REST para la gestión de una ludoteca, desarrollada con Spring Boot y Java 17. Permite gestionar categorías, autores, catálogo de juegos, clientes y préstamos con validaciones de negocio.

## Tecnologías

- Java 17
- Spring Boot 4
- Spring Data JPA e Hibernate
- Base de datos H2 en memoria
- ModelMapper
- Springdoc OpenAPI y Swagger UI
- Maven

## Estructura del proyecto

El código está organizado por módulos funcionales en `src/main/java/com/ccsw/tutorial`:

- `category`: gestión de categorías con listado completo, alta, edición y borrado.
- `author`: gestión de autores con listado paginado, listado completo, alta, edición y borrado.
- `game`: gestión del catálogo de juegos con filtrado por título y categoría, alta y edición.
- `customer`: gestión de clientes con listado completo, alta, edición, borrado y control de nombres duplicados.
- `loan`: gestión de préstamos con listado paginado, filtros por juego, cliente y fecha activa, alta, edición y borrado.
- `common`: utilidades compartidas para paginación y criterios de búsqueda.
- `config`: configuración de ModelMapper.

Los datos iniciales de prueba se cargan automáticamente al arrancar desde `src/main/resources/data.sql`.

## Validaciones implementadas

- Clientes: el nombre es obligatorio y no se permite guardar un cliente con un nombre que ya exista, ignorando mayúsculas, minúsculas y espacios sobrantes.
- Préstamos: todos los campos son obligatorios, la fecha de fin no puede ser anterior a la de inicio, la duración máxima es de 14 días, un mismo juego no puede estar prestado a dos clientes en el mismo día y un cliente no puede tener más de 2 juegos prestados el mismo día. Todas las reglas se aplican tanto al crear como al editar.

## Cómo ejecutar

Requisitos: Java 17 instalado y variable `JAVA_HOME` configurada.

Arrancar el servidor en el puerto 8080:

```bash
./mvnw spring-boot:run
```

En Windows:

```cmd
.\mvnw.cmd spring-boot:run
```

## Pruebas

Para ejecutar las pruebas unitarias:

```cmd
.\mvnw.cmd test
```

Para ejecutar todas las pruebas unitarias y de integración:

```cmd
.\mvnw.cmd test -Dtest="*Test,*Tests,*IT"
```

## Enlaces locales

Con el servidor arrancado:

- API base: `http://localhost:8080`
- Documentación Swagger: `http://localhost:8080/swagger-ui/index.html`
- Consola H2: `http://localhost:8080/h2-console`
