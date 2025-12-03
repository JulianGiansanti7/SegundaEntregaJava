## Proyecto Final – Julian Giansanti (Java + Spring Boot)

Este proyecto implementa un sistema de administración de ventas para un comercio, permitiendo gestionar **Clientes, Productos, Categorías y Comprobantes** (ventas con reglas de negocio reales).

Incluye:

- Validación de stock  
- Precios históricos  
- API externa para obtener fecha  
- Relaciones entre entidades  
- CRUD completo  
- Documentación por Swagger/OpenAPI  

---

## 🚀 Tecnologías Utilizadas

- Java 21
- Spring Boot 3
- Spring Data JPA (Hibernate)
- MySQL
- Lombok
- Springdoc OpenAPI 3 (Swagger UI)
- Maven

---

## 📘 Documentación Swagger

Una vez levantado el servidor, acceder a:

👉 http://localhost:8080/swagger-ui.html
o
👉 http://localhost:8080/swagger-ui/index.html

Allí se pueden probar todos los endpoints documentados.

---

## 🧾 Endpoints Principales

👤 Clientes
| Método | Endpoint                | Descripción             |
| ------ | ----------------------- | ----------------------- |
| GET    | `/api/clientes`         | Listar clientes         |
| GET    | `/api/clientes/{id}`    | Obtener cliente         |
| POST   | `/api/clientes/create`  | Crear cliente           |
| PUT    | `/api/clientes/{id}`    | Actualizar cliente      |
| DELETE | `/api/clientes/{id}`    | Eliminar cliente        |
| POST   | `/api/clientes/comprar` | Registrar compra simple |

📦 Productos
| Método | Endpoint                           | Descripción         |
| ------ | ---------------------------------- | ------------------- |
| GET    | `/api/productos`                   | Listar productos    |
| GET    | `/api/productos/{id}`              | Obtener producto    |
| POST   | `/api/productos/create`            | Crear producto      |
| PUT    | `/api/productos/{id}`              | Actualizar producto |
| DELETE | `/api/productos/{id}`              | Eliminar producto   |
| POST   | `/api/productos/asignar-categoria` | Asignar categoría   |

🏷️ Categorías
| Método | Endpoint                | Descripción          |
| ------ | ----------------------- | -------------------- |
| GET    | `/api/categoria`        | Listar categorías    |
| GET    | `/api/categoria/{id}`   | Obtener categoría    |
| POST   | `/api/categoria/create` | Crear categoría      |
| PUT    | `/api/categoria/{id}`   | Actualizar categoría |
| DELETE | `/api/categoria/{id}`   | Eliminar categoría   |

🧾 Comprobantes (Ventas con validaciones + API externa)
Endpoint principal:
POST (puerto)/api/comprobantes/create

Ejemplo de Request
{
  "cliente": { "clienteid": 1 },
  "lineas": [
    {
      "cantidad": 2,
      "producto": { "productoid": 5 }
    },
    {
      "cantidad": 1,
      "producto": { "productoid": 1 }
    }
 ]
}

--- 

## Lógica aplicada en la creación del comprobante

- Verificación de existencia del cliente.
- Verificación de existencia de productos.
- Validación de stock suficiente.
- Guardado de precio histórico.
- Cálculo de cantidadTotal y precioTotal.
- Descuento automático del stock.
- Obtención de fecha desde API externa (WorldClock).
- Manejo de errores y retorno de lista de errores si corresponde.

## 🧪 Casos de Prueba Recomendados

1. Crear un cliente
2. Crear una categoría
3. Crear varios productos con stock
4. Asignar categoría a un producto
5. Crear un comprobante válido
6. Intentar crear comprobante con stock insuficiente
7. Intentar venta con producto inexistente
8. Intentar venta con cliente inexistente
9. Cambiar precio de producto y verificar precios históricos

## Julian Giansanti










