# Módulo 5 · Desarrollo guiado por pruebas (TDD) con JUnit 5

## Objetivo

Vas a construir la primera clase de negocio de `cuentas-api`, **`Cuenta`**, con el ciclo **rojo → verde → refactor**: primero escribes una prueba que falla, luego el código mínimo que la hace pasar y después mejoras el código sin romper las pruebas. Trabajas en pareja con **rotación obligatoria** de roles.

Al terminar, tu proyecto tendrá: `model/Cuenta` (crear, abonar, cargar, bloquear y desbloquear), `enums/EstatusCuenta`, `util/MontoUtil`, cinco excepciones en `exception/` y las pruebas `CuentaTest` y `MontoUtilTest`. Y un **historial de commits** que muestra que cada prueba se escribió antes que su código.

### Cómo trabajan en pareja (hoy es estricto)

Cada una conserva **su propio proyecto**, pero hoy la rotación es **obligatoria en cada ciclo**:

- **La copiloto dice en voz alta qué prueba sigue y qué debe pasar**; la piloto la escribe y la corre (rojo).
- **Cambian de rol** y la nueva piloto escribe el código mínimo para pasar a verde.
- **Cada ciclo se hace dos veces:** primero en la computadora de una y luego en la de la otra, con los roles cambiados. Así cada una tiene su historial completo.
- **Ciclos 1 a 5:** repitan cada ciclo en la otra computadora antes de pasar al siguiente. **Ciclos 6 a 13 (después del receso):** avancen completo en una computadora, rotando rol en cada ciclo, y repitan en la otra solo con el tiempo que quede.

## Punto de partida

Tu repositorio `taller-java` (rama `main`) con el tag **`m04`** y tu proyecto en `taller-java/trabajo/cuentas-api/`, con 5 pruebas en verde. Esta carpeta, `ejercicios/M05-tdd/`, llega en el ZIP del módulo (`taller-java-M05.zip`); descomprímelo **dentro** de `taller-java/`.

```bash
cd ~/Documents/taller-java
git status          # solo aparece como nueva la carpeta ejercicios/M05-tdd/
git log --oneline   # el commit más reciente de tu proyecto tiene el tag m04
```

Guarda el material base en un commit para que el `git status` final quede limpio: `git add ejercicios/M05-tdd` y `git commit -m "Material base del M05"`.

Si tu proyecto no llegó al tag `m04`, avísale al instructor antes de empezar.

## Material base

Este módulo no trae archivos para copiar: todo el código lo escribes tú, prueba por prueba. Los comandos `mvn` se corren en la carpeta del proyecto:

```bash
cd ~/Documents/taller-java/trabajo/cuentas-api
```

## Cómo se hace un ciclo

1. **Rojo.** Escribe **una** prueba en `CuentaTest` y córrela. Debe fallar: en Java, "no compila" (la clase o el método no existen) también es rojo. Usa `Ctrl+.` sobre lo que salga en rojo para que VS Code cree la clase, el constructor y los métodos vacíos (si la prueba usa una excepción nueva, créala también aquí: extiende su padre y lleva un constructor con el mensaje), y vuelve a correr: ahora compila y falla la aserción. Ese es el rojo que se commitea.
2. **Commit del rojo:** `git add trabajo/cuentas-api` y `git commit -m "Rojo ciclo N: <nombre>"`.
3. **Verde.** Escribe el **mínimo** código que hace pasar esa prueba, sin adelantarte a la siguiente. Corre **todas** las pruebas de la clase.
4. **Commit del verde:** `git add trabajo/cuentas-api` y `git commit -m "Verde ciclo N: <nombre>"`.
5. **Refactor** (solo si hay algo que mejorar): cambia el código **sin cambiar lo que hace**, con todo en verde.

Para correr las pruebas usa la vista *Testing* de VS Code (el triángulo junto a la clase o al método) o, desde la carpeta del proyecto:

```bash
mvn test -Dtest=CuentaTest
```

Los commits se hacen desde la raíz del repositorio (`cd ~/Documents/taller-java`, `git add trabajo/cuentas-api`). Un commit en rojo es normal hoy: es la evidencia de que la prueba fue primero.

## Reglas de negocio de hoy

| # | Regla | Excepción |
|---|---|---|
| R1 | El titular es obligatorio (ni vacío ni nulo) y el saldo inicial no puede ser negativo | `DatoInvalidoException` (titular) / `MontoInvalidoException` (saldo inicial) |
| R2 | `abonar` y `cargar` solo aceptan montos mayores que cero | `MontoInvalidoException` |
| R3 | `cargar` no puede dejar el saldo negativo | `SaldoInsuficienteException` |
| R4 | Una cuenta `BLOQUEADA` no acepta abonos ni cargos | `CuentaBloqueadaException` |

Todas las excepciones van en el paquete `mx.taller.cuentas.exception`, son **no comprobadas** y forman esta jerarquía:

```text
RuntimeException
└── ReglaNegocioException
    ├── DatoInvalidoException
    │   └── MontoInvalidoException
    ├── SaldoInsuficienteException
    └── CuentaBloqueadaException
```

Cada una tiene un solo constructor que recibe el mensaje (`String mensaje`) y lo pasa con `super(mensaje)`.

## Práctica guiada: ciclos 1 a 8 y refactor

Crea `CuentaTest` en `src/test/java/mx/taller/cuentas/model/` (carpeta `model`; créala si no existe). Prepara en un `@BeforeEach` una cuenta `new Cuenta("1000000000", "Ana López", new BigDecimal("100.00"))`. `Cuenta` va en `src/main/java/mx/taller/cuentas/model/`.

| Ciclo | Prueba (lo que debe pasar) | Qué escribes para pasar a verde |
|---|---|---|
| 1 | Una cuenta nueva guarda número, titular y saldo inicial, y su `id` es `null` (usa `assertAll`) | `Cuenta` con el constructor `Cuenta(String numero, String titular, BigDecimal saldoInicial)`, `@Getter` de Lombok y los atributos `id`, `numero`, `titular`, `saldo`; `setId(Long id)` escrito a mano |
| 2 | Titular vacío (`"  "`) o nulo → `DatoInvalidoException` | `ReglaNegocioException` y `DatoInvalidoException`; validación en el constructor |
| 3 | Saldo inicial negativo → `MontoInvalidoException` | `MontoInvalidoException` (extiende `DatoInvalidoException`); validación en el constructor |
| 4 | `abonar(50.00)` deja el saldo en `150.00` | `abonar(BigDecimal monto)` |
| 5 | `abonar` de cero o negativo → `MontoInvalidoException`, y el saldo no cambia | Validación del monto en `abonar` |
| 6 | `cargar(30.00)` deja el saldo en `70.00` | `cargar(BigDecimal monto)` |
| 7 | `cargar` de cero o negativo → `MontoInvalidoException`, y el saldo no cambia | Validación del monto en `cargar` (sí, se repite: el refactor la quita) |
| R | **Refactor:** `MontoUtilTest` en `src/test/java/mx/taller/cuentas/util/` (3 pruebas: un monto positivo no lanza nada con `assertDoesNotThrow`; cero, negativo y nulo lanzan `MontoInvalidoException`; `MontoInvalidoException` es un `DatoInvalidoException`) | `MontoUtil` en `util/`, clase `final` con constructor privado y `public static void validarPositivo(BigDecimal monto)`; `abonar` y `cargar` la llaman. Las pruebas de `CuentaTest` siguen en verde **sin cambiar** |
| 8 | `cargar(100.01)` con saldo `100.00` → `SaldoInsuficienteException`, y el saldo no cambia | `SaldoInsuficienteException`; la regla en `cargar` |

Compara importes con `compareTo`, nunca con `equals` (pista: una ayuda privada en la prueba, como `assertSaldo("150.00")`, te ahorra repetirlo). Ponle a cada prueba un `@DisplayName` que diga la regla en español.

Commits del refactor: `Rojo refactor: MontoUtil valida montos` (con `MontoUtilTest` en rojo) y `Refactor: Cuenta usa MontoUtil` (todo en verde).

## Práctica autónoma: estatus y R4 (ciclos 9 a 13)

Sin ayuda directa del instructor: tu pareja decide la siguiente prueba y la dice en voz alta.

| Ciclo | Prueba (lo que debe pasar) |
|---|---|
| 9 | Toda cuenta nueva nace `ACTIVA` (`EstatusCuenta` en `src/main/java/mx/taller/cuentas/enums/`, con `ACTIVA` y `BLOQUEADA`) |
| 10 | `bloquear()` deja la cuenta `BLOQUEADA` |
| 11 | `desbloquear()` la devuelve a `ACTIVA` |
| 12 | Una cuenta bloqueada no acepta abonos → `CuentaBloqueadaException`, y el saldo no cambia |
| 13 | Una cuenta bloqueada no acepta cargos → `CuentaBloqueadaException`, y el saldo no cambia |

Después del ciclo 13 corre todo el proyecto:

```bash
mvn test
```

**Debes ver:** `Tests run: 21, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS` (5 del módulo 4 + 13 de `CuentaTest` + 3 de `MontoUtilTest`). Si escribiste más pruebas, el total será mayor: está bien.

**Si terminas antes (opcional):** agrega un ciclo de frontera: cargar **exactamente** el saldo lo deja en cero. ¿Pasó en verde desde el principio? Escríbelo en el mensaje del commit ("Frontera: cargar todo el saldo, verde desde el inicio"): una prueba que nace en verde no guía el código, pero protege el comportamiento.

## Verificación cruzada

Antes de entregar, revisa el proyecto **de tu pareja, en su equipo**, y ella el tuyo:

- [ ] `git log --oneline` muestra un "Rojo" antes de cada "Verde"
- [ ] `mvn test` dice `Tests run: 21` (o más) y `BUILD SUCCESS`
- [ ] Las excepciones extienden `ReglaNegocioException`, y `MontoInvalidoException` extiende `DatoInvalidoException`
- [ ] `abonar` y `cargar` validan el monto con `MontoUtil` (no repiten la validación)

Si algo falla, corríjanlo juntas antes del tag.

## Criterios de terminado

- [ ] `Cuenta` (en `model`), `EstatusCuenta` (en `enums`), `MontoUtil` (en `util`) y las cinco excepciones (en `exception`) existen con esos nombres
- [ ] R1 a R4 tienen al menos una prueba cada una, y las operaciones rechazadas no cambian el saldo
- [ ] `CuentaTest` usa `@BeforeEach`, `@DisplayName`, `assertEquals`, `assertThrows` y `assertAll`
- [ ] `mvn test` termina en `BUILD SUCCESS` con 21 pruebas o más
- [ ] Tu historial muestra la prueba antes que el código en cada ciclo
- [ ] Rotaron roles en cada ciclo y revisaste el proyecto de tu pareja
- [ ] Todo está en commits en tu repositorio, sin carpetas `target/`

## Cómo entregar

Desde la raíz de tu repositorio, con el último ciclo en verde:

```bash
cd ~/Documents/taller-java
git status          # nothing to commit, working tree clean
git tag m05
git push origin main
git push origin m05
```

El tag **`m05`** es tu entregable del módulo y el punto de partida del módulo 6. En GitHub, la pestaña **Tags** muestra `m05`.

## Si algo falla

| Si ves… | Probablemente… | Haz esto |
|---|---|---|
| `Cuenta cannot be resolved to a type` (en VS Code) o `cannot find symbol` (en `mvn`) | Es el rojo del ciclo 1: la clase aún no existe | `Ctrl+.` → *Create class 'Cuenta'*, en el paquete `mx.taller.cuentas.model` |
| `expected: <150> but was: <150.00>` o un `assertEquals` de importes que falla con el mismo número | Comparaste `BigDecimal` con `equals` | Compara con `compareTo` (vale `0` si son iguales) |
| `Expected … DatoInvalidoException to be thrown, but nothing was thrown` | El constructor todavía no valida | Es el rojo esperado: escribe la validación |
| `Unhandled exception type …` (en VS Code) o `unreported exception …; must be caught or declared to be thrown` (en `mvn`) | Tu excepción extiende `Exception` (comprobada) | Debe extender `ReglaNegocioException`, que extiende `RuntimeException` |
| `Implicit super constructor … is undefined` (en VS Code) o `constructor … cannot be applied to given types` (en `mvn`) | La excepción no tiene el constructor que llama a `super(mensaje)` | Agrega `public XException(String mensaje) { super(mensaje); }` |
| `mvn test` dice `BUILD FAILURE` mientras estás en rojo | Normal: hay una prueba fallando | Corre solo la clase con `mvn test -Dtest=CuentaTest` o desde la vista *Testing* |
| El total no es 21 | Faltan pruebas o alguna está en otra carpeta | `CuentaTest` en `src/test/java/mx/taller/cuentas/model/` y `MontoUtilTest` en `…/util/` |
| `log` o `getSaldo()` en rojo | Falta el `import` de Lombok o de la clase | `Ctrl+.` sobre lo que salga en rojo |

## Referencias

- Libro de trabajo, módulo 5 (te lo entrega el instructor, impreso o digital): pasos detallados y ficha de repaso de Java
- Diapositivas del módulo 5 (las proyecta el instructor; te las entrega al final del taller)
