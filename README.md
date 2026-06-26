<div align="center">

# 🥤 Sistema de Gestión de Juguería

**Aplicación de escritorio para administrar una juguería** — clientes, productos, pedidos y cancelaciones.

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-blue)
![Persistencia](https://img.shields.io/badge/Datos-archivos%20.txt-green)
![Sin dependencias](https://img.shields.io/badge/Dependencias-ninguna-success)
![Plataforma](https://img.shields.io/badge/SO-Windows%20%7C%20macOS%20%7C%20Linux-lightgrey)

</div>

---

## 📑 Tabla de contenidos

- [¿Qué hace?](#-qué-hace)
- [Funcionalidades](#-funcionalidades)
- [Modelo de datos](#-modelo-de-datos)
- [Arquitectura](#-arquitectura)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Requisitos](#-requisitos)
- [Cómo ejecutar](#-cómo-ejecutar)
- [Persistencia](#-persistencia)
- [Autores](#-autores)

---

## 💡 ¿Qué hace?

Permite a una juguería llevar el control diario de su negocio desde una sola aplicación de escritorio: registrar a sus **clientes**, mantener el **catálogo de productos** con su stock, tomar **pedidos** con varios ítems y registrar **cancelaciones**. Todo se guarda en archivos de texto plano — **sin base de datos ni librerías externas**, así que clonas y corres en cualquier máquina.

---

## ✨ Funcionalidades

| Módulo | Descripción |
|--------|-------------|
| 👤 **Mantenimiento de Clientes** | Registrar, editar y eliminar clientes (nombres, apellidos, DNI, celular). |
| 🧃 **Mantenimiento de Productos** | Gestionar catálogo: precio, categoría, stock y stock mínimo. |
| 🧾 **Registro de Pedidos** | Crear pedidos con múltiples ítems y cálculo automático del total. |
| ❌ **Registro de Cancelaciones** | Anular pedidos indicando motivo, fecha y hora. |
| 🔎 **Consulta General** | Visualizar toda la información registrada. |
| 📊 **Reportes** | Generar reportes del sistema. |
| ℹ️ **Acerca de** | Información de la aplicación y autores. |

---

## 🗂️ Modelo de datos

Las entidades del negocio (`src/clases/`):

```
┌─────────────────┐         ┌─────────────────┐
│     Cliente     │         │    Producto     │
├─────────────────┤         ├─────────────────┤
│ codCliente      │         │ codProducto     │
│ nombres         │         │ nombre          │
│ apellidos       │         │ categoria       │
│ dni             │         │ precio          │
│ celular         │         │ stock           │
└────────┬────────┘         │ stockMinimo     │
         │                  └────────┬────────┘
         │ 1                         │
         │                           │ referenciado por
         │ N                         ▼
┌────────┴────────┐         ┌─────────────────┐
│     Pedido      │  1   N  │   ItemPedido    │
├─────────────────┤◄───────►├─────────────────┤
│ numPedido       │         │ codProducto     │
│ codCliente      │         │ cantidad        │
│ items: List<>   │         │ subtotal        │
│ total           │         └─────────────────┘
│ fecha / hora    │
│ estado          │
└────────┬────────┘
         │ puede ser cancelado
         ▼
┌─────────────────┐
│  Cancelacion    │
├─────────────────┤
│ numCancelacion  │
│ numPedido       │
│ motivo          │
│ fecha / hora    │
└─────────────────┘
```

- Un **Cliente** puede tener muchos **Pedidos**.
- Un **Pedido** contiene varios **ItemPedido** (cada uno apunta a un **Producto**).
- Un **Pedido** puede generar una **Cancelación**.

---

## 🏛️ Arquitectura

Organización por capas según responsabilidad:

```
   ┌──────────────────────────────────────────┐
   │  gui/        Ventanas Swing (interfaz)    │  ← lo que ve el usuario
   └────────────────────┬─────────────────────┘
                        │ usa
   ┌────────────────────▼─────────────────────┐
   │  arreglos/   Colecciones + persistencia   │  ← lógica: agregar, buscar, leer/grabar
   └────────────────────┬─────────────────────┘
                        │ contiene
   ┌────────────────────▼─────────────────────┐
   │  clases/     Entidades del negocio        │  ← los datos puros
   └────────────────────┬─────────────────────┘
                        │ se guardan en
   ┌────────────────────▼─────────────────────┐
   │  archivos/   Datos en .txt                │  ← persistencia
   └──────────────────────────────────────────┘
```

> 🔑 La clase principal es [MenuPrincipal](src/gui/MenuPrincipal.java). Mantiene las **colecciones globales** (`clientes`, `productos`, `pedidos`, `cancelaciones`) que comparten todas las ventanas como `static`.

---

## 📁 Estructura del proyecto

```
proyecto_jugueria/
├── src/
│   ├── gui/                      # 🖼️ Ventanas Swing
│   │   ├── MenuPrincipal.java    #    → Clase principal (main)
│   │   ├── MantenimientoClientes.java
│   │   ├── MantenimientoProductos.java
│   │   ├── RegistroPedidos.java
│   │   ├── RegistroCancelacion.java
│   │   ├── ConsultaGeneral.java
│   │   ├── Reporte.java
│   │   └── AcercaDe.java
│   ├── clases/                   # 📦 Entidades del negocio
│   │   ├── Cliente.java
│   │   ├── Producto.java
│   │   ├── Pedido.java
│   │   ├── ItemPedido.java
│   │   └── Cancelacion.java
│   ├── arreglos/                 # 🔧 Colecciones + persistencia
│   │   ├── ArregloClientes.java
│   │   ├── ArregloProductos.java
│   │   ├── ArregloPedidos.java
│   │   └── ArregloCancelaciones.java
│   ├── archivos/                 # 💾 Datos persistidos (.txt)
│   └── imagenes/                 # 🎨 Recursos gráficos
└── README.md
```

---

## ⚙️ Requisitos

- **JDK 21** o superior (configurado con `JavaSE-21`).
- ❎ Sin librerías externas ni gestor de dependencias. Solo el JDK.

---

## ▶️ Cómo ejecutar

Proyecto **portable**: se clona y corre en cualquier IDE (VS Code, Eclipse, IntelliJ, NetBeans) o desde la terminal, en cualquier sistema operativo.

### Opción A — Terminal

Desde la raíz del proyecto:

```bash
# 1. Compilar
javac -d bin -encoding UTF-8 $(find src -name "*.java")

# 2. Copiar recursos (imágenes y datos) a la salida
cp -r src/imagenes bin/imagenes
cp -r src/archivos bin/archivos

# 3. Ejecutar
java -cp bin gui.MenuPrincipal
```

> 🪟 En Windows (PowerShell) usa el IDE, o reemplaza `$(find src -name "*.java")` por la lista de archivos.

### Opción B — IDE

1. Abrir/importar la carpeta `proyecto_jugueria` como proyecto Java.
2. Marcar `src` como carpeta de código fuente (*source folder*).
3. Ejecutar la clase `gui.MenuPrincipal`.

---

## 💾 Persistencia

Los datos se leen y escriben en archivos de texto dentro de `src/archivos/`:

| Archivo | Contenido |
|---------|-----------|
| `clientes.txt` | Clientes registrados |
| `productos.txt` | Catálogo de productos |
| `pedidos.txt` | Pedidos |
| `items_pedido.txt` | Ítems de cada pedido |
| `cancelaciones.txt` | Pedidos cancelados |

---

## 👥 Autores

**Ruby Damaris Fenco Calderón** — Proyecto Final.

<div align="center">
<sub>Hecho con ☕ Java + Swing</sub>
</div>
