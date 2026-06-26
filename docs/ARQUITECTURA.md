# Arquitectura del Proyecto — Sistema Juguería

Este documento captura la **esencia** y la **forma de organizar y construir** el proyecto:
las convenciones, los patrones y la manera de pensar que se repite en todo el código.
Sirve como guía para que cualquier funcionalidad nueva se sienta parte del mismo proyecto.

---

## 1. La idea en una frase

Aplicación de escritorio en **Java Swing** para gestionar una juguería
(clientes, productos, pedidos y cancelaciones), con persistencia en **archivos de texto plano**.

Todo gira en torno a una regla simple:

> Una **entidad** del negocio = una **clase modelo** + un **arreglo administrador** + un **archivo `.txt`** + una **ventana GUI**.

Si entiendes una entidad (p. ej. `Cliente`), entiendes todas.

---

## 2. Las tres capas (cómo se ven las cosas)

```
src/
├── clases/     →  MODELO    (qué es cada cosa)
├── arreglos/   →  ALMACÉN   (cómo se guardan y buscan)
├── gui/        →  VISTA     (cómo se ven y se operan)
├── archivos/   →  DATOS     (.txt persistentes, separados por ';')
└── imagenes/   →  recursos visuales
```

| Capa | Paquete | Responsabilidad | Ejemplo |
|------|---------|-----------------|---------|
| Modelo | `clases` | Representar una entidad: atributos privados, getters/setters, `toString()` | `Cliente`, `Producto`, `Pedido`, `ItemPedido`, `Cancelacion` |
| Almacén | `arreglos` | Guardar la colección en memoria, buscar, dar código correlativo, leer/escribir el `.txt` | `ArregloClientes`, `ArregloProductos`, ... |
| Vista | `gui` | Mostrar y operar mediante Swing; orquestar el flujo | `MenuPrincipal`, `MantenimientoClientes`, ... |

La dependencia siempre va en una sola dirección:

```
gui  →  arreglos  →  clases
```

El modelo (`clases`) no sabe nada del almacén ni de la GUI. El almacén no sabe nada de la GUI.

---

## 3. Patrón de la capa MODELO (`clases/`)

Cada clase de negocio es un **POJO** plano y predecible:

1. Atributos `private`.
2. Constructor vacío + constructor completo.
3. Getters y setters para cada atributo.
4. `@Override toString()` con formato `"Clase [campo=valor, ...]"`.

Sin lógica de negocio compleja, sin acceso a archivos. Solo datos.

---

## 4. Patrón de la capa ALMACÉN (`arreglos/`)

Cada `ArregloXxx` envuelve **un único** `ArrayList<Xxx>` privado y expone siempre el mismo juego de operaciones:

**Básicas**
- `adicionar(x)` — agregar
- `tamaño()` — cantidad (nótese: con `ñ`, en español)
- `obtener(i)` — por índice
- `buscar(codigo)` — por código; retorna `null` si no existe
- `eliminar(x)` — quitar

**Complementarias**
- `codigoCorrelativo()` — siguiente código autoincremental, calculado del último elemento
- búsquedas extra del dominio (p. ej. `buscarPorDni`)
- reglas de inicialización (p. ej. `verificarClienteGeneral` deja el Cliente General en la posición 0)

**Persistencia** (siempre en pareja)
- `grabarXxx()` — recorre la lista y escribe cada objeto como una línea con campos separados por `;`
- `cargarXxx()` — lee línea por línea, hace `split(";")`, reconstruye el objeto y lo `adicionar`

Convenciones de persistencia:
- Separador de campos: **`;`**
- Ruta relativa fija: **`src/archivos/<entidad>.txt`**
- Lectura con `BufferedReader`/`FileReader`, escritura con `PrintWriter`/`FileWriter`
- `try/catch` envolviendo todo (las excepciones se silencian)

---

## 5. Patrón de la capa VISTA (`gui/`)

- `MenuPrincipal` es el **centro**: `extends JFrame`, abre las demás ventanas y mantiene los almacenes.
- Los almacenes son **estado global compartido** vía campos `public static final` en `MenuPrincipal`:

  ```java
  public static final ArregloClientes clientes = new ArregloClientes();
  public static final ArregloProductos productos = new ArregloProductos();
  public static final ArregloPedidos pedidos = new ArregloPedidos();
  public static final ArregloCancelaciones cancelaciones = new ArregloCancelaciones();
  ```

  Toda ventana accede a los datos a través de `MenuPrincipal.clientes`, etc.

- Al arrancar, `cargarDatos()` llama a cada `cargarXxx()` una sola vez.
- Cada ventana de mantenimiento/registro **graba** tras modificar, para mantener el `.txt` sincronizado.
- Las ventanas se lanzan con `new XxxVentana()` desde los manejadores de menú.

---

## 6. Flujo de vida de los datos

```
Inicio app
   └─ MenuPrincipal.main()
         └─ cargarDatos()  →  cada ArregloXxx.cargarXxx()  ←  lee src/archivos/*.txt
                                       ↓
                            ArrayList en memoria (estado vivo)
                                       ↓
   Usuario opera en una ventana GUI  →  adicionar / eliminar / modificar
                                       ↓
                            ArregloXxx.grabarXxx()  →  escribe src/archivos/*.txt
```

Memoria = fuente de verdad durante la ejecución. Archivo `.txt` = persistencia entre ejecuciones.

---

## 7. Convenciones de estilo

- **Idioma**: todo en español — nombres de clases, métodos (`tamaño`, `adicionar`, `grabar`), comentarios.
- **Nombres de paquetes**: en plural por capa (`clases`, `arreglos`, `gui`).
- **Códigos de entidad**: enteros correlativos con base por entidad (p. ej. clientes desde `300001`; el `300000` está reservado para "Cliente General").
- **Comentarios**: breves, en español, describiendo el "qué" de cada bloque.
- Indentación con tabulaciones (como en los archivos existentes).

---

## 8. Cómo agregar una entidad nueva (receta)

Para mantener la consistencia, una entidad nueva `Foo` requiere:

1. `src/clases/Foo.java` — POJO (atributos, constructores, getters/setters, `toString`).
2. `src/arreglos/ArregloFoos.java` — `ArrayList<Foo>` + operaciones básicas + `codigoCorrelativo` + `grabarFoos`/`cargarFoos`.
3. `src/archivos/foos.txt` — archivo de datos (puede empezar vacío).
4. En `MenuPrincipal`: campo `public static final ArregloFoos foos`, llamada en `cargarDatos()`, ítem de menú y ventana GUI asociada.

Sigue el mismo molde de las entidades existentes y encajará sin fricción.
