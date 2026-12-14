# API de concesionarios

Autor: Alberto Heredero Alhaja · 2.º DAW · DWES · Proyecto 1

## Tema

La API gestiona concesionarios y los coches que tienen en catálogo. Cada coche guarda el ID de su concesionario. Los datos se guardan en memoria: si reinicias, se vuelven a cargar cinco concesionarios y ocho coches de ejemplo.

## Cómo arrancarla

Requisito: JDK 25. Maven lo instala el wrapper si todavía no lo tienes.

En Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

En Linux o macOS: `./mvnw spring-boot:run`. La API queda en http://localhost:8080.

## Endpoints

| Método | Ruta | Qué hace | Respuestas |
|---|---|---|---|
| GET | /api/v1/dealerships | Lista concesionarios | 200 |
| GET | /api/v1/dealerships/{id} | Consulta un concesionario | 200, 404 |
| POST | /api/v1/dealerships | Crea un concesionario | 201 + Location, 409 |
| PUT | /api/v1/dealerships/{id} | Reemplaza los datos de un concesionario | 200, 404, 409 |
| DELETE | /api/v1/dealerships/{id} | Borra un concesionario vacío | 204, 404, 409 |
| GET | /api/v1/dealerships/{id}/cars | Lista los coches de un concesionario | 200, 404 |
| GET | /api/v1/cars?fuelType=ELECTRIC | Lista coches; el filtro es opcional | 200 |
| GET | /api/v1/cars/{id} | Consulta un coche | 200, 404 |
| POST | /api/v1/cars | Crea un coche asociado a un concesionario | 201 + Location, 400, 404 |
| DELETE | /api/v1/cars/{id} | Borra un coche | 204, 404 |

## Reglas de negocio

- **409** si el nombre del concesionario se repite, ignorando mayúsculas y espacios de los extremos. En un PUT puede conservar su nombre. También hay **409** si se intenta borrar un concesionario que aún tiene coches.
- **400** si el precio del coche no es mayor que cero. También se rechazan los datos básicos vacíos indicados por el servicio.
- **404** si no existe el recurso consultado, modificado o borrado, o el concesionario de un coche nuevo.

## Ampliaciones hechas

Ninguna. La versión cubre los 10 endpoints obligatorios, sin base de datos ni dependencias extra.

## Mapa del proyecto para la defensa

En VS Code, usa **Ctrl+P** y escribe el nombre del archivo. Todos los paquetes Java están bajo `src/main/java/com/joyfe/dealershipapi/`.

- **Arranque y datos iniciales:** `DealershipApiApplication.java` y `DataLoader.java`.
- **Rutas y respuestas:** `controller/CarController.java` y `controller/DealershipController.java`.
- **Reglas:** `service/CarService.java` comprueba el precio y el concesionario. `service/DealershipService.java` comprueba el nombre y el borrado.
- **Datos:** `model/` guarda los modelos, `dto/` define qué entra y sale y `mapper/` convierte entre ambos.
- **Memoria e IDs:** `repository/`, especialmente `InMemoryCarRepository` e `InMemoryDealershipRepository`.
- **Errores HTTP:** `exception/` contiene las clases para los errores 400, 404 y 409.
- **Pruebas:** `bruno/` contiene las 24 peticiones. Para explicar un alta, sigue `CarController.create`, `CarService.create` y después el mapper y el repositorio.
