# Módulo 4 · Fundamentos de Spring Framework: inversión de control

## Objetivo

Vas a crear el primer colaborador real de `cuentas-api`: un servicio con interfaz e implementación que **Spring crea y entrega** a `InicioRunner` por constructor, en pareja y con roles que rotan. Después lo comprobarás con dos pruebas: una unitaria y una que arranca Spring.

Al terminar, tu proyecto tendrá: `NumeroCuentaService` (interfaz), `NumeroCuentaServiceImpl` (genera números de 10 dígitos), `InicioRunner` recibiendo el servicio por constructor, y las pruebas `NumeroCuentaServiceImplTest` y `NumeroCuentaServiceContextTest`.

### Cómo trabajan en pareja

Igual que en el módulo 3: cada una conserva **su propio proyecto** en su propio repositorio, pero avanzan juntas.

- La **piloto** escribe y explica en voz alta; la **copiloto** lee, pregunta y detecta errores.
- **Cada paso se hace dos veces:** primero en el equipo de la piloto; luego cambian de rol y lo hacen en el equipo de la otra.
- Si un paso es largo, el instructor avisa cuándo cambiar (cada 20-25 min).

## Punto de partida

Tu repositorio `taller-java` (rama `main`) con el tag **`m03`** y tu proyecto en `taller-java/trabajo/cuentas-api/`. Esta carpeta, `ejercicios/M04-spring-ioc/`, llega en el ZIP del módulo (`taller-java-M04.zip`); descomprímelo **dentro** de `taller-java/`.

```bash
cd ~/Documents/taller-java
git status          # solo aparece como nueva la carpeta ejercicios/M04-spring-ioc/
git log --oneline   # el commit más reciente de tu proyecto tiene el tag m03
```

Si tu proyecto no llegó al tag `m03` o no arranca con `cuentas-api iniciada`, avísale al instructor antes de empezar.

## Material base

Este módulo no trae archivos para copiar: todo el código lo escribes tú. Los comandos `mvn` se corren en la carpeta del proyecto:

```bash
cd ~/Documents/taller-java/trabajo/cuentas-api
```

## Práctica guiada: tu primer servicio

Los paquetes y los nombres tienen que quedar **exactamente** así: los usarán los módulos 5 al 10.

1. **Crea la interfaz** `NumeroCuentaService` en el paquete `mx.taller.cuentas.service` (carpeta `src/main/java/mx/taller/cuentas/service/`). Tiene un solo método: `String siguiente();`. La carpeta `service` todavía no existe: créala primero (en VS Code, clic derecho sobre `cuentas` → *New Folder*).

2. **Crea la implementación** `NumeroCuentaServiceImpl` en el paquete `mx.taller.cuentas.service.impl` (carpeta `service/impl/`; créala dentro de `service`):
   - que implemente `NumeroCuentaService`;
   - anotada con `@Service`, para que Spring la cree y la tenga en su contenedor;
   - con un atributo `AtomicLong` que arranca en **1 000 000 000** (`1_000_000_000L`);
   - que `siguiente()` devuelva el valor actual **como texto** y deje el contador una unidad más arriba. `AtomicLong` tiene un método que hace las dos cosas a la vez: búscalo con `Ctrl+Espacio` al escribir `contador.`.

3. **Pídelo por constructor en `InicioRunner`** (carpeta `config/`), **escrito a mano**:
   - un atributo `private final NumeroCuentaService numeroCuentaService;`
   - un constructor público que reciba `NumeroCuentaService` y lo asigne al atributo;
   - **sin** `@Autowired` y **sin** `@RequiredArgsConstructor` de Lombok: con un solo constructor Spring ya sabe qué hacer;
   - en `run`, después de `cuentas-api iniciada`, un segundo `log.info` con el texto `Número de cuenta de ejemplo: ` seguido del resultado de `siguiente()`.

   El tipo del atributo es la **interfaz**, no `NumeroCuentaServiceImpl`.

4. **Arranca** con `mvn spring-boot:run`.

   **Debes ver:** `cuentas-api iniciada` y, en la línea siguiente, `Número de cuenta de ejemplo: 1000000000`. Detén con Ctrl+C. Vuelve a arrancar: sale **otra vez** `1000000000`, porque el contador vive en memoria y se reinicia con cada arranque.

5. **Rompe y repara (a propósito, 5 min).** Quita `@Service` de `NumeroCuentaServiceImpl` y arranca. Lee el mensaje: `Parameter 0 of constructor in … InicioRunner required a bean of type '…NumeroCuentaService' that could not be found`. Spring avisa que **no encontró a quién entregar**. Vuelve a poner `@Service` y comprueba que arranca.

6. **Commit** desde la raíz de tu repositorio:

   ```bash
   cd ~/Documents/taller-java
   git add ejercicios/M04-spring-ioc trabajo/cuentas-api
   git status          # sin carpetas target/
   git commit -m "Agrega NumeroCuentaService e inyecta por constructor"
   ```

## Práctica autónoma: demuestra que funciona

Escribe dos clases de prueba, sin copiar de las diapositivas:

1. **`NumeroCuentaServiceImplTest`**, **unitaria**, en `src/test/java/mx/taller/cuentas/service/impl/`. **Sin Spring:** crea el objeto con `new` en un método `@BeforeEach`. Dos pruebas:
   - el número que devuelve `siguiente()` tiene **exactamente 10 dígitos** (pista: `String.matches` con la expresión regular `\d{10}`; en Java se escribe `"\\d{10}"`);
   - dos llamadas seguidas dan números **distintos y consecutivos** (pista: `Long.parseLong`).

2. **`NumeroCuentaServiceContextTest`**, **de contexto**, en `src/test/java/mx/taller/cuentas/service/`. Anotada con `@SpringBootTest`: ahora **Spring sí arranca** y crea los objetos. Dos pruebas:
   - el bean `NumeroCuentaService` **existe** (no es `null`) y es una instancia de `NumeroCuentaServiceImpl`;
   - el bean que creó Spring devuelve un número de 10 dígitos.

   Para recibir el bean en la prueba, usa un constructor de la clase de prueba **con `@Autowired`**: en las clases de prueba, JUnit lo necesita explícito.

3. Corre `mvn test` desde `trabajo/cuentas-api`.

   **Debes ver:** `Tests run: 5, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS` (1 de la prueba que generó Initializr + 2 + 2 tuyas).

4. Commit desde la raíz del repositorio (`git add trabajo/cuentas-api`): `Agrega pruebas de NumeroCuentaService`.

**Si terminas antes (opcional):** cambia `InicioRunner` para que pida el servicio **por campo** con `@Autowired` (sin constructor). Arranca y comprueba que funciona. ¿Cómo escribirías ahora una prueba que cree `InicioRunner` con `new` y le pase un servicio falso? Vuelve a la inyección por constructor al terminar; esta pregunta la retomamos en el módulo 6.

## Verificación cruzada

Antes de entregar, revisa el proyecto **de tu pareja, en su equipo**, y ella el tuyo:

- [ ] `NumeroCuentaServiceImpl` tiene `@Service` y está en `mx.taller.cuentas.service.impl`
- [ ] `InicioRunner` recibe `NumeroCuentaService` (la **interfaz**) por constructor, sin `@Autowired`
- [ ] Al arrancar aparece `Número de cuenta de ejemplo: 1000000000`
- [ ] `mvn test` dice `Tests run: 5` y `BUILD SUCCESS`

Si algo falla, corríjanlo juntas antes del tag.

## Criterios de terminado

- [ ] `NumeroCuentaService` (interfaz, paquete `service`) y `NumeroCuentaServiceImpl` (paquete `service.impl`, con `@Service`) existen con esos nombres
- [ ] `InicioRunner` pide la **interfaz** por constructor, escrito a mano, sin `@Autowired` ni Lombok para el constructor
- [ ] Al arrancar, la consola muestra `cuentas-api iniciada` y `Número de cuenta de ejemplo: 1000000000`
- [ ] `NumeroCuentaServiceImplTest` (sin Spring) y `NumeroCuentaServiceContextTest` (`@SpringBootTest`) pasan
- [ ] `mvn test` termina en `BUILD SUCCESS` con 5 pruebas
- [ ] Puedes explicar quién creó el objeto `InicioRunner` y de dónde sacó el servicio
- [ ] Tu pareja revisó tu proyecto (verificación cruzada) y tú el suyo
- [ ] Todo está en commits en tu repositorio, sin carpetas `target/`

## Cómo entregar

Desde la raíz de tu repositorio, después de tu último commit:

```bash
cd ~/Documents/taller-java
git status          # nothing to commit, working tree clean
git tag m04
git push origin main
git push origin m04
```

El tag **`m04`** es tu entregable del módulo y el punto de partida del módulo 5. En GitHub, la pestaña **Tags** muestra `m04`.

## Si algo falla

| Si ves… | Probablemente… | Haz esto |
|---|---|---|
| `required a bean of type '…NumeroCuentaService' that could not be found` | Falta `@Service` en la implementación, o la clase quedó fuera de `mx.taller.cuentas` | Revisa la anotación y el `package` de `NumeroCuentaServiceImpl` |
| `required a single bean, but 2 were found` | Hay dos clases `@Service` que implementan `NumeroCuentaService` (por ejemplo, copiaste la implementación) | Deja una sola y borra la otra |
| `No qualifying bean` en la prueba de contexto | Pides un tipo que Spring no tiene como bean (mal escrito, o sin `@Service`) | Pide `NumeroCuentaService` (interfaz) y revisa que la implementación tenga `@Service` |
| `No ParameterResolver registered for parameter` | A la clase de prueba le falta `@SpringBootTest`, o a su constructor le falta `@Autowired` | Revisa las dos: `@SpringBootTest` encima de la clase y `@Autowired` encima del constructor |
| El número tiene menos de 10 dígitos o empieza con `0` | El contador no arranca en `1_000_000_000L` | Revisa el valor inicial del `AtomicLong` |
| `Tests run: 3` en lugar de 5 | Falta una de tus dos clases de prueba o están fuera de `src/test/java` | Deben estar en `src/test/java/mx/taller/cuentas/service/` (y `service/impl/`) |
| `Port 8081 was already in use` | Otra ejecución sigue abierta | Detén la otra terminal con Ctrl+C y vuelve a arrancar |

## Referencias

- Libro de trabajo, módulo 4 (te lo entrega el instructor, impreso o digital): pasos detallados y ficha de repaso de Java
- Diapositivas del módulo 4 (las proyecta el instructor; te las entrega al final del taller)
