# Módulo 6 · Pruebas con dobles de prueba (Mockito) e introducción a APIs

## Objetivo

Vas a construir el **servicio de cuentas**, `CuentaServiceImpl`: abre, consulta, lista, actualiza el titular y cierra cuentas, aplicando las reglas R5 y R6. Lo construyes con TDD, como en el módulo 5, pero ahora la clase que pruebas **depende de otras dos** (el repositorio y el generador de números). En la prueba las reemplazas por **dobles** de Mockito, así que pruebas el servicio **sin base de datos**.

Al terminar, tu proyecto tendrá: `CuentaServiceImpl` completo, `Cuenta.actualizarTitular`, tres excepciones nuevas y `CuentaServiceImplTest` con 10 pruebas. Y, como en el módulo 5, un historial que muestra cada prueba antes que su código.

### Cómo trabajan en pareja

La misma regla del módulo 5. Cada una conserva **su propio proyecto**:

- **En tu computadora:** tu pareja es la copiloto y dice la prueba; tú pilotas el rojo. Cambian y tu pareja escribe el verde en tu teclado.
- **En la computadora de tu pareja:** al revés.
- En la práctica guiada (P1 a P4), terminan una prueba en una computadora y **la repiten en la otra** antes de pasar a la siguiente.
- En la práctica autónoma, avanzan completo en una computadora (rotando rol en cada prueba) y repiten en la otra solo con el tiempo que quede.

## Punto de partida

Tu repositorio `taller-java` (rama `main`) con el tag **`m05`** y tu proyecto en `taller-java/trabajo/cuentas-api/`, con 21 pruebas en verde. Esta carpeta, `ejercicios/M06-mockito/`, llega en el ZIP del módulo (`taller-java-M06.zip`); descomprímelo **dentro** de `taller-java/`.

```bash
cd ~/Documents/taller-java
git status          # solo aparece como nueva la carpeta ejercicios/M06-mockito/
git log --oneline   # el commit más reciente de tu proyecto tiene el tag m05
```

Si tu proyecto no llegó al tag `m05`, avísale al instructor antes de empezar.

## Material base

Estos archivos **no se escriben en clase**: los copias a tu proyecto, en la misma ruta.

| Archivo de esta carpeta | Qué es | Cópialo a `trabajo/cuentas-api/…` |
|---|---|---|
| `src/main/java/mx/taller/cuentas/repository/CuentaRepository.java` | Interfaz del repositorio: `save`, `findById` (devuelve `Optional`), `findAll`, `deleteById` | misma ruta |
| `src/main/java/mx/taller/cuentas/repository/CuentaInMemoryRepository.java` | Implementación en memoria (`ConcurrentHashMap`); asigna el `id` con `setId` al guardar. Se elimina en el módulo 9 | misma ruta |
| `src/main/java/mx/taller/cuentas/service/CuentaService.java` | Interfaz del servicio con las cinco operaciones | misma ruta |
| `src/main/java/mx/taller/cuentas/service/impl/CuentaServiceImpl.java` | **Esqueleto:** cada método lanza `UnsupportedOperationException("Pendiente: …")` | misma ruta |
| `src/test/java/mx/taller/cuentas/service/impl/CuentaServiceImplTest.java` | **Esqueleto vacío** de la clase de prueba | misma ruta |

Cópialos con el explorador de archivos (o en VS Code, arrastrando la carpeta `src` de este ejercicio sobre la de tu proyecto: las carpetas se combinan). Después comprueba y guarda el material base en un commit:

```bash
cd ~/Documents/taller-java/trabajo/cuentas-api
mvn test            # Tests run: 21, BUILD SUCCESS: el esqueleto no rompe nada
cd ~/Documents/taller-java
git add ejercicios/M06-mockito trabajo/cuentas-api
git commit -m "Material base del M06"
```

## Reglas de negocio de hoy

| # | Regla | Excepción |
|---|---|---|
| R5 | Consultar, actualizar o cerrar una cuenta que no existe | `CuentaNoEncontradaException` |
| R6 | No se puede cerrar una cuenta con saldo mayor que cero | `CuentaConSaldoException` |

Las excepciones nuevas van en `mx.taller.cuentas.exception`, junto a las del módulo 5:

```text
ReglaNegocioException                       (módulo 5)
├── …las cuatro del módulo 5
├── CuentaConSaldoException                 (nueva)
└── RecursoNoEncontradoException            (nueva)
    └── CuentaNoEncontradaException         (nueva)
```

- `RecursoNoEncontradoException` y `CuentaConSaldoException` reciben el mensaje (`String mensaje`) y lo pasan con `super(mensaje)`.
- `CuentaNoEncontradaException` recibe el id (`Long id`) y arma el mensaje: `super("No existe la cuenta con id " + id)`.

## Cómo se hace cada prueba

Igual que un ciclo del módulo 5, con dos commits:

1. **Rojo.** Escribe **una** prueba en `CuentaServiceImplTest` (con su `@DisplayName`) y córrela con `mvn test -Dtest=CuentaServiceImplTest` o desde la vista *Testing*. Si usa una excepción nueva, créala en este paso para que compile. Debe fallar: con el esqueleto verás `UnsupportedOperationException: Pendiente: …`, y después, un mensaje de aserción o de `verify`.
2. **Commit del rojo:** `git add trabajo/cuentas-api` y `git commit -m "Rojo PN: <nombre>"`.
3. **Verde.** La otra escribe el **mínimo** código en `CuentaServiceImpl` para pasar esa prueba. Corre todas las de la clase.
4. **Commit del verde:** `git add trabajo/cuentas-api` y `git commit -m "Verde PN: <nombre>"`.

Los commits se hacen desde la raíz del repositorio (`cd ~/Documents/taller-java`).

## Práctica guiada: abrir, consultar y listar (P1 a P4)

Prepara la clase de prueba como en la demo:

- `@ExtendWith(MockitoExtension.class)` sobre la clase;
- `@Mock private CuentaRepository cuentaRepository;` y `@Mock private NumeroCuentaService numeroCuentaService;`
- `@InjectMocks private CuentaServiceImpl cuentaService;`

| Prueba | Lo que debe pasar | Lo mínimo para el verde |
|---|---|---|
| P1 | `abrir("Ana López", 100.00)` pide el número a `NumeroCuentaService`, crea la cuenta y la guarda. Simula `siguiente()` con `thenReturn("1000000000")` y `save` con `when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(…)` que le pone `setId(1L)` a la cuenta y la devuelve. Verifica `id`, número y titular (`assertAll`) y `verify` de `siguiente()` y de `save` | Dos atributos `private final` (las **interfaces**) y el constructor que los recibe, escrito a mano; `abrir` crea la `Cuenta` con el número y la guarda |
| P2 | `consultar(1L)` devuelve la cuenta que da `findById` (`thenReturn(Optional.of(cuenta))`; `assertSame`) | `consultar` busca en el repositorio |
| P3 (R5) | `consultar(99L)` con `findById` vacío (`Optional.empty()`) lanza `CuentaNoEncontradaException` | Las dos excepciones nuevas (en el rojo) y `orElseThrow` con una lambda que crea la excepción |
| P4 | `listar()` devuelve las cuentas que da `findAll` (`List.of(…)` con dos cuentas; tamaño 2) | `listar` devuelve `findAll()` |

Para armar una cuenta "ya guardada" en una prueba, crea la `Cuenta` y llama a `setId(1L)`.

## Práctica autónoma: actualizar y cerrar (ciclos 14 y 15, P5 a P10)

Sin ayuda directa del instructor: tu pareja decide la siguiente prueba y la dice en voz alta.

**Primero, en `CuentaTest`** (como en el módulo 5):

| Ciclo | Prueba |
|---|---|
| 14 | `actualizarTitular("Ana María López")` cambia el titular |
| 15 (R1) | `actualizarTitular` con titular vacío o nulo → `DatoInvalidoException`, y el titular no cambia. En el verde, **extrae** la validación del titular del constructor a un método privado y haz que la usen el constructor y `actualizarTitular` |

**Después, en `CuentaServiceImplTest`:**

| Prueba | Lo que debe pasar |
|---|---|
| P5 (R5) | `actualizarTitular(99L, …)` de una cuenta inexistente lanza `CuentaNoEncontradaException` y `save` **nunca** se invoca (`verify(…, never())`) |
| P6 | `actualizarTitular(1L, "Ana María López")` cambia el titular de la cuenta y la guarda (`verify` de `save`) |
| P7 (R5) | `cerrar(99L)` de una cuenta inexistente lanza `CuentaNoEncontradaException` y `deleteById` nunca se invoca (usa `anyLong()`) |
| P8 | `cerrar(1L)` de una cuenta con saldo `0.00` la borra (`verify(cuentaRepository).deleteById(1L)`) |
| P9 (R6) | `cerrar(1L)` de una cuenta con saldo `100.00` lanza `CuentaConSaldoException` y `deleteById` nunca se invoca |
| P10 | Si el repositorio falla al borrar, la excepción llega a quien llamó. `deleteById` es `void`: simula la falla con `doThrow(…).when(…)`, lanzando una `IllegalStateException` |

El orden importa: P5 va **antes** que P6 y P7 antes que P8, para que cada una tenga su rojo. **P10 nace en verde**: el servicio ya deja pasar la excepción. No guía código nuevo, pero protege el comportamiento. Haz un solo commit: `Protección P10: falla del repositorio (verde desde el inicio)`.

Al terminar corre todo el proyecto:

```bash
mvn test
```

**Debes ver:** `Tests run: 33, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS` (5 del módulo 4 + 15 de `CuentaTest` + 3 de `MontoUtilTest` + 10 de `CuentaServiceImplTest`). Si escribiste más pruebas, el total será mayor: está bien.

Y comprueba que la aplicación sigue arrancando con `mvn spring-boot:run`: `cuentas-api iniciada` y el número de ejemplo. Detén con Ctrl+C.

**Si terminas antes (opcional):** agrega al servicio `abonar(id, monto)` y `cargar(id, monto)`, con sus pruebas: consultan la cuenta, llaman a la operación de `Cuenta` y guardan. ¿Qué pasa con `save` si el monto es inválido?

## Verificación cruzada

Antes de entregar, revisa el proyecto **de tu pareja, en su computadora**, y ella el tuyo:

- [ ] `git log --oneline` muestra un "Rojo" antes de cada "Verde"
- [ ] `CuentaServiceImpl` recibe **interfaces** por constructor, no `CuentaInMemoryRepository`
- [ ] Ninguna prueba de `CuentaServiceImplTest` usa `new CuentaInMemoryRepository()` ni arranca Spring
- [ ] `mvn test` dice `Tests run: 33` (o más) y `BUILD SUCCESS`

## Criterios de terminado

- [ ] `CuentaServiceImpl` implementa las cinco operaciones con R5 y R6
- [ ] `Cuenta.actualizarTitular` reutiliza la validación del titular (R1)
- [ ] Las tres excepciones nuevas existen en `exception` con la jerarquía de arriba
- [ ] `CuentaServiceImplTest` usa `@ExtendWith(MockitoExtension.class)`, `@Mock`, `@InjectMocks`, `when`/`thenReturn`, `thenAnswer`, `doThrow`, `verify` y `never()`
- [ ] Cuando falla una regla, la prueba verifica que `save` o `deleteById` **no** se invocaron
- [ ] `mvn test` termina en `BUILD SUCCESS` con 33 pruebas o más y la aplicación arranca
- [ ] Tu historial muestra la prueba antes que el código
- [ ] Todo está en commits en tu repositorio, sin carpetas `target/`

## Cómo entregar

Desde la raíz de tu repositorio, con la última prueba en verde:

```bash
cd ~/Documents/taller-java
git status          # nothing to commit, working tree clean
git tag m06
git push origin main
git push origin m06
```

El tag va sobre un commit en verde. Si no terminaste y tu último commit es un "Rojo", busca el último "Verde" con `git log --oneline` y usa `git tag m06 <hash>`.

El tag **`m06`** es tu entregable del módulo y el punto de partida del módulo 7.

## Si algo falla

| Si ves… | Probablemente… | Haz esto |
|---|---|---|
| `UnsupportedOperationException: Pendiente: abrir` | Es el rojo esperado: el método del esqueleto aún no hace nada | Escribe el verde |
| `NullPointerException` al llamar a `cuentaRepository` dentro del servicio | Falta `@ExtendWith(MockitoExtension.class)`, o el servicio no recibe las dependencias por constructor | Revisa la anotación de la clase y el constructor de `CuentaServiceImpl` |
| `Wanted but not invoked: cuentaRepository.save(…)` | El servicio no llamó a `save` | Revisa el verde: falta guardar |
| `Never wanted here: … deleteById` | El servicio borró aunque la regla falló | La validación debe ir **antes** de `deleteById` |
| `UnnecessaryStubbingException` | Preparaste un `when(…)` que la prueba no usa | Quita ese `when`, o revisa si el servicio debía llamarlo |
| `abrir` devuelve `null` en la prueba | No simulaste `save`: un doble devuelve `null` por defecto | Agrega el `when(cuentaRepository.save(any(Cuenta.class))).thenAnswer(…)` |
| Error de compilación en `when(cuentaRepository.deleteById(…))` | `deleteById` es `void` | Usa `doThrow(…).when(cuentaRepository).deleteById(…)` |
| Aviso `Mockito is currently self-attaching…` o `A Java agent has been loaded dynamically` | Es un aviso de Mockito y de la JVM, no un error | Ignóralo: las pruebas corren igual |
| `Parameter 0 of constructor in … CuentaServiceImpl required a bean of type '…CuentaRepository'` al arrancar | Falta `CuentaInMemoryRepository` (o su `@Repository`) | Copia el material base completo |
| El total no es 33 | Faltan pruebas o alguna está en otra carpeta | `CuentaServiceImplTest` en `src/test/java/mx/taller/cuentas/service/impl/` |

## Referencias

- Libro de trabajo, módulo 6 (te lo entrega el instructor, impreso o digital): pasos detallados y ficha de repaso de Java
- Diapositivas del módulo 6 (las proyecta el instructor; te las entrega al final del taller)
