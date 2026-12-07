# Módulo 1 · Repaso de programación orientada a objetos

## Objetivo

Vas a aplicar los conceptos de POO (herencia, clases abstractas, interfaces, polimorfismo, `equals`/`hashCode`/`toString` y colecciones) para completar una jerarquía de productos y consultar un catálogo con Streams.

Al terminar, tu proyecto `catalogo-poo` (la carpeta `ejercicios/M01-repaso-poo`) tendrá: la jerarquía `Producto` → `ProductoFisico` / `ProductoDigital` / `ProductoSuscripcion` con su precio final polimórfico, la identidad de `Producto` por `sku` y un `Catalogo` con tres consultas hechas con Streams, **con todas sus pruebas en verde**.

Trabajas de forma **individual**. Este ejercicio no forma parte todavía de `cuentas-api`, la API de cuentas bancarias que construirás desde el módulo 3: es el calentamiento del taller. Igual que en `cuentas-api`, el dinero se maneja con `BigDecimal`.

## Punto de partida

Tu equipo ya trae instalados JDK 21, Maven, VS Code con sus extensiones de Java y Git: no instales nada. Todavía no usamos Git (lo verás en el módulo 2), así que el código llega en un ZIP:

1. Copia el ZIP que entrega el instructor (`taller-java-M01.zip`) desde la carpeta compartida o la USB que te indique.
2. Crea tu carpeta de trabajo `taller-java/` (por ejemplo, `Documentos/taller-java`) y descomprime el ZIP **dentro** de ella: clic derecho → *Extraer todo…* y elige esa carpeta (borra el `taller-java-M01` que Windows propone al final de la ruta). Debe quedar `taller-java/README.md`, `taller-java/.gitignore` y `taller-java/ejercicios/M01-repaso-poo/pom.xml`.
3. En VS Code: **File → Open Folder…** (*Archivo → Abrir carpeta…* si VS Code está en español) y elige **exactamente** la carpeta `ejercicios/M01-repaso-poo` (la que contiene `pom.xml`). Si abres otra carpeta, VS Code no reconoce el proyecto.
4. Espera a que la barra de estado indique que el proyecto Java terminó de cargarse (la primera vez descarga JUnit; puede tardar un minuto). Si tras unos minutos no carga o marca un error (por ejemplo, al descargar JUnit), avisa al instructor: tiene una copia sin conexión.

### Cómo correr las pruebas

- **Panel *Testing*** (icono de matraz en la barra lateral izquierda): pulsa **Run Tests** para correr todas, o el triángulo junto a una clase o prueba para correr solo esa. Verde = pasa, rojo = falla. Al hacer clic en una prueba roja ves el mensaje de error.
- También puedes usar el triángulo ▷ que aparece junto a cada clase y método de prueba en el editor.
- **Alternativa en la terminal** (Maven lo veremos en el módulo 2): abre la terminal de VS Code (*Terminal → New Terminal*, que se abre en la carpeta del proyecto) y escribe `mvn test`.

Al empezar, el proyecto **compila** y hay **36 pruebas: 12 en verde y 24 en rojo**. Las verdes comprueban lo que ya viene hecho (validaciones de los constructores, qué tipos son `Enviable`), más 2 pruebas de `equals` que de momento pasan con el `equals` heredado de `Object` y que tu versión debe mantener en verde. Las rojas fallan con `UnsupportedOperationException: Por implementar en …` o con un error de `equals`/`hashCode`/`toString`: eso es lo que te toca resolver. **Las pruebas son el contrato: no las modifiques.**

> Si corres `mvn test` en la terminal, Maven separa las 24 pruebas en rojo en dos tipos: `Failures: 3` (la prueba corrió pero una aserción no se cumplió: `equals`, `hashCode` y `toString`) y `Errors: 21` (el código lanzó `UnsupportedOperationException` porque el método aún no está implementado). 3 + 21 = 24. En el panel *Testing* ambas se ven en rojo.

## Material base

Todo está en `src/main/java/mx/taller/catalogo/` y `src/test/java/mx/taller/catalogo/`.

| Archivo | Estado | Qué es |
|---|---|---|
| `pom.xml` | Completo | Proyecto Maven `mx.taller:catalogo-poo`, Java 21, JUnit Jupiter |
| `Producto.java` | Completo, salvo `equals`/`hashCode`/`toString` | Clase abstracta: `sku`, `nombre`, `precioBase`, constructor con validación, getters y `abstract BigDecimal precioFinal()` |
| `Enviable.java` | Completo | Interfaz con `BigDecimal costoEnvio()` |
| `DatosCatalogo.java` | Completo | `DatosCatalogo.productos()`: 8 productos de ejemplo de los tres tipos |
| `ProductoFisico.java` | Esqueleto | Constantes, constructor, `pesoKg` y getters listos; faltan `costoEnvio()` y `precioFinal()` |
| `ProductoDigital.java` | Esqueleto | Constructor, `tamanoMb` y getters listos; falta `precioFinal()` |
| `ProductoSuscripcion.java` | Esqueleto | Constantes, constructor, `meses` y getters listos; falta `precioFinal()` |
| `Catalogo.java` | Esqueleto | Constructor con `List<Producto>` listo; faltan `totalInventario()`, `nombresEnviables()` y `masCarosQue(BigDecimal)` |
| `ProductoTest`, `ProductoFisicoTest`, `ProductoDigitalTest`, `ProductoSuscripcionTest`, `CatalogoTest` | Completas | Las pruebas que debes poner en verde |

Los 7 métodos por resolver de las subclases y de `Catalogo` lanzan `UnsupportedOperationException` con el texto *"Por implementar en la demo"*, *"… en la práctica guiada"* o *"… en la práctica autónoma"*: así sabes en qué momento del módulo se resuelve cada uno. Reemplaza esa línea por tu código. En `Producto` no hay línea que reemplazar: `equals`, `hashCode` y `toString` todavía no existen y los escribes tú completos, con `@Override`.

## Reglas de negocio

| Clase | Regla |
|---|---|
| `Producto` | `sku` (clave única del producto) y `nombre` son obligatorios (no nulos ni en blanco: vacíos o solo espacios); `precioBase` es obligatorio y no puede ser negativo. Dos productos son **iguales si tienen el mismo `sku`**, aunque cambie el nombre o el precio. `toString()` incluye al menos el `sku` y el `nombre`. |
| `ProductoFisico` (implementa `Enviable`) | **Costo de envío** = 50 (`COSTO_BASE_ENVIO`) + 10 (`COSTO_POR_KG`) × `pesoKg`. **Precio final** = precio base + costo de envío. Ejemplo: base 3000 y 5 kg → envío 50 + 50 = 100 → precio final 3100. El peso puede tener decimales (2.5 kg → envío 75) y no puede ser negativo (0 kg sí es válido: paga solo los 50 fijos). |
| `ProductoDigital` | **Precio final** = precio base. No es `Enviable`. `tamanoMb` debe ser mayor que cero. |
| `ProductoSuscripcion` | El precio base es el **precio mensual**. **Precio final** = precio base × `meses`; si `meses >= 12` (`MESES_PARA_DESCUENTO`) se cobra el 90 % de ese total (`FACTOR_CON_DESCUENTO` = 0.90, es decir, 10 % de descuento). Ejemplos: 100 × 11 = 1100 (sin descuento); 100 × 12 = 1200 × 0.90 = 1080. No es `Enviable`. `meses` debe ser al menos 1. |
| `Catalogo` | Las tres consultas usan el **precio final** de cada producto (no el base) y respetan el orden de la lista. `totalInventario()` con el catálogo vacío regresa 0. `masCarosQue(limite)` incluye solo los productos con precio final **estrictamente mayor** que el límite. |

Los precios finales de los 8 productos de `DatosCatalogo` vienen en una tabla dentro del comentario de esa clase, para que puedas comprobar a mano los resultados del catálogo.

**Importes con `BigDecimal`:** usa sus métodos (`add`, `multiply`, `compareTo`), no `+`, `*` ni `>`. Para multiplicar por un `int` (como `meses`), conviértelo primero: `BigDecimal.valueOf(meses)`. Para comparar dos importes usa `compareTo`, no `equals` (`new BigDecimal("100").equals(new BigDecimal("100.00"))` es `false`). Las pruebas ya comparan con `compareTo`.

## Demo: `ProductoFisico` y `ProductoDigital` (15 min)

Primero observa al instructor; cuando te lo indique, escribe el mismo código en tu equipo:

1. En `ProductoFisico`, implementa `costoEnvio()` y `precioFinal()` con `@Override`, según la regla de arriba.
2. En `ProductoDigital`, implementa `precioFinal()` con `@Override`.
3. Observa con el instructor cómo `instanceof` distingue qué productos son `Enviable`.
4. Corre `ProductoFisicoTest` y `ProductoDigitalTest`: deben quedar **en verde** sus 12 pruebas (4 ya pasaban desde el inicio; la demo pone en verde las otras 8).

## Práctica guiada: identidad de `Producto` y tercera subclase (40 min)
Si al terminar la demo te quedó algo pendiente, complétalo primero: `ProductoFisicoTest` y `ProductoDigitalTest` deben estar en verde antes de seguir.

1. En `Producto`, escribe `equals` y `hashCode` usando **solo el `sku`**, y `toString` para que incluya el `sku` y el `nombre`. Escríbelos a mano con el patrón `instanceof` de las diapositivas (no uses los que genera VS Code). Corre `ProductoTest`: sus **9 pruebas** en verde (6 ya pasaban, entre ellas `distintoSkuNoSonIguales` y `noEsIgualANullNiAOtroTipo`, que tu `equals` debe mantener en verde; tu código pone en verde las otras 3).
2. En `ProductoSuscripcion`, implementa `precioFinal()` con la regla del descuento a partir de 12 meses. Corre `ProductoSuscripcionTest`: sus **8 pruebas** en verde (fíjate en las de la frontera: 11 y 12 meses).
3. Comprueba el polimorfismo: abre una de las pruebas `precioFinalPolimorfico` y fíjate en que la variable es de tipo `Producto` y aun así cada objeto aplica su propia regla.

## Práctica autónoma: kata de Streams en `Catalogo` (40 min)

Implementa las tres consultas de `Catalogo` **con Streams** (sin ciclos `for` ni `while`):

1. `BigDecimal totalInventario()`: suma del precio final de todos los productos (`map` + `reduce` con valor inicial `BigDecimal.ZERO`).
2. `List<String> nombresEnviables()`: nombres de los productos que son `Enviable` (`filter` con `instanceof` + `map` + `collect` o `toList()`).
3. `List<Producto> masCarosQue(BigDecimal limite)`: productos con precio final mayor que el límite (`filter` + `collect` o `toList()`).

Corre `CatalogoTest`: sus **7 pruebas** en verde. Antes de correrlas, calcula a mano con la tabla de `DatosCatalogo` qué debería regresar cada consulta. `CatalogoTest` usa los productos reales de `DatosCatalogo`: si falla una prueba de `Catalogo`, revisa primero que las pruebas de las tres subclases estén en verde.

**Si terminas antes (opcional):** piensa qué consulta agregarías al catálogo (por ejemplo, el producto más caro o el total por tipo de producto). Escribe su prueba en un archivo nuevo (`CatalogoExtraTest.java`, sin tocar `CatalogoTest`) y luego implementa el método hasta que pase. No cuenta en las 36 pruebas ni en los criterios de terminado; si no alcanzas a dejarla en verde, bórrala para que `mvn test` siga terminando en `BUILD SUCCESS`.

## Criterios de terminado

- [ ] Ninguna clase lanza ya `UnsupportedOperationException`
- [ ] `ProductoFisico`, `ProductoDigital` y `ProductoSuscripcion` sobrescriben `precioFinal()` con `@Override`
- [ ] `equals` y `hashCode` de `Producto` usan solo el `sku`; `toString` incluye `sku` y `nombre`
- [ ] Las tres consultas de `Catalogo` usan Streams
- [ ] `totalInventario()` no usa `instanceof`: cada producto calcula su propio `precioFinal()`
- [ ] Las **36 pruebas** están en verde en el panel *Testing* (o `mvn test` termina en `BUILD SUCCESS`)
- [ ] No modificaste ninguna prueba

## Qué sigue

Guarda tu carpeta `taller-java/` con `ejercicios/M01-repaso-poo` resuelta: **no la borres**. En el módulo 2 la convertirás en un repositorio de Git y la subirás a tu propio repositorio `taller-java` en tu cuenta de GitHub; tu trabajo de hoy será parte de tu primer commit y tu primer `push`.

## Referencias

- Libro de trabajo, módulo 1 (te lo entrega el instructor, impreso o digital): pasos detallados
- Diapositivas del módulo 1 (las proyecta el instructor; te las entrega al final del taller)
