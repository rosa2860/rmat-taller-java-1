# Módulo 9 · Persistencia de datos con Spring Data JPA

## Objetivo

Vas a **reemplazar el repositorio en memoria por uno real**, respaldado en una base de datos H2. Convertirás `Cuenta` en una entidad, harás que `CuentaRepository` extienda `JpaRepository` y comprobarás que **las pruebas del servicio, que usan mocks, pasan sin cambiar una sola línea**. Después escribirás pruebas de persistencia con `@DataJpaTest`.

Al terminar, tu proyecto tendrá: `application.properties` sin la exclusión y con la base de datos, `Cuenta` como entidad, `CuentaRepository` extendiendo `JpaRepository`, `CuentaInMemoryRepository` eliminado y `CuentaRepositoryTest` con tus pruebas de persistencia.

### Cómo trabajan en pareja

Cada una conserva **su propio proyecto**; las dos terminan con la migración hecha y las pruebas en su repositorio.

- **Práctica guiada:** cada una teclea en su computadora y **van paso a paso juntas**: cuando una termina un paso, comparan pantallas con su pareja antes de pasar al siguiente. Quien va primero ayuda a la otra con preguntas, sin tomar su teclado.
- **Reto:** **rotan el rol**. Cada prueba la escribe primero una en su computadora (la otra navega: dice qué comprobar y qué método usar) y después la **otra la escribe en la suya**, con los roles al revés. Así las dos entienden las cuatro y las dos las tienen en su repositorio.

## Punto de partida

Tu repositorio `taller-java` (rama `main`) con el tag **`m08`** y tu proyecto en `taller-java/trabajo/cuentas-api/`, con 33 pruebas en verde y la API protegida con Basic Auth. Esta carpeta, `ejercicios/M09-persistencia/`, llega en el ZIP del módulo (`taller-java-M09.zip`); descomprímelo **dentro** de `taller-java/`.

```bash
cd ~/Documents/taller-java
git status          # solo aparece como nueva la carpeta ejercicios/M09-persistencia/
git log --oneline   # el commit más reciente de tu proyecto tiene el tag m08
```

Si tu proyecto no llegó al tag `m08`, avísale al instructor antes de empezar.

## Material base

Hoy **no hay archivos que copiar**: Spring Data JPA y H2 ya están en tu `pom.xml` desde el módulo 3. Lo que cambia es que hoy **dejas de excluirlos**.

## Arrancar, probar y detener

Desde `trabajo/cuentas-api`:

```bash
mvn spring-boot:run
```

**Debes ver:** `Tomcat started on port 8081` y `cuentas-api iniciada`. Para detenerla: **Ctrl+C**. Después de cada cambio, detén la app y vuelve a arrancarla. Para correr las pruebas, **detén la app** o usa otra terminal.

En Postman, la colección **cuentas-api** del módulo 8 ya tiene la autenticación configurada: **no la cambies**. La base de datos nace vacía en cada arranque: envía la colección **en orden**, de la 01 en adelante.

## Práctica guiada: la migración

El **orden** importa: evita estados que no compilan. Después de cada paso, comparen pantallas con su pareja.

**Paso 1 · Retira la exclusión y configura la base de datos.**

- En `application.properties`, **borra la propiedad `spring.autoconfigure.exclude` completa** (sus dos clases, de JPA, y su comentario). Con ella se iban `DataSourceAutoConfiguration` y `HibernateJpaAutoConfiguration`.
- Agrega las dos propiedades de la base de datos:

  ```properties
  spring.datasource.url=jdbc:h2:mem:cuentasdb
  spring.jpa.hibernate.ddl-auto=create-drop
  ```

  La primera es la dirección de la base (`mem` = en memoria, `cuentasdb` = su nombre); la segunda crea las tablas al arrancar y las borra al detener la app.
- **No arranques todavía:** aún no existe la entidad y el repositorio sigue siendo la clase en memoria.
- Commit desde la raíz del repositorio (incluye esta carpeta del ejercicio):

  ```bash
  cd ~/Documents/taller-java
  git add ejercicios/M09-persistencia trabajo/cuentas-api
  git commit -m "Activa H2 y retira la exclusión de JPA"
  ```

**Paso 2 · Elimina `CuentaInMemoryRepository`.**

- Borra el archivo `repository/CuentaInMemoryRepository.java`. Si el paso 4 llega con esa clase todavía en el proyecto, **no compila**.

**Paso 3 · Convierte `Cuenta` en entidad.**

- Estas anotaciones son de `jakarta.persistence` (salvo las de Lombok). Úsalas en `Cuenta`:

  | Dónde | Anotación | Para qué |
  |---|---|---|
  | La clase | `@Entity` | Le dice a JPA que `Cuenta` es una tabla |
  | La clase | `@Table(name = "cuentas")` | Nombre de la tabla |
  | `id` | `@Id` | Es la llave primaria |
  | `id` | `@GeneratedValue(strategy = GenerationType.IDENTITY)` | La base genera el valor al guardar |
  | `numero` | `@Column(unique = true)` | No puede repetirse |
  | `saldo` | `@Column(precision = 15, scale = 2)` | 15 dígitos, 2 decimales: centavos |
  | `estatus` | `@Enumerated(EnumType.STRING)` | Se guarda el nombre (`ACTIVA`), no la posición |
  | La clase | `@NoArgsConstructor(access = AccessLevel.PROTECTED)` | JPA necesita un constructor sin argumentos para leer de la base (Lombok lo genera) |

- **No cambies nada más** de `Cuenta`: el constructor de dominio, `setId` y todos los métodos se quedan.

**Paso 4 · Convierte `CuentaRepository` en `JpaRepository`.**

- La interfaz **extiende** `JpaRepository<Cuenta, Long>` (importa `org.springframework.data.jpa.repository.JpaRepository`). El primer parámetro es la entidad; el segundo, el tipo de su `@Id`.
- **Borra sus cuatro declaraciones** (`save`, `findById`, `findAll` y `deleteById`): `JpaRepository` ya las trae.
- Agrega **dos métodos derivados**, que Spring Data implementa solo a partir de su nombre:
  - `findByNumero`: recibe el número como `String` y devuelve un `Optional<Cuenta>`.
  - `findByTitularContainingIgnoreCase`: recibe un texto y devuelve una `List<Cuenta>` con las cuentas cuyo titular lo contiene, sin importar mayúsculas.

**Paso 5 · Comprueba que no cambió nada.**

- `mvn test`: **33 pruebas en verde**, sin haber tocado `CuentaServiceImplTest`, `CuentaTest` ni `MontoUtilTest`. ¿Por qué el servicio no se enteró del cambio?
- `mvn spring-boot:run`: en el log aparecen `Found 1 JPA repository interface` y `HikariPool-1 … url=jdbc:h2:mem:cuentasdb`; **no** aparece `Using generated security password`.
- En Postman, envía las **14 peticiones en orden**: responden lo mismo que en el módulo 8.
- Commit: `Cuenta como entidad y CuentaRepository como JpaRepository` (desde la raíz: `git add trabajo/cuentas-api`).

| Paso | Qué compruebas | Debe verse |
|---|---|---|
| 1 | `application.properties` | Sin `spring.autoconfigure.exclude`; con `spring.datasource.url` y `spring.jpa.hibernate.ddl-auto` |
| 2 | La carpeta `repository` | Solo `CuentaRepository` |
| 3 | `mvn compile` | `BUILD SUCCESS` |
| 4 | `mvn compile` | `BUILD SUCCESS` |
| 5 | `mvn test` y Postman | 33 en verde y las 14 peticiones como en el M08 |

## Práctica autónoma: pruebas de persistencia

Sin ayuda directa del instructor. Escribe `CuentaRepositoryTest` en `src/test/java/mx/taller/cuentas/repository/`.

**Cómo se arma la clase:**

- Anota la clase con `@DataJpaTest`. Carga **solo** la capa de persistencia, con su propia base H2: no usa Security ni Jersey.
- Recibe `CuentaRepository` y un `TestEntityManager` **por constructor**, con `@Autowired` en el constructor (como en la prueba de contexto del módulo 4).
- Las importaciones **cambiaron de paquete en Spring Boot 4**; las de Boot 3 que encuentres en internet no compilan:

  ```java
  import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
  import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
  ```

- **La trampa del `clear()`.** JPA recuerda los objetos que acabas de guardar. Si pruebas `findById` justo después de `save`, te devuelve **el mismo objeto de la memoria, sin leer la base**, y la prueba pasa aunque el mapeo esté mal. Antes de leer, llama a `flush()` (fuerza el SQL) y a `clear()` (vacía la memoria) del `TestEntityManager`. Así lo que leas **viene de la base de datos**.
- **Cada prueba se deshace al terminar** (`@DataJpaTest` la ejecuta dentro de una transacción con *rollback*): lo que guardas en una prueba no existe en la siguiente, así que puedes usar el mismo número de cuenta en todas. **No supongas que el `id` vale 1**: la base sigue contando entre pruebas.
- Las pruebas usan las mismas aserciones de JUnit que ya conoces.

| # | Prueba | Debe comprobar |
|---|---|---|
| 1 | Guardar | Que, al guardar una cuenta nueva, su `id` ya no es `null` |
| 2 | Buscar por id | Que, después de `flush()` y `clear()`, `findById` devuelve la cuenta con su número, titular, saldo y estatus |
| 3 | Buscar por campo derivado | Que, después de `flush()` y `clear()`, `findByNumero` encuentra una cuenta existente y devuelve vacío con un número que no existe |
| 4 | Eliminar | Que, después de `deleteById` (y de `flush()` y `clear()`), `findById` devuelve vacío |

```bash
mvn test
```

**Debes ver:** `Tests run: 37, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`: las 33 de antes y tus 4. Si hiciste las dos extensiones con prueba (la 1 y la 2), 39.

Commit: `CuentaRepositoryTest con @DataJpaTest` (desde la raíz: `git add trabajo/cuentas-api`).

**Si terminas antes (opcional):**

1. **`findByTitularContainingIgnoreCase`:** guarda tres cuentas con titulares que contengan o no el texto buscado (por ejemplo, "Ana López", "Bea Ruiz" y "Joana Díaz") y comprueba que buscar `"ANA"` devuelve solo las dos que lo contienen.
2. **El número duplicado:** guarda una cuenta y, con `saveAndFlush`, otra con el mismo número. La base debe rechazarla con una `DataIntegrityViolationException` (usa `assertThrows`). ¿Podía probar esto una prueba con mocks?
3. **El SQL:** agrega temporalmente `spring.jpa.show-sql=true` a `application.properties`, corre `mvn test` y busca en la salida los `insert into cuentas` y `select`. Quita la propiedad al terminar.

## Verificación cruzada

Antes de entregar, revisa el proyecto **de tu pareja, en su computadora**, y ella el tuyo:

- [ ] `application.properties` ya no tiene `spring.autoconfigure.exclude` y sí la URL de H2 y `ddl-auto`
- [ ] `CuentaInMemoryRepository` ya no existe
- [ ] `Cuenta` tiene `@Entity`, `@Id`, `@GeneratedValue` y el constructor sin argumentos protegido
- [ ] `CuentaRepository` **extiende** `JpaRepository<Cuenta, Long>` y **ya no declara** sus cuatro métodos
- [ ] `CuentaServiceImplTest` **no tiene cambios** en el historial (`git log --stat` desde el tag `m08`)
- [ ] Las pruebas de `CuentaRepositoryTest` llaman a `flush()` y `clear()` antes de leer

## Criterios de terminado

- [ ] `mvn test` termina en `BUILD SUCCESS` con **al menos 37 pruebas**
- [ ] Las pruebas del servicio, de dominio y de `MontoUtil` **no se modificaron**
- [ ] Al arrancar, el log muestra `Found 1 JPA repository interface` y la URL `jdbc:h2:mem:cuentasdb`
- [ ] Las 14 peticiones de Postman responden como en el módulo 8
- [ ] `CuentaRepositoryTest` tiene sus cuatro pruebas y lee la base con `flush()` y `clear()`
- [ ] Hay tres commits y todo está en tu repositorio, sin carpetas `target/`

## Cómo entregar

Desde la raíz de tu repositorio, con todo en commits:

```bash
cd ~/Documents/taller-java
git status          # nothing to commit, working tree clean
git tag m09
git push origin main
git push origin m09
```

El tag **`m09`** es tu entregable del módulo y el punto de partida del módulo 10.

## Si algo falla

| Si ves… | Probablemente… | Haz esto |
|---|---|---|
| `CuentaInMemoryRepository is not abstract and does not override abstract method findByTitularContainingIgnoreCase…` | Dejaste la clase en memoria y `CuentaRepository` ya extiende `JpaRepository` | Borra `CuentaInMemoryRepository.java` (paso 2) |
| `Not a managed type: class mx.taller.cuentas.model.Cuenta` | Falta `@Entity` en `Cuenta` | Agrégala (importa `jakarta.persistence.Entity`) |
| `Parameter 0 of constructor in … CuentaServiceImpl required a bean of type '…CuentaRepository' that could not be found` al arrancar, o `No qualifying bean of type 'jakarta.persistence.EntityManagerFactory'` / `CuentaRepository` en las pruebas | Quedó la exclusión en `application.properties`: JPA sigue apagado | Borra `spring.autoconfigure.exclude` completa (paso 1) |
| `No property 'nombre' found for type 'Cuenta'` al arrancar | El nombre de un método derivado no corresponde a un atributo de `Cuenta` | Revisa que el nombre diga `findBy` + un atributo que exista (`Numero`, `Titular`) |
| La app arranca, pero aparece `HHH000182: No default (no-argument) constructor for class [...Cuenta]` en un `INFO` | Falta el constructor sin argumentos | Agrega `@NoArgsConstructor(access = AccessLevel.PROTECTED)`. Si no, falla después, al **leer**: `InstantiationException: No default constructor for entity` |
| Tus pruebas de `CuentaRepositoryTest` pasan, pero sospechas que no leen la base | No llamas a `flush()` y `clear()` antes de leer | Agrégalos: así el `findById` va a la base, no a la memoria de JPA |
| Error de importación en `DataJpaTest` o `TestEntityManager` | Importaste los paquetes de Spring Boot 3 | Usa los dos `import` de la sección del reto |
| `Using generated security password` en el log | Se perdieron las credenciales de `application.properties` al editarlo | Recupera `spring.security.user.name` y `spring.security.user.password` |
| `GET /cuentas/1` da 404 aunque abriste una cuenta | Reiniciaste la app: la base se vació | Envía la colección en orden desde la 01 |
| La respuesta dice `"saldo":5` y al consultar, `"saldo":5.00` | Es la escala de la base: dos decimales | Es correcto: `5` y `5.00` son el mismo valor |
| El JSON sale con `id` primero | El orden de los campos ahora es el de la entidad | Es correcto: para JSON el orden no importa |
| Cambiaste el código y la respuesta es la misma | Sigue corriendo la app vieja | Ctrl+C y vuelve a arrancar |
| `Port 8081 was already in use` | Otra copia de la app sigue corriendo | Detenla (Ctrl+C en su terminal) y arranca de nuevo |

## Referencias

- Libro de trabajo, módulo 9 (te lo entrega el instructor, impreso o digital): pasos detallados y ficha de repaso de Java
- Diapositivas del módulo 9 (las proyecta el instructor; te las entrega al final del taller)
