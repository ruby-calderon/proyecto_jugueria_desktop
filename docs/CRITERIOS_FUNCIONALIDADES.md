# Juguería Sabor Tropical — Especificación de Criterios y Funcionalidades

Documento de características funcionales del sistema. Describe las clases del
negocio y las reglas de cada módulo (Mantenimiento, Registro, Consulta,
Reporte), tal como están implementadas en el proyecto.

---

## 1. Clases del Negocio

### Clase Cliente

| Atributo | Tipo | Observación |
|----------|------|-------------|
| codCliente | int | correlativo (300001); el 300000 es el Cliente General |
| nombres | String | |
| apellidos | String | |
| dni | String | no debe repetirse |
| celular | String | |

### Clase Producto

| Atributo | Tipo | Observación |
|----------|------|-------------|
| codProducto | int | código de 4 dígitos, no repetido |
| nombre | String | |
| categoria | String | "jugo", "batido" o "sándwich" |
| precio | double | en soles (S/) |
| stock | int | cantidad disponible |
| stockMinimo | int | umbral de alerta de stock bajo |

### Clase Pedido

| Atributo | Tipo | Observación |
|----------|------|-------------|
| numPedido | int | correlativo (100001) |
| codCliente | int | referencia al Cliente |
| items | ArrayList\<ItemPedido\> | detalle del pedido |
| total | double | suma de los subtotales |
| fecha | String | "dd/MM/yyyy" |
| hora | String | "HH:mm:ss" |
| estado | int | 0 = pendiente, 1 = entregado, 2 = cancelado |

### Clase ItemPedido

| Atributo | Tipo | Observación |
|----------|------|-------------|
| codProducto | int | referencia al Producto |
| cantidad | int | unidades pedidas |
| subtotal | double | precio × cantidad |

### Clase Cancelacion

| Atributo | Tipo | Observación |
|----------|------|-------------|
| numCancelacion | int | correlativo (200001) |
| numPedido | int | pedido que se cancela |
| motivo | String | razón de la cancelación |
| fecha | String | "dd/MM/yyyy" |
| hora | String | "HH:mm:ss" |

---

## 2. Menú Principal del Sistema

El menú principal tendrá las siguientes opciones:

- **a) Mantenimiento** — Clientes, Productos
- **b) Registro** — Pedidos, Cancelaciones
- **c) Consulta** — Consulta general
- **d) Reporte** — Reportes de gestión

> Al iniciar, el sistema carga todos los datos desde los archivos de texto y
> verifica que exista el **Cliente General** (código 300000).

---

## 3. MANTENIMIENTO

### ⇨ Cliente

**Adicionar**

- Genere código correlativo (a partir de 300001).
- Ingrese nombres, apellidos, dni y celular.
- El dni no debe repetirse.
- Ningún campo puede quedar vacío.

**Consultar, Modificar, Eliminar**

- Visualice todos los clientes con sus datos completos en la tabla.
- Al seleccionar una fila, los datos se cargan al formulario para editar.
- Puede modificar los datos en cualquier momento (el código es correlativo, no
  editable).
- El Cliente General (300000) no se puede modificar ni eliminar.
- Puede eliminar a un cliente sólo cuando **no tenga un pedido pendiente**.
- La eliminación es física y se efectuará previa confirmación.
- Grabar los cambios en archivo.

### ⇨ Producto

**Adicionar**

- Ingrese código de cuatro dígitos evitando repetidos.
- Ingrese nombre, categoría, precio, stock y stock mínimo.
- Los valores numéricos no pueden ser negativos.

**Consultar, Modificar, Eliminar**

- Visualice todos los productos con sus datos completos en la tabla.
- Al seleccionar una fila, los datos se cargan al formulario para editar.
- Puede modificar los datos en cualquier momento menos el código.
- Un producto puede eliminarse sólo cuando **no esté en un pedido activo**
  (pendiente o entregado).
- Avisa cuando el stock está por debajo del stock mínimo.
- La eliminación es física y se efectuará previa confirmación.
- Grabar los cambios en archivo.

---

## 4. REGISTRO

### ⇨ Pedido

**Adicionar**

- Genere número correlativo (a partir de 100001).
- Tome la fecha y hora del sistema.
- Seleccione el cliente; un cliente no puede tener **dos pedidos pendientes** a
  la vez (el Cliente General siempre está disponible).
- Agregue uno o más productos indicando la cantidad.
- Sólo se ofrecen productos con stock disponible.
- Si se agrega un producto ya incluido, se **acumula** en una sola línea.
- No se puede pedir más cantidad que el stock disponible.
- El total se calcula automáticamente sumando los subtotales.
- Al registrar, se **descuenta el stock** de cada producto y se fija el estado
  del pedido en 0 (pendiente).

**Consultar / Entregar**

- Visualice todos los pedidos con sus datos completos en la tabla.
- Puede marcar un pedido como **Entregado** (estado 1) sólo si está pendiente.
- Grabar los cambios en archivo.

### ⇨ Cancelación

**Adicionar**

- Genere número correlativo (a partir de 200001).
- Tome la fecha y hora del sistema.
- Busque el pedido por su número; sólo se cancelan pedidos **pendientes**
  (estado 0).
- Ingrese el motivo (obligatorio).
- Al registrar, se **devuelve el stock** de los productos del pedido y el
  pedido pasa a estado 2 (cancelado).

**Consultar, Eliminar**

- Visualice todas las cancelaciones con sus datos completos en la tabla.
- Puede eliminar una cancelación, lo que **reactiva el pedido** (vuelve a
  estado 0) y descuenta de nuevo el stock, siempre que haya stock suficiente.
- La eliminación es física y se efectuará previa confirmación.
- Grabar los cambios en archivo.

---

## 5. CONSULTA

El módulo de consulta permite buscar y visualizar información detallada,
organizada en cuatro pestañas:

- **Por Cliente** — Busca un cliente por código; muestra sus datos y su pedido
  pendiente (si lo tiene). Doble clic sobre la lista para consultar.
- **Por Producto** — Busca un producto por código; muestra sus datos y una
  alerta si el stock está agotado o bajo el mínimo.
- **Por Pedido** — Busca un pedido por número; muestra cabecera (cliente,
  fecha, total, estado) y el detalle de items.
- **Por Cancelación** — Busca una cancelación por número; muestra el motivo y
  los datos del pedido cancelado.

> En cada pestaña se lista la totalidad de registros y un **doble clic**
> consulta el elemento seleccionado.

---

## 6. REPORTE

El módulo de reportes genera, bajo demanda, cuatro informes de gestión:

| Reporte | Contenido | Criterio |
|---------|-----------|----------|
| Clientes sin pedido | Clientes sin pedido pendiente | excluye al Cliente General |
| Clientes con pedido activo | Clientes con pedido en estado pendiente | estado del pedido = 0 |
| Productos stock bajo | Productos cuyo stock ≤ stock mínimo | alerta de reabastecimiento |
| Ventas del día | Pedidos entregados en la fecha actual | estado = 1 y fecha = hoy; muestra total recaudado |

---

## 7. Persistencia (Archivos de Texto)

Toda la información se guarda en archivos de texto plano con campos separados
por punto y coma (`;`). Cada arreglo administra su propio archivo:

| Archivo | Contenido |
|---------|-----------|
| clientes.txt | cabecera de clientes |
| productos.txt | cabecera de productos |
| pedidos.txt | cabecera de pedidos |
| items_pedido.txt | detalle (items) de cada pedido |
| cancelaciones.txt | cabecera de cancelaciones |

- Los datos se **cargan** al iniciar el sistema.
- Cada operación de adicionar / modificar / eliminar **graba** el archivo
  correspondiente al instante.

---

## 8. Reglas Transversales del Sistema

- **Códigos correlativos** automáticos en Cliente, Pedido y Cancelación.
- **Validaciones de entrada:** campos obligatorios, valores numéricos, no
  negativos, formato de código de producto (4 dígitos).
- **Integridad referencial:** no se elimina un cliente con pedido pendiente, ni
  un producto presente en un pedido activo.
- **Control de inventario:** el stock se descuenta al pedir y se repone al
  cancelar.
- **Estados de control:** Pedido (0/1/2) gobierna qué operaciones son válidas.
- **Eliminación física previa confirmación** en todas las bajas.