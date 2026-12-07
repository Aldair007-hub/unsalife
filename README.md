# UnsaLife - Gestor integral de vida universitaria

**Versión 4: base de datos relacional MySQL (Java Swing + JDBC).**

Aplicación de escritorio en Java para controlar gastos, administrar metas académicas con sus tareas, registrar actividades y consultar reportes mensuales. Todo se maneja con ventanas, botones y listas desplegables.

En esta versión los datos **se guardan en MySQL** en lugar de archivos: al volver a ingresar con el mismo correo se recuperan presupuestos, gastos, metas, tareas, actividades y reportes. El historial de acciones también está en la base de datos, y los reportes se pueden exportar a texto. Las ventanas se rediseñaron con **los formularios a la izquierda y las tablas a su costado**.

**Equipo three-team (EPIS - UNSA, Desarrollo de Software Orientado a Objetos):**

| N.º | Integrante |
| :--- | :--- |
| 1 | Piero Andree Zamora Aquino (líder) |
| 2 | Ronald David Jala Paricanaza |
| 3 | Kevin Aldair Solis Florez |

---

## 1. Instalación y ejecución

### 1.1 Requisitos

| Requisito | Versión | Para qué sirve |
| :--- | :--- | :--- |
| JDK (Java) | 8 o superior | Compilar y ejecutar |
| MySQL Server | **8.0.16 o superior** | Base de datos (desde esa versión cumple los `CHECK` del script) |
| MySQL Connector/J (`mysql-connector-j-8.x.x.jar`) | 8.x | Driver JDBC. Descarga: <https://dev.mysql.com/downloads/connector/j/> |
| MySQL Workbench (opcional) | Cualquiera | Ejecutar el script y revisar las tablas |

### 1.2 Pasos (una sola vez por computadora)

**Paso 1. Crear la base de datos.** Ejecuta `unsalife.sql` completo:

- Consola: `mysql -u root -p < unsalife.sql`
- Workbench: abre el archivo y ejecútalo **completo** (rayo sin cursor o `Ctrl+Shift+Enter`). Con `Ctrl+Enter` solo se ejecuta una sentencia.

El script solo crea y usa la base `unsalife`; no afecta a tus otras bases. Comprueba con `SHOW TABLES;` que aparezcan las **10 tablas**: `actividad`, `contador`, `estudiante`, `gasto`, `historial`, `meta_academica`, `presupuesto`, `reporte_categoria`, `reporte_mensual` y `tarea`. Para empezar de cero, quita los comentarios (`--`) del bloque `DROP TABLE` al inicio del script y vuelve a ejecutarlo (solo borra tablas de `unsalife`).

**Paso 2. Agregar el driver.** Guarda el `.jar` en una carpeta `lib/` del proyecto (el `.gitignore` la excluye).

**Paso 3. Poner tu usuario y clave.** En `BaseDatos.java` cambia estas líneas por los datos de tu MySQL (cada integrante usa los suyos; **no subas tu clave al repositorio**):

```java
private String url = "jdbc:mysql://localhost:3306/unsalife?useSSL=false&allowPublicKeyRetrieval=true";
private String usuario = "root";
private String clave = "";
```

**Paso 4. Compilar y ejecutar** desde la carpeta del proyecto:

```
javac -encoding UTF-8 *.java
java -cp .;lib/mysql-connector-j-8.x.x.jar Main
```

En Linux o Mac el separador del classpath es `:` en lugar de `;`. En un IDE, agrega el `.jar` como librería (NetBeans: *Libraries > Add JAR/Folder*; IntelliJ: *Project Structure > Libraries*; Eclipse: *Build Path > Add External JARs*). El driver solo se necesita al ejecutar, porque se carga con `Class.forName`.

### 1.3 Si algo falla

El programa muestra el error de MySQL en una ventana. Los casos más comunes:

| Mensaje o síntoma | Causa probable | Qué hacer |
| :--- | :--- | :--- |
| `No se encontró el driver de MySQL` | El `.jar` no está en el classpath | Revisa `java -cp ...` o la librería del IDE |
| `Access denied for user` | Usuario o clave incorrectos | Corrígelos en `BaseDatos.java` |
| `Communications link failure` / `Connection refused` | MySQL apagado o en otro puerto | Enciende el servicio y revisa el puerto (3306) |
| `Unknown database 'unsalife'` | No se ejecutó el script | Ejecuta `unsalife.sql` (paso 1) |
| `Table '...' doesn't exist` | El script se ejecutó a medias | Ejecútalo completo (con `DROP TABLE` activado si hace falta) |
| Se aceptan montos negativos o meses inválidos directo en SQL | MySQL anterior a 8.0.16 no cumple los `CHECK` | Actualiza MySQL |

---

## 2. Cómo usar el programa

### 2.1 Reglas generales

- Todo se maneja con **mouse y teclado**. Cada módulo tiene su ventana y se cierra con **Volver**. Los formularios (numerados 1, 2, 3...) están a la izquierda y las tablas a la derecha. Los avisos y errores salen en ventanas emergentes.
- **Guardado automático en MySQL** tras cada operación (crear, registrar, completar, generar). No hay botón "Guardar". Si un guardado falla (por ejemplo, MySQL se apagó), se muestra el error, se indica en rojo en el menú principal y el programa **no se cierra**.
- **Códigos automáticos** que continúan donde quedaron, porque el último número de cada prefijo se guarda en la tabla `contador`:

  | Elemento | Código |
  | :--- | :--- |
  | Estudiante | `EST-1` |
  | Presupuesto | `PRE-1` |
  | Gasto | `GAS-1` |
  | Meta | `META-1` |
  | Tarea | `TAR-1` |
  | Actividad | `ACT-1` |

  Son **compartidos por todos los estudiantes** de la misma base de datos: si ya hay otras cuentas, el primer gasto de una cuenta nueva puede ser `GAS-5`.

- **Fechas** en listas desplegables (día, mes y año; el año va de 3 años antes a 5 después del actual). Si eliges un día inexistente (31 de febrero) el programa avisa y no guarda. La fecha de hoy se toma de la computadora.
- **Montos** como número, con punto o coma (`25.50` o `25,50`). Si escribes letras, dejas el campo vacío o usas un valor menor o igual a cero, avisa y no se cierra.
- Las tablas no tienen barra de desplazamiento, por eso muestran un número limitado de filas (se indica en cada ventana).
- **Colores:** botones principales azul oscuro, secundarios verde azulado y de salida rojos. Estados: verde (correcto), naranja (aviso) y rojo (alerta).

### 2.2 Ventana de inicio y base de datos

Pide **nombre** y **correo**; se pulsa **Ingresar**. El correo identifica al usuario: **cada correo tiene sus propios datos**. No distingue mayúsculas (`Ana@unsa.edu.pe` = `ana@unsa.edu.pe`).

| Situación | Qué hace el programa |
| :--- | :--- |
| Primera vez con ese correo | Crea la cuenta (registro en `estudiante`) y entra al menú principal. |
| El correo ya existe | Carga sus datos y muestra un resumen de bienvenida (presupuestos, metas, actividades y reportes). Usa el nombre guardado, no el que escribas. |
| No se puede conectar o leer la base | Muestra el error de MySQL con indicaciones y **no entra**. |

Validaciones del inicio: nombre vacío ("Escribe tu nombre."); correo sin `@` o muy corto ("Escribe un correo válido (ej. nombre@unsa.edu.pe)."); correo con `\ / : * ? " < > |` (se rechaza; la regla viene de la v3 porque el correo forma parte del nombre del archivo de reporte).

**Archivos generados:** ya no se crean `.dat` ni archivos de historial. Solo se genera, si lo exportas, `reporte_<correo>_<año>-<mes>.txt` (texto, abrible con cualquier editor).

### 2.3 Menú principal

Muestra tu nombre, la fecha de hoy con tu código, la **base de datos en uso con la hora del último guardado**, un **mensaje de estado con color** y dos tablas:

- **Resumen:** una fila por módulo (presupuesto del mes, metas y tareas, actividades, reportes) con su estado y un indicador.
- **Alertas:** hasta 6 avisos (tareas vencidas y actividades de hoy). Sin avisos, dice "Todo al día".

| Botón | Qué abre |
| :--- | :--- |
| Gastos y presupuestos | Ventana de gastos |
| Metas académicas y tareas | Ventana de metas |
| Actividades | Ventana de actividades |
| Reportes mensuales | Ventana de reportes |
| Historial de acciones | Ventana con el historial |
| Actualizar resumen | Recalcula el resumen con los datos actuales |
| Salir | Cierra el programa |

El estado aparece en verde ("Todo en orden por ahora.") o en rojo ("Atención: ...") si superaste el límite del presupuesto o hay tareas vencidas. El resumen no se actualiza solo: tras trabajar en otra ventana, pulsa **Actualizar resumen**.

**Orden recomendado:** presupuesto, gastos, metas y tareas, actividades, y al final reportes e historial.

### 2.4 Gastos y presupuestos

A la **izquierda** las tres secciones; a la **derecha** el estado del presupuesto y la tabla:

- **1. Crear presupuesto mensual:** mes, año y límite en soles; **Crear presupuesto**. Solo uno por mes.
- **2. Registrar gasto:** fecha, monto, categoría y descripción (opcional); **Registrar gasto**. **Solo se registra si existe el presupuesto del mes de esa fecha**; si no, avisa que debes crearlo. La lista de categorías (Alimentación, Transporte, Ocio, Salud, Materiales, Otros) acepta también una categoría nueva escrita. Se normalizan ("comida" se guarda como "Comida") para que se agrupen bien en el reporte.
- **3. Consultar presupuesto:** **Ver detalle del mes** muestra límite, gastado con porcentaje, saldo y los últimos 12 gastos. **Ver todos** lista hasta 12 presupuestos.
- **Estado con color:** dos líneas sobre la tabla indican si está **dentro del límite** (verde), **sobre el 80 %** (naranja) o **superado** (rojo). Al registrar un gasto también sale un aviso con el saldo restante.

### 2.5 Metas académicas y tareas

A la **izquierda** los tres formularios; a la **derecha** el aviso de tareas y las dos tablas:

- **1. Nueva meta académica:** título, materia y fecha límite; **Crear meta**.
- **2. Nueva tarea asociada:** meta (lista), título, detalle (opcional) y fecha límite; **Agregar tarea**. Requiere al menos una meta. Si vence después de la meta, muestra una nota pero la agrega.
- **3. Completar tarea:** elige una pendiente y **Marcar como completada**. Muestra el nuevo progreso y felicita al cumplir la meta.
- **Mostrar solo tareas pendientes:** casilla que filtra la tabla al instante.
- **Tablas:** metas (código, meta, materia, límite y progreso; últimas 3) y tareas (código, meta, tarea, detalle, límite y estado; hasta 8). Las pendientes con fecha pasada salen como **VENCIDA** y una línea indica cuántas hay (**roja** si hay, **verde** si no).
- El progreso es el porcentaje de tareas completadas. **No se guarda**: es un atributo derivado que se calcula con las tareas.

### 2.6 Actividades

- **1. Nueva actividad:** título, descripción (opcional) y fecha; **Registrar actividad**.
- **2. Gestionar:** elige una pendiente y **Marcar como completada**. Las completadas cuentan en el reporte del mes de su fecha.
- **Mostrar solo actividades pendientes:** casilla que filtra la tabla.
- **Tabla (derecha):** código, actividad, descripción, fecha y estado (hasta 12). Sobre ella, un resumen con total, de hoy, pendientes y completadas.

### 2.7 Reportes mensuales

A la izquierda se elige una opción y se pulsa **Aceptar**:

- **Generar reporte del mes:** mes y año. Muestra total de gastos, metas cumplidas, actividades realizadas, estado del presupuesto y, con la casilla **Incluir desglose por categoría**, una tabla con monto y porcentaje por categoría.
- **Ver reportes ya generados:** lista los reportes guardados (código, período, total, metas cumplidas y actividades realizadas).

Cada reporte generado **queda guardado en la base de datos** (`reporte_mensual` y `reporte_categoria`); si repites el mes, reemplaza al anterior. Los gastos por categoría se obtienen con un `SELECT` con `JOIN`, `SUM` y `GROUP BY`.

**Exportar a .txt:** guarda el último reporte generado en esta ejecución (si no hay ninguno, avisa) como `reporte_<correo>_<año>-<mes>.txt`; al exportar de nuevo, se reemplaza.

### 2.8 Historial de acciones

Muestra las **últimas 15 acciones** (la más reciente arriba) y el total. Cada línea lleva fecha, hora y la acción:

```
06/12/2026 22:10:41 | Gasto GAS-1 registrado: S/ 250.0 en Comida
```

Se guarda en la tabla `historial` y **se acumula** entre ejecuciones. Registra la creación de cuenta, el inicio de sesión, presupuestos, gastos, metas, tareas, actividades, reportes generados y exportados.

### 2.9 Validaciones de entrada

Se revisan antes de guardar y se avisa con una ventana emergente:

| Dato | Regla |
| :--- | :--- |
| Monto y límite | Número mayor que cero (se rechazan letras, vacíos, negativos y cero). |
| Fecha | El día debe existir en ese mes, con años bisiestos. |
| Presupuesto | Solo uno por mes. |
| Gasto | Debe existir el presupuesto del mes elegido; categoría no vacía. |
| Meta | Título y materia obligatorios. |
| Tarea | Requiere una meta y título obligatorio. |
| Actividad | Título obligatorio. |
| Inicio | Nombre obligatorio; correo con `@` y sin `\ / : * ? " < > \|`. |
| Base de datos | Si no se conecta o guarda, avisa con el error de MySQL y no se cierra. |
| Textos largos | Se recortan al largo de su columna (100 caracteres títulos, 255 descripciones). |

Además, la base valida con `CHECK`, `UNIQUE` y claves foráneas: montos mayores que cero, mes de 1 a 12, año de 2000 a 2100, correo único y un presupuesto por estudiante y mes.

---

## 3. Ejemplo paso a paso

Este recorrido usa todas las funciones del programa. Los datos de ejemplo usan diciembre de 2026; si lo pruebas en otro mes, cambia las fechas por las del mes actual. Se supone una base de datos recién creada, por eso los códigos empiezan en 1.

### Paso 1: preparar y ejecutar

Ejecuta `unsalife.sql`, deja el `.jar` en `lib/`, revisa tu usuario y clave en `BaseDatos.java`, compila y ejecuta (sección 1).

### Paso 2: ingresar por primera vez

Escribe el nombre `Ana Torres` y el correo `ana@unsa.edu.pe`, y pulsa **Ingresar**.

**Resultado esperado:** aparece el menú principal con tu saludo, la fecha de hoy con el código `EST-1` y la línea `Base de datos: unsalife (MySQL)`. En MySQL, `SELECT * FROM estudiante;` muestra tu registro.

### Paso 3: crear el presupuesto del mes

Pulsa **Gastos y presupuestos**. Elige mes `12`, año `2026`, escribe el límite `300` y pulsa **Crear presupuesto**.

**Resultado esperado:** aviso `Presupuesto PRE-1 creado.` y el estado del presupuesto sobre la tabla.

### Paso 4: registrar gastos

En la sección 2 elige la fecha de hoy, escribe el monto `250`, la categoría `comida` y la descripción `almuerzos del mes`. Pulsa **Registrar gasto**.

**Resultado esperado:** `Gasto GAS-1 registrado. Saldo restante: S/ 50.0` y un aviso de que ya usaste más del 80 % del presupuesto. La categoría queda guardada como `Comida`.

Registra un segundo gasto: monto `20`, categoría `Transporte`. El saldo restante pasa a `S/ 30.0`.

### Paso 5: ver el detalle del presupuesto

En la sección 3 elige mes `12` y año `2026`, y pulsa **Ver detalle del mes**. Verás el límite (`S/ 300.0`), lo gastado (`S/ 270.0`, 90 %), el saldo y la tabla de gastos. El estado aparece en naranja.

Pulsa **Volver**.

### Paso 6: crear una meta con tareas

En el menú principal pulsa **Metas académicas y tareas**.

1. Sección 1: título `Aprobar DSOO`, materia `DSOO`, fecha límite `31/12/2026`. Pulsa **Crear meta** (`Meta META-1 creada.`).
2. Sección 2: elige `META-1`, título `Lab 12`, fecha `08/12/2026`. Pulsa **Agregar tarea**.
3. Repite con el título `Informe final` y la fecha `20/12/2026`.

### Paso 7: completar una tarea

En la sección 3 elige `TAR-1` y pulsa **Marcar como completada**.

**Resultado esperado:** `¡Tarea completada! Progreso de la meta: 50.0%`. Marca la casilla **Mostrar solo tareas pendientes** y verás que `TAR-1` desaparece de la tabla. Pulsa **Volver**.

### Paso 8: registrar una actividad

En el menú principal pulsa **Actividades**. Escribe el título `Estudiar para el examen`, elige la fecha de hoy y pulsa **Registrar actividad** (`Actividad registrada correctamente.`). Luego elige `ACT-1` en la lista y pulsa **Marcar como completada**. Pulsa **Volver**.

### Paso 9: generar y exportar el reporte mensual

Pulsa **Reportes mensuales**. Deja seleccionado **Generar reporte del mes**, elige mes `12` y año `2026`, deja marcada la casilla del desglose y pulsa **Aceptar**.

**Resultado esperado:** `Período: 12/2026 | Gastado: S/ 270.0 (Saldo: S/ 30.0) | Metas cumplidas: 0 | Actividades realizadas: 1`, y la tabla con Comida `92.6 %` y Transporte `7.4 %`.

Pulsa **Exportar a .txt**. Aparece el aviso con el nombre `reporte_ana@unsa.edu.pe_2026-12.txt`. Ábrelo con un editor de texto: contiene el encabezado, el resumen del mes y las barras por categoría:

```
UNSALIFE - REPORTE MENSUAL
Estudiante: Ana Torres (ana@unsa.edu.pe)
Exportado el: 06/12/2026 22:15

REPORTE MENSUAL 12/2026 (REP-2026-12)
  Total de gastos: S/ 270.0
  Metas cumplidas: 0
  Actividades realizadas: 1

Gastos por categoría - 12/2026
  Comida    [###################-] S/ 250.0 (92.6%)
  Transporte    [#-------------------] S/ 20.0 (7.4%)
```

Después elige **Ver reportes ya generados** y pulsa **Aceptar** para ver la lista. Pulsa **Volver**.

### Paso 10: ver el historial

En el menú principal pulsa **Historial de acciones**. Verás cada paso anterior con su fecha y hora, el más reciente arriba. Pulsa **Volver**.

### Paso 11: revisar los datos en MySQL

En MySQL Workbench (o en la consola) ejecuta las consultas del archivo `consultas_ejemplo.sql`. Por ejemplo, la que suma los gastos por categoría:

```sql
SELECT categoria, SUM(monto) AS total, COUNT(*) AS cantidad
FROM gasto
GROUP BY categoria
ORDER BY total DESC;
```

### Paso 12: cerrar y volver a abrir (comprobar que los datos se guardaron)

Pulsa **Salir**. Vuelve a ejecutar el programa e ingresa con el correo `ANA@unsa.edu.pe` (con mayúsculas) y cualquier nombre.

**Resultado esperado:** el mensaje `Bienvenido de nuevo, Ana Torres.` con el resumen `Presupuestos: 1`, `Metas: 1`, `Actividades: 1` y `Reportes: 1`. En el menú principal verás tus datos tal como los dejaste.

Para comprobar que los códigos continúan, crea otro presupuesto (por ejemplo, mes `1` y año `2027`): recibirá el código `PRE-2` y no `PRE-1`.

### Prueba de errores recomendada

Prueba estos casos para ver las validaciones:

- Escribe `abc` como límite de presupuesto o como monto de un gasto.
- Elige el día `31` y el mes `02` al registrar un gasto o una actividad.
- Crea un segundo presupuesto para el mismo mes.
- Registra un gasto en un mes que no tiene presupuesto.
- Agrega una tarea sin haber creado ninguna meta.
- Crea una tarea con fecha límite posterior a la de su meta (muestra una nota de aviso).
- Crea una tarea con una fecha pasada y observa el estado `VENCIDA` y el mensaje en rojo.
- Pulsa **Exportar a .txt** sin haber generado un reporte.
- Escribe un apóstrofe en una descripción (por ejemplo, `almuerzo d'Ana`): se guarda sin errores.
- Ingresa con un correo que contenga `/`.
- Ingresa con otro correo: empiezas con datos vacíos, porque cada correo tiene sus propios datos.
- Apaga MySQL y pulsa **Ingresar**: el programa avisa que no puede conectarse y no se cierra.

---

## 4. Estructura del proyecto

```
unsalife/
├── Main.java                  # Ventanas, tablas y escuchas de eventos (interfaz gráfica)
├── Sesion.java                # Estudiante actual, fecha de hoy, códigos y métodos de guardado
├── BaseDatos.java             # Conexión JDBC y todas las sentencias SQL
├── PanelFecha.java            # Panel con listas de día, mes y año
├── Estudiante.java            # Centro del sistema: presupuestos, metas, actividades y reportes
├── Fecha.java                 # Fecha propia con validación (incluye años bisiestos)
├── Presupuesto.java           # Límite mensual y lista de gastos
├── Gasto.java                 # Monto, categoría, fecha y descripción
├── MetaAcademica.java         # Meta con lista de tareas y progreso
├── Tarea.java                 # Tarea con fecha límite (hereda de ElementoPlanificable)
├── ElementoPlanificable.java  # Superclase abstracta
├── Actividad.java             # Actividad con fecha (hereda de ElementoPlanificable)
├── ReporteMensual.java        # Resumen del mes con gráfico por categoría
├── unsalife.sql               # Crea la base de datos y sus 10 tablas
├── consultas_ejemplo.sql      # 7 consultas de ejemplo (JOIN, GROUP BY, HAVING, ORDER BY)
├── lib/                       # Driver mysql-connector-j (no se sube al repositorio)
└── .gitignore                 # Excluye reportes exportados, .class y lib/
```

Las ventanas (inicio, menú, gastos, metas, actividades, reportes e historial) están en `Main.java`. Las clases del modelo no usan Swing ni SQL: todo el SQL está en `BaseDatos.java` y `Sesion.java` es el único intermediario entre la interfaz y la base.

**Flujo de datos:** `Main (ventanas)  ->  Sesion  ->  BaseDatos  ->  MySQL (unsalife)`. Al ingresar, `BaseDatos` lee los datos del estudiante con `SELECT` y los convierte en objetos; luego se trabaja en memoria y cada cambio se guarda al instante con `INSERT` o `UPDATE`.

### 4.1 Modelo relacional

Las 10 tablas salen de transformar las clases con las reglas del tema de Bases de Datos: cada entidad pasa a ser una tabla y, en cada relación 1:N, la clave del lado "uno" se propaga como clave foránea (FK).

```
estudiante(idEstudiante PK, nombre, correo UNIQUE)
presupuesto(idPresupuesto PK, montoLimite, mes, anio, idEstudiante FK)      UNIQUE(idEstudiante, mes, anio)
gasto(idGasto PK, monto, categoria, fecha, descripcion, fechaRegistro, idPresupuesto FK)
meta_academica(idMeta PK, titulo, materia, fechaLimite, idEstudiante FK)
tarea(idTarea PK, titulo, descripcion, fechaLimite, completada, idMeta FK)
actividad(idActividad PK, titulo, descripcion, fecha, completada, idEstudiante FK)
reporte_mensual(idEstudiante FK, idReporte, mes, anio, totalGastos, metasCumplidas, actividadesRealizadas)
                                                                            PK(idEstudiante, idReporte)
reporte_categoria(idEstudiante, idReporte, categoria, monto)                PK(idEstudiante, idReporte, categoria)
                                                                            FK(idEstudiante, idReporte)
historial(idHistorial PK, idEstudiante FK, fechaHora, accion)
contador(prefijo PK, ultimo)
```

| Relación | Cardinalidad |
| :--- | :--- |
| estudiante - presupuesto | 1 : N |
| presupuesto - gasto | 1 : N |
| estudiante - meta_academica | 1 : N |
| meta_academica - tarea | 1 : N |
| estudiante - actividad | 1 : N |
| estudiante - reporte_mensual | 1 : N |
| reporte_mensual - reporte_categoria | 1 : N |
| estudiante - historial | 1 : N |

Decisiones de diseño:

- **`progreso` de la meta no se guarda:** es un atributo derivado y se calcula con las tareas (completadas / total).
- **Gastos por categoría del reporte:** atributo multivaluado, por eso tiene su propia tabla (`reporte_categoria`) con clave primaria compuesta.
- **`reporte_mensual` con clave compuesta:** el código `REP-año-mes` se repite entre estudiantes.
- **`Tarea` y `Actividad` en tablas separadas:** en clase no se vio herencia en tablas.
- **`contador`:** reemplaza al `HashMap` de contadores que la v3 guardaba en el `.dat`.
- **Fechas:** `DATE` (`aaaa-mm-dd`); `fechaRegistro` y `historial.fechaHora` como `DATETIME`.

---

## 5. Conceptos aplicados

**Programación orientada a objetos**

- **Encapsulamiento:** atributos privados y métodos públicos.
- **Herencia:** `Actividad` y `Tarea` heredan de `ElementoPlanificable`; las ventanas son `JFrame` y `PanelFecha` hereda de `JPanel`.
- **Polimorfismo:** una misma lista trata actividades y tareas de la misma forma.
- **Composición:** un presupuesto contiene sus gastos, una meta sus tareas y el estudiante todo lo demás.
- **Colecciones:** `ArrayList` para listas y `HashMap` para gastos por categoría y contadores.
- **Separación de responsabilidades:** el modelo no conoce Swing ni SQL; `Main` muestra y recibe datos; `Sesion` y `BaseDatos` guardan y leen.

**Interfaces gráficas y eventos**

- **Componentes Swing:** `JFrame`, `JPanel`, `JLabel`, `JTextField`, `JButton`, `JComboBox`, `JCheckBox`, `JRadioButton` con `ButtonGroup` y `JOptionPane`.
- **Distribución:** `BorderLayout`, `FlowLayout` y `GridLayout` con paneles anidados; formularios en `WEST` y tablas en `CENTER`.
- **Eventos:** cada ventana tiene una clase interior que implementa `ActionListener` y distingue el componente con `getSource()`.
- **Color y tipografía:** paleta azul pizarra común, constantes de color para estados (`COLOR_OK`, `COLOR_ALERTA`, `COLOR_AVISO`) y constantes `Font` para títulos, secciones y botones.

**Bases de datos y JDBC (tema 8 del curso)**

| Concepto | Uso en UnsaLife |
| :--- | :--- |
| Modelo relacional | Clases transformadas en 10 tablas con claves primarias y foráneas |
| `CREATE DATABASE`, `USE`, `CREATE TABLE` | Script `unsalife.sql` |
| `PRIMARY KEY`, `FOREIGN KEY`, `UNIQUE`, `NOT NULL`, `CHECK` | Reglas de integridad |
| `INSERT`, `UPDATE`, `DELETE` | Guardar datos, completar tareas y actividades, reemplazar el reporte de un mes |
| `SELECT` con `WHERE` y `ORDER BY` | Leer los datos del estudiante y el historial |
| `INNER JOIN` | Leer gastos y tareas a través de presupuestos y metas |
| `SUM` y `GROUP BY` | Total de gastos por categoría en el reporte |

Pasos de JDBC (como en clase y en `BaseDatos.java`):

1. `Class.forName("com.mysql.cj.jdbc.Driver")` carga el driver.
2. Se define el URL de la base de datos.
3. `DriverManager.getConnection(url, usuario, clave)` crea el `Connection`.
4. `createStatement()` crea el `Statement`.
5. `executeQuery(...)` ejecuta un `SELECT` y devuelve un `ResultSet`; `executeUpdate(...)` ejecuta `INSERT`, `UPDATE` y `DELETE`.
6. `while (losDatos.next())` recorre los registros, leídos con `getString`, `getInt` y `getDouble`.
7. Se capturan `ClassNotFoundException` y `SQLException`.

El ejemplo de la teoría usa el driver JDBC-ODBC (`sun.jdbc.odbc.JdbcOdbcDriver`), que desapareció en Java 8; por eso se usa el de MySQL con los mismos pasos.

**Archivos de texto**

- La exportación del reporte a `.txt` sigue con `PrintWriter`, como en la v3.
- Las clases del modelo aún declaran `Serializable` de la v3, pero ya no se guardan objetos en archivos.

---
