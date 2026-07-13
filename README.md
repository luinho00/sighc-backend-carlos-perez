# SIGHC - Sistema Integral de Gestión Hotelera y Comercial

Backend de la Tarea T02.03, desarrollado por Carlos Pérez (`cperez@ups.edu.ec`).
Implementa los requisitos y el diseño definidos en las tareas T02.01 y T02.02.

## Stack técnico

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database en memoria
- Springdoc OpenAPI 2.2.0
- Maven

## Arquitectura

El proyecto utiliza MVC por capas:

`model -> repository -> service -> service/impl -> controller`

## Funcionalidades implementadas

### Módulo hotelero

- CRUD de habitaciones y huéspedes.
- Consulta de disponibilidad por rango de fechas.
- Creación de reservas sin solapamientos.
- Estados de reserva: pre-reserva, confirmada, en estancia, check-out y cancelada.
- Actualización automática del estado de la habitación.
- Cálculo del valor de la estancia por noches.
- Emisión de facturas asociadas a una reserva.

### Módulo minimercado

- CRUD de categorías, proveedores y productos.
- Inventario con stock actual, stock mínimo y alertas de reposición.
- Búsqueda por código de barras.
- Registro de ventas con múltiples medios de pago.
- Cálculo automático de subtotales y total.
- Descuento y reintegro automático de inventario.
- Apertura, arqueo ciego y cierre de caja por usuario.

## API REST

| Recurso | Ruta base |
| --- | --- |
| Habitaciones | `/api/v1/habitaciones` |
| Huéspedes | `/api/v1/huespedes` |
| Reservas | `/api/v1/reservas` |
| Facturación hotelera | `/api/v1/facturas-hotel` |
| Categorías | `/api/v1/categorias` |
| Proveedores | `/api/v1/proveedores` |
| Productos | `/api/v1/productos` |
| Ventas | `/api/v1/ventas` |
| Detalles de venta | `/api/v1/detalles-venta` |
| Cajas | `/api/v1/cajas` |

Todas las rutas y operaciones están descritas en Swagger.

## Ejecución

Con JDK 17 instalado y la variable `JAVA_HOME` configurada, abrir la carpeta del
proyecto en Visual Studio Code y ejecutar:

```bash
./mvnw.cmd spring-boot:run
```

La aplicación queda disponible en `http://localhost:8080`.

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Consola H2: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:sighcdb`
- Usuario H2: `sa`
- Contraseña H2: vacía

## Pruebas

```bash
./mvnw.cmd test
```

Las pruebas verifican la carga del contexto, la prevención de reservas solapadas y
el registro de ventas con cálculo de totales y actualización de inventario.

## Seguimiento de tareas

Todas las tareas de análisis, implementación, documentación y pruebas están
asignadas al único desarrollador del proyecto: Carlos Pérez.
