# Módulo 2 · Entorno y herramientas de trabajo

## Objetivo

Vas a verificar y usar las herramientas con las que trabajarás todo el taller (JDK 21, Visual Studio Code, Maven, Git y Postman), que ya vienen instaladas en tu equipo, para dejar tu entorno listo y subir tu carpeta `taller-java/` a tu propio repositorio en GitHub.

Al terminar tendrás: tu **lista de verificación del entorno** completa, el proyecto **`hola-maven`** con tres pruebas en verde y tu primera dependencia, y tu repositorio público **`taller-java`** en GitHub con tus primeros commits (incluido tu M01 resuelto) y el tag **`m02`**.

Trabajas de forma **individual**. Al cierre del módulo el instructor asigna las **parejas fijas** con las que trabajarás desde el módulo 3.

## Orden de la sesión

| Minuto | Bloque | Dónde trabajas |
|---|---|---|
| 0-10 | Apertura | — |
| 10-30 | **Verificación del entorno** con [`lista-verificacion-entorno.md`](lista-verificacion-entorno.md) | Git Bash y tu carpeta del M01 |
| 30-40 | Tiempo de ajuste: el instructor apoya los equipos con algún faltante. Si ya verificaste todo, corre las 36 pruebas de tu M01 en el panel *Testing* | Tu carpeta del M01 |
| 40-60 | Maven: qué es y para qué sirve | — |
| 60-90 | **[Práctica de Maven](#práctica-de-maven-30-min)** | `taller-java/ejercicios/M02-entorno/hola-maven` |
| 90-110 | **[VS Code para el taller](#vs-code-para-el-taller-20-min)** | Tu carpeta del M01 |
| 110-125 | Receso | — |
| 125-150 | Git: introducción y comandos básicos | — |
| 150-200 | **[Práctica de Git](practica-git.md)** | Tu carpeta `taller-java/`, que se convierte en tu repositorio |
| 200-215 | **[Postman](#postman-15-min)** | Postman |
| 215-240 | Cierre: lista de cotejo, conclusiones y asignación de parejas | — |

## Punto de partida

- **Tu carpeta `taller-java/` del módulo 1** (por ejemplo `Documentos/taller-java`), con `README.md`, `.gitignore` y tu `ejercicios/M01-repaso-poo/` resuelto. Todavía no está en Git: no la borres ni la muevas.
- **Tus cuentas de GitHub y de Postman** (requisito del taller), con su usuario y contraseña a la mano: las usarás en la práctica de Git y en Postman.
- **Al iniciar la sesión**, copia el ZIP que entrega el instructor (`taller-java-M02.zip`) desde la carpeta compartida o la USB que te indique, y descomprímelo **dentro** de tu carpeta `taller-java/`. Debe quedar `taller-java/ejercicios/M02-entorno/`, junto a `ejercicios/M01-repaso-poo/`. Si tu descompresor crea una carpeta de más (por ejemplo `taller-java-M02/ejercicios/...`), mueve `M02-entorno` a `taller-java/ejercicios/`.
- **Antes del receso** trabajas en esa carpeta, todavía sin Git: el proyecto `hola-maven` está en `ejercicios/M02-entorno/hola-maven/`.
- **Después del receso**, en la práctica de Git, conviertes esa misma carpeta `taller-java/` en tu repositorio y la subes a GitHub. No copias nada de un lado a otro: tu M01 resuelto y tu `hola-maven` corregido ya están ahí.

Usa **Git Bash** para todos los comandos (menú Inicio → *Git Bash*, o la terminal integrada de VS Code con el perfil *Git Bash*). En Git Bash tu carpeta `Documentos` se llama `~/Documents`; si tu carpeta `taller-java` está en otro lugar, ajusta las rutas.

## Material de esta carpeta

| Archivo | Qué es | Cuándo lo usas |
|---|---|---|
| `README.md` | Este archivo: orden de la sesión y prácticas de Maven, VS Code y Postman | Toda la sesión |
| `lista-verificacion-entorno.md` | Comando, resultado esperado y casilla por herramienta | Verificación del entorno (inicio de la sesión) |
| `hola-maven/` | Proyecto Maven mínimo, sin Spring: `pom.xml`, `Saludo`, `App` y `SaludoTest` con 2 pruebas en verde | Práctica de Maven |
| `practica-git.md` | Guion paso a paso: de tu carpeta a tu repositorio en GitHub, con el tag `m02` | Práctica de Git |
| `participante.md` | Plantilla con tu nombre, tu usuario de GitHub, la URL de tu repositorio y la fecha | Práctica de Git (pasos 4 y 9) |

## Práctica de Maven (30 min)

Siete pasos, **en este orden**. Cada uno termina con lo que debes ver. Empieza en la carpeta del proyecto:

```bash
cd ~/Documents/taller-java/ejercicios/M02-entorno/hola-maven
```

### Paso 1. ¿Qué Maven tengo?

```bash
mvn -v
```

**Debes ver:** `Apache Maven 3.x.x` y, más abajo, `Java version: 21...`. Maven usa el JDK 21.

### Paso 2. Compilar

```bash
mvn clean compile
```

**Debes ver:** `BUILD SUCCESS`. Apareció la carpeta `target/`; en `target/classes/mx/taller/hola/` están `Saludo.class` y `App.class`, el bytecode que generó `javac`. `clean` borra `target/` antes de empezar.

### Paso 3. Probar

```bash
mvn test
```

**Debes ver:** `Tests run: 2, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`. Fíjate en que Maven **volvió a pasar por `compile`** antes de `test`: busca en la salida la línea `--- compiler:…:compile (default-compile) @ hola-maven ---`, que aparece antes de la de `surefire`. Cada fase ejecuta las anteriores, como viste en el bloque "Maven: qué es y para qué sirve". Abre `target/surefire-reports/`: ahí queda el reporte de las pruebas (`mx.taller.hola.SaludoTest.txt`).

### Paso 4. Empaquetar y ejecutar

```bash
mvn package
java -cp target/hola-maven-1.0.0.jar mx.taller.hola.App Ana
```

**Debes ver:** `mvn package` crea `target/hola-maven-1.0.0.jar` (nombre = `artifactId` + `version` del `pom.xml`), y el programa imprime:

```
Hola, Ana. Bienvenida al taller.
```

Prueba también sin nombre: `java -cp target/hola-maven-1.0.0.jar mx.taller.hola.App` saluda a `mundo`.

### Paso 5. Una prueba nueva, en rojo

Abre `hola-maven` en VS Code (**File → Open Folder…** → `taller-java/ejercicios/M02-entorno/hola-maven`): desde aquí editarás sus archivos, y así VS Code reconoce el proyecto y te ofrece arreglos rápidos. Sigue corriendo los comandos en Git Bash.

Copia esta prueba en `src/test/java/mx/taller/hola/SaludoTest.java`, **dentro** de la clase, después de la última prueba:

```java
    @Test
    void saludarNormalizaElNombre() {
        assertEquals("Hola, Ana. Bienvenida al taller.", saludo.saludar("  ana "));
    }
```

Pide que el nombre llegue limpio aunque se escriba con espacios de más y en minúsculas. Corre:

```bash
mvn test
```

**Debes ver** la prueba en rojo y `BUILD FAILURE`:

```
[ERROR] Failures:
[ERROR]   SaludoTest.saludarNormalizaElNombre:26 expected: <Hola, Ana. Bienvenida al taller.> but was: <Hola,   ana . Bienvenida al taller.>
[ERROR] Tests run: 3, Failures: 1, Errors: 0, Skipped: 0
```

(El número de línea, `:26`, puede variar según dónde pegaste la prueba.) `Failures: 1` quiere decir que la prueba corrió pero su aserción no se cumplió: lee el `expected` (lo que pide la prueba) contra el `but was` (lo que devolvió tu código).

### Paso 6. Tu primera dependencia

En lugar de escribir tú la lógica para poner la primera letra en mayúscula, vas a usar una biblioteca: **Apache Commons Lang**.

1. **Agrega la dependencia** en `pom.xml`, en el lugar que marca el comentario `Paso 6`, dentro de `<dependencies>`. Toma como modelo la dependencia de JUnit que ya está ahí, con estas coordenadas:

   | Elemento | Valor |
   |---|---|
   | `groupId` | `org.apache.commons` |
   | `artifactId` | `commons-lang3` |
   | `version` | `3.17.0` |

   A diferencia de JUnit, esta lleva `<version>` (JUnit la toma del `junit-bom`, en la sección `<dependencyManagement>` del `pom.xml`) y **no** lleva `<scope>test</scope>`, porque la usará tu código, no solo tus pruebas. Si VS Code pregunta si quieres sincronizar la configuración del proyecto, acepta.

2. **Corrige `saludar`** en `Saludo.java`. Pistas:
   - `StringUtils.capitalize(texto)` devuelve el texto con la primera letra en mayúscula (`"ana"` → `"Ana"`). Está en el paquete `org.apache.commons.lang3`: agrega su `import`.
   - `texto.strip()` es un método de `String` que quita los espacios del inicio y del final (`"  ana "` → `"ana"`).
   - Combínalos en el orden correcto. Las dos pruebas que ya pasaban deben seguir en verde.

3. Corre:

   ```bash
   mvn test
   ```

   **Debes ver:** `Tests run: 3, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`. Quizá veas antes líneas `Downloaded from central: .../commons-lang3-3.17.0.jar` (no aparecen si VS Code ya la descargó al sincronizar).

   **Si algo falla:**

   | Si ves… | Probablemente… | Haz esto |
   |---|---|---|
   | `Could not find artifact` o `Could not resolve dependencies` | Una coordenada mal escrita | Compara letra por letra `groupId`, `artifactId` y `version` con la tabla de arriba |
   | `Non-parseable POM` | Una etiqueta XML sin cerrar o fuera de lugar | Copia la forma de la dependencia de JUnit: `<dependency>` … `</dependency>` dentro de `<dependencies>` |
   | `cannot find symbol` … `StringUtils` | Falta el `import` | Agrega `import org.apache.commons.lang3.StringUtils;` (o `Ctrl+.` sobre `StringUtils` en VS Code) |
   | La descarga falla o se queda esperando | Sin red hacia Maven Central | Avisa al instructor: tiene una copia sin conexión |

4. **Encuentra el JAR descargado** en tu repositorio local de Maven:

   ```bash
   ls ~/.m2/repository/org/apache/commons/commons-lang3/3.17.0/
   ```

   **Debes ver,** entre otros archivos: `commons-lang3-3.17.0.jar` y su `.pom`. Fíjate en que la ruta repite las coordenadas: `groupId` (con `/` en lugar de `.`), `artifactId` y `version`. Cualquier proyecto de tu equipo que pida esta dependencia la tomará de aquí sin volver a descargarla.

> **Ojo:** si ahora repites el paso 4 (`mvn package` y `java -cp target/hola-maven-1.0.0.jar ...`), el programa falla con `NoClassDefFoundError: org/apache/commons/lang3/StringUtils`. No rompiste nada: el JAR que arma `mvn package` trae **solo tus clases**, no las de tus dependencias, y en el `-cp` solo le diste ese JAR a `java`. Maven sí las encuentra al correr las pruebas porque arma el *classpath* con `~/.m2`. Por eso hiciste el paso 4 antes de agregar la dependencia.

### Paso 7. Maven sobre tu M01

```bash
cd ~/Documents/taller-java/ejercicios/M01-repaso-poo
mvn test
```

**Debes ver:** `Tests run: 36, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`. Son las mismas 36 pruebas que ves en verde en el panel *Testing* de VS Code: el panel y `mvn test` ejecutan las mismas clases de prueba; Maven, además, deja el reporte en `target/surefire-reports/`.

### Terminado cuando

- [ ] Viste `target/classes`, `target/surefire-reports` y `target/hola-maven-1.0.0.jar`, y sabes qué fase creó cada uno
- [ ] `java -cp ... App Ana` imprimió el saludo (paso 4, antes de la dependencia)
- [ ] Viste `saludarNormalizaElNombre` en rojo y después en verde
- [ ] `hola-maven` tiene la dependencia `commons-lang3` y `mvn test` da **3** pruebas en verde
- [ ] Encontraste `commons-lang3-3.17.0.jar` en `~/.m2`
- [ ] `mvn test` sobre tu M01 da **36** pruebas en verde

## VS Code para el taller (20 min)

Primero observa al instructor; después repite cada paso en tu equipo. Abre en VS Code tu carpeta del M01 (**File → Open Folder…** → `taller-java/ejercicios/M01-repaso-poo`).

1. **Terminal integrada.** **Terminal → New Terminal** (o `` Ctrl+` ``). En el menú desplegable junto al `+` de la terminal, elige **Git Bash**. Escribe `mvn -v`: es la misma terminal que usaste en la práctica de Maven, pero dentro del editor y ya ubicada en la carpeta del proyecto.
2. **Vista *Java Projects*** (en la barra lateral del Explorador). Despliega `catalogo-poo` (el nombre de tu proyecto del M01 en su `pom.xml`): ves los paquetes, las clases y, en *Maven Dependencies*, los JAR de JUnit que Maven descargó.
3. **Vista *Maven*** (también en el Explorador). Despliega `catalogo-poo` → **Lifecycle** y pulsa el triángulo ▷ junto a **test**. VS Code ejecuta `mvn test` en la terminal: mismo resultado que en el paso 7 de Maven.
4. **Panel *Testing*** (icono de matraz). Pulsa **Run Tests**: 36 en verde. El panel muestra el nombre descriptivo de cada prueba (su `@DisplayName`), no el de la clase o el método: `ProductoSuscripcionTest` aparece como **"ProductoSuscripcion (práctica guiada)"**. Despliégala y corre solo una prueba con su triángulo.
5. **Depuración.**
   1. Abre `ProductoSuscripcion.java` y haz clic a la izquierda del número de la primera línea dentro de `precioFinal()`: aparece un **punto rojo** (*breakpoint*).
   2. En el panel *Testing*, dentro de **"ProductoSuscripcion (práctica guiada)"**, haz clic derecho sobre la prueba **"frontera: 12 meses ya tiene 10 % de descuento, 1200 × 0.90 = 1080"** (en el código es el método `doceMesesConDescuento`) → **Debug Test**.
   3. La ejecución se detiene en tu punto rojo. En el panel **Variables** revisa `this` → `meses` (vale `12`) y el precio base.
   4. Avanza línea por línea con **Step Over** (`F10`) y observa por qué rama entra tu código: con 12 meses debe aplicar el descuento (`MESES_PARA_DESCUENTO`). Si guardaste resultados intermedios en variables, verás aparecer el total sin descuento (`1200`) y el precio con descuento (`1080.00`: el factor `0.90` tiene dos decimales, y `BigDecimal` los conserva). Si tu código llama a otro método, **Step Into** (`F11`) entra en él.
   5. **Continue** (`F5`) termina la ejecución. Quita el punto rojo con otro clic.
6. **Atajos que usarás todo el taller:** `Ctrl+P` (abrir un archivo por su nombre), `Ctrl+Shift+P` (paleta de comandos), `` Ctrl+` `` (terminal), `Ctrl+S` (guardar), `Ctrl+.` (arreglos rápidos, como agregar un `import`), `F5`/`F10`/`F11` (depuración).

### Terminado cuando

- [ ] Abriste la terminal integrada con Git Bash y corriste un comando
- [ ] Ejecutaste `test` desde la vista *Maven*
- [ ] Viste las 36 pruebas del M01 en verde en el panel *Testing*
- [ ] Te detuviste en un punto de interrupción dentro de `precioFinal()` y viste el valor de `meses`

## Práctica de Git (50 min)

Después del receso. Sigue el guion paso a paso de **[`practica-git.md`](practica-git.md)**, en cuatro tramos:

1. **Git 1: tu repositorio y tu primer commit** (pasos 1 a 4): repositorio `taller-java` **público y vacío** en GitHub → `git config --global` → `git init` en tu carpeta `taller-java/` → `participante.md` y commit `Primer commit`.
2. **Git 2: tus commits y tu primer `push`** (pasos 5 a 8): `Agrega mi M01 resuelto` → `Agrega mi hola-maven corregido` → `git log --oneline` → remoto `origin` y `git push -u origin main`.
3. **Git 3: un cambio, `git diff` y otro `push`** (paso 9): la fecha en `participante.md` → commit `Completa mis datos`.
4. **Git 4: una rama de prueba y tu tag `m02`** (pasos 10 a 13): rama `prueba` → `git pull` → tag **`m02`** → registras tu repositorio con el instructor.

Sus criterios de terminado están en la sección *Terminado cuando* de ese archivo. Tu repositorio es **público**: su URL se la das al instructor; compartirla con tus compañeras es decisión tuya.

## Postman (15 min)

Postman es la herramienta con la que probarás desde el módulo 7 la API `cuentas-api` que construirás en el taller. Hoy solo envías tu primera petición a una API pública de práctica.

1. **Workspace.** En Postman: **Workspaces → Create Workspace**. Nombre: **`Taller Java`**. Si te pide plantilla, elige un workspace en blanco; visibilidad: personal. Créalo y entra en él.
2. **Colección.** En la barra lateral, **Collections → +** (o **New → Collection**). Nombre: **`Práctica M02`**.
3. **Variable de la colección.** Abre la colección → pestaña **Variables**. Agrega:

   | Variable | Valor |
   |---|---|
   | `baseUrl` | `https://jsonplaceholder.typicode.com` |

   Si aparecen dos columnas (*Initial value* y *Current value*), escribe la URL en las dos. Guarda (`Ctrl+S`). Con la variable, si un día cambia el servidor, lo cambias en un solo lugar.
4. **Petición GET.** En la colección: **Add request**. Nombre: `Usuario 1`. Método **GET**, URL: `{{baseUrl}}/users/1`. Al escribir `{{baseUrl}}` se pinta de color: Postman reconoció la variable. Pulsa **Send** y guarda la petición.
5. **Lee la respuesta:**
   - **Código de estado:** `200 OK` (arriba a la derecha de la respuesta).
   - **Encabezados** (pestaña *Headers*): busca `Content-Type`; vale `application/json; charset=utf-8`.
   - **Cuerpo** (pestaña *Body*): un objeto JSON con `"id": 1`, `"name"`, `"email"` y un objeto anidado `"address"`.
6. **Un recurso que no existe.** Cambia la URL a `{{baseUrl}}/users/999` y pulsa **Send**. **Debes ver:** `404 Not Found` y un cuerpo vacío `{}`.

### Terminado cuando

- [ ] Existe el workspace **Taller Java** con la colección **Práctica M02**
- [ ] La colección tiene la variable `baseUrl` y la petición la usa
- [ ] Viste un **200** con su `Content-Type` y su cuerpo JSON, y un **404** con `/users/999`

En el módulo 6 verás qué significa cada parte de esta petición y respuesta (método, URL, código de estado, encabezados y cuerpo), y en el módulo 7 probarás así tu propia API.

## Criterios de terminado del módulo

- [ ] Tu [lista de verificación del entorno](lista-verificacion-entorno.md) tiene todas sus casillas marcadas o, si algo falta, una nota de qué falta revisada con el instructor
- [ ] `hola-maven` con la dependencia `commons-lang3` y **3** pruebas en verde
- [ ] Tu M01 da **36** pruebas en verde con `mvn test` y en el panel *Testing*
- [ ] Depuraste `precioFinal()` con un punto de interrupción
- [ ] Tu repositorio `taller-java` en GitHub tiene tus 4 commits (`Primer commit`, `Agrega mi M01 resuelto`, `Agrega mi hola-maven corregido`, `Completa mis datos`) y el tag **`m02`**
- [ ] Tu workspace **Taller Java** de Postman tiene la colección **Práctica M02**

## Cómo entregar

Tu entregable es el tag **`m02`** en tu repositorio de GitHub. Créalo y súbelo **solo** en el paso 12 de [`practica-git.md`](practica-git.md), después de tus 4 commits y con `git status` limpio: si lo creas antes, queda en un commit al que le falta trabajo.

En la práctica de Git le das al instructor tu usuario de GitHub y la URL de tu repositorio (paso 13). En el cierre, **el instructor** revisa contigo la lista de verificación y tu repositorio en GitHub, y firma tu lista de cotejo (la hoja con la que registra que completaste el módulo).

## Referencias

- Libro de trabajo, módulo 2 (te lo entrega el instructor, impreso o digital): pasos detallados y ficha de repaso de Java (JDK, JRE y JVM)
- [`lista-verificacion-entorno.md`](lista-verificacion-entorno.md): también resume JDK, JRE y JVM
- Diapositivas del módulo 2 (las proyecta el instructor; te las entrega al final del taller)
