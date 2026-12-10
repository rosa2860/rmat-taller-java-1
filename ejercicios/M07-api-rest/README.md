# Módulo 7 · Construcción de API REST con JAX-RS b(Jersey)

## Objetivo

Vas a exponer el servicio de cuentas del módulo 6 como una **API REST con Jersey**: un recurso con cinco endpoints (listar, consultar, abrir, actualizar el titular y cerrar), con los códigos HTTP correctos y un cuerpo de error uniforme. Cada endpoint lo pruebas en **Postman** apenas lo escribes, y al final guardas la colección en tu repositorio.

Al terminar, tu proyecto tendrá: `config/JerseyConfig`, `resource/CuentaResource`, dos mappers en `exception/mapper` y la colección `postman/cuentas-api.postman_collection.json` con 12 pebticiones.

### Cómo trabajan en pareja

Cada una conserva **su propio proyecto** y **su propio Postman**:

- **En tu computadora:** tú pilotas (escribes el código y envías la petición); tu pareja es la copiloto (dice qué sigue y revisa).  
- **En la computadora de tu pareja:** al revés.  
- Terminan un endpoint en una computadora y **lo repiten en la otra** antes de pasar al siguiente.

## Punto de partida

Tu repositorio `taller-java` (rama `main`) con el tag **`m06`** y tu proyecto en `taller-java/trabajo/cuentas-api/`, con 33 pruebas en verde. Esta carpeta, `ejercicios/M07-api-rest/`, llega en el ZIP del módulo (`taller-java-M07.zip`); descomprímelo **dentro** de `taller-java/`.

```sh
cd ~/Documents/taller-java
git status          # solo aparece como nueva la carpeta ejercicios/M07-api-rest/
git log --oneline   # el commit más reciente de tu proyecto tiene el tag m06
```

Si tu proyecto no llegó al tag `m06`, avísale al instructor antes de empezar.

## Material base

Estos archivos **no se escriben en clase**: los copias a tu proyecto, en la misma ruta.

| Archivo de esta carpeta | Qué es | Cópialo a `trabajo/cuentas-api/…` |
| :---- | :---- | :---- |
| `src/main/java/mx/taller/cuentas/dto/CuentaRequestDto.java` | Cuerpo de `POST` y `PUT`: `titular` y `saldoInicial` (en `PUT` solo se usa `titular`) | misma ruta |
| `src/main/java/mx/taller/cuentas/dto/OperacionRequestDto.java` | Cuerpo de abonos y cargos: `monto` (solo para el opcional) | misma ruta |
| `src/main/java/mx/taller/cuentas/dto/ErrorDto.java` | Cuerpo de error: `codigo` y `mensaje`. Su método `ErrorDto.codigoDe(ex)` convierte el nombre de la excepción en el código: `CuentaConSaldoException` → `CUENTA_CON_SALDO` | misma ruta |
| `postman/cuentas-api.postman_collection.json` | Colección de Postman vacía, con la variable `baseUrl` \= `http://localhost:8081` | misma ruta |

Cópialos con el explorador de archivos (o en VS Code, arrastrando las carpetas `src` y `postman` de este ejercicio sobre tu proyecto: las carpetas se combinan).

**Importa la colección en Postman:** en tu workspace **Taller Java**, **Import** → elige `trabajo/cuentas-api/postman/cuentas-api.postman_collection.json`. Aparece la colección **cuentas-api**, sin peticiones; en su pestaña **Variables** está `baseUrl`.

Comprueba y guarda el material base en un commit:

```sh
cd ~/Documents/taller-java/trabajo/cuentas-api
mvn test            # Tests run: 33, BUILD SUCCESS: el material base no rompe nada
cd ~/Documents/taller-java
git add ejercicios/M07-api-rest trabajo/cuentas-api
git commit -m "Material base del M07"
```

## Arrancar, probar y detener

Desde `trabajo/cuentas-api`:

```sh
mvn spring-boot:run
```

**Debes ver:** `Tomcat started on port 8081` y `cuentas-api iniciada`. Con la app corriendo, envía la petición en Postman. Para detenerla: **Ctrl+C** en la terminal.

Java no recarga solo: **después de cada cambio en el código, detén la app y vuelve a arrancarla**. Las cuentas viven en memoria, así que al reiniciar desaparecen y los ids vuelven a empezar en 1: por eso la colección se envía **en orden**, de la 01 en adelante.

## Cómo se hace cada endpoint

1. **Código** del endpoint en `CuentaResource` (y su mapper, si lo pide).  
2. **Registro:** toda clase nueva de Jersey (recurso o mapper) lleva su línea `register(...)` en `JerseyConfig`.  
3. **Arranca** la app y **prueba** en Postman: guarda cada petición en la colección **cuentas-api** con el nombre de la tabla.  
4. **Commit** con la ruta del endpoint (por ejemplo, `GET /cuentas/{id} con 404`). Los commits se hacen desde la raíz del repositorio (`cd ~/Documents/taller-java`).  
5. **Repítelo en la otra computadora**, con los roles al revés.

En Postman, para `POST` y `PUT`: pestaña **Body** → **raw** → **JSON** (no *Text*).

## Práctica guiada: listar, consultar y abrir

**Paso 1 · Replica la demo: `GET /cuentas`.**

- `config/JerseyConfig`: clase con `@Configuration` y un método `@Bean` que devuelve un `ResourceConfig` con `register(CuentaResource.class)`.  
- `resource/CuentaResource`: `@Component`, `@Path("/cuentas")`, `@Produces` y `@Consumes` con `MediaType.APPLICATION_JSON`; recibe **la interfaz** `CuentaService` por constructor (escrito a mano, como en el módulo 4); método `listar()` con `@GET`.  
- Commit: `GET /cuentas: listar`.

**Paso 2 · `GET /cuentas/{id}` y el 404\.**

- Método `consultar` con `@GET`, `@Path("/{id}")` y el parámetro `@PathParam("id") Long id`; responde con `Response.ok(...)` y lo que devuelve el servicio.  
- Prueba la **99**: verás **500** en HTML. Es esperado: todavía no hay mapper.  
- `exception/mapper/RecursoNoEncontradoExceptionMapper`: `@Provider`, implementa `ExceptionMapper<RecursoNoEncontradoException>`; responde **404** (`Response.Status.NOT_FOUND`), tipo JSON, con un `ErrorDto` de código `NO_ENCONTRADO` y el mensaje de la excepción. **Regístralo.**  
- Commit: `GET /cuentas/{id} con 404`.

**Paso 3 · `POST /cuentas` y el 400\.**

- Método `abrir` con `@POST`; recibe un `CuentaRequestDto` (el parámetro sin anotación es el cuerpo) y llama al servicio con su titular y su saldo inicial.  
- Responde **201** con `Response.created(...)`: la URI se arma con `URI.create` y `/cuentas/` más el `id` de la cuenta nueva; la cuenta va como `entity`.  
- Prueba un titular vacío: **500** en HTML.  
- `exception/mapper/ReglaNegocioExceptionMapper`: implementa `ExceptionMapper<ReglaNegocioException>`; responde **400** si la excepción es un `DatoInvalidoException` (usa `instanceof`) y **409** en cualquier otro caso; el código del `ErrorDto` es `ErrorDto.codigoDe(ex)`. **Regístralo.**  
- Commit: `POST /cuentas con 201 y 400`.

| Petición en Postman | Envía | Debe responder |
| :---- | :---- | :---- |
| `01 Listar cuentas` | `GET {{baseUrl}}/cuentas` | 200 y un arreglo (vacío al arrancar) |
| `02 Abrir cuenta con saldo` | `POST {{baseUrl}}/cuentas` con `{ "titular": "Ana López", "saldoInicial": 100.00 }` | 201, cabecera `Location: http://localhost:8081/cuentas/1` y la cuenta |
| `03 Abrir cuenta sin saldo` | `POST` con `{ "titular": "Bea Ruiz", "saldoInicial": 0 }` | 201 y `Location` `…/cuentas/2` |
| `04 Abrir con titular vacío` | `POST` con `{ "titular": "", "saldoInicial": 50 }` | 400 y `"codigo": "DATO_INVALIDO"` |
| `05 Consultar cuenta 1` | `GET {{baseUrl}}/cuentas/1` | 200 y la cuenta 1 |
| `06 Consultar cuenta inexistente` | `GET {{baseUrl}}/cuentas/99` | 404 y `"codigo": "NO_ENCONTRADO"` |

## Práctica autónoma: actualizar y cerrar

Sin ayuda directa del instructor: tu pareja decide qué sigue y lo dice en voz alta.

- **`PUT /cuentas/{id}`:** método `actualizarTitular` con `@PUT`, el id y un `CuentaRequestDto` (solo usa su titular); responde 200 con la cuenta. Commit: `PUT /cuentas/{id} con 400 y 404`.  
- **`DELETE /cuentas/{id}`:** método `cerrar` con `@DELETE` y el id; responde **204** con `Response.noContent()`. Commit: `DELETE /cuentas/{id} con 404 y 409`.

No necesitas mappers nuevos: los dos que tienes ya traducen todas las excepciones del servicio.

| Petición en Postman | Envía | Debe responder |
| :---- | :---- | :---- |
| `07 Actualizar titular` | `PUT {{baseUrl}}/cuentas/1` con `{ "titular": "Ana María López" }` | 200 y la cuenta con el titular nuevo |
| `08 Actualizar con titular vacío` | `PUT {{baseUrl}}/cuentas/1` con `{ "titular": "  " }` | 400 y `"codigo": "DATO_INVALIDO"` |
| `09 Actualizar cuenta inexistente` | `PUT {{baseUrl}}/cuentas/99` con un titular | 404 y `"codigo": "NO_ENCONTRADO"` |
| `10 Cerrar cuenta con saldo` | `DELETE {{baseUrl}}/cuentas/1` | 409 y `"codigo": "CUENTA_CON_SALDO"` |
| `11 Cerrar cuenta sin saldo` | `DELETE {{baseUrl}}/cuentas/2` | 204, sin cuerpo |
| `12 Cerrar cuenta inexistente` | `DELETE {{baseUrl}}/cuentas/99` | 404 y `"codigo": "NO_ENCONTRADO"` |

Al terminar, **reinicia la app y envía las 12 peticiones en orden**: todas deben responder lo de las tablas, y cada error, con un `ErrorDto` en JSON (nunca HTML). Además:

```sh
mvn test
```

**Debes ver:** `Tests run: 33, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`. Hoy no hay pruebas nuevas.

**Si terminas antes (opcional):** si en el módulo 6 agregaste `abonar` y `cargar` al servicio, expónlos como `POST /cuentas/{id}/abonos` y `POST /cuentas/{id}/cargos`, con un `OperacionRequestDto` (`{ "monto": 50 }`) y respuesta 200 con la cuenta. ¿Qué código responde un cargo mayor que el saldo?

## Guarda la colección en tu repositorio

1. En Postman, en la colección **cuentas-api**: menú **···** → **Export** → **Collection v2.1**.  
2. Guárdala en `trabajo/cuentas-api/postman/` con el nombre `cuentas-api.postman_collection.json`, **reemplazando** el archivo del material base.  
3. Commit desde la raíz:

```sh
cd ~/Documents/taller-java
git add trabajo/cuentas-api/postman
git commit -m "Colección Postman del M07"
```

## Verificación cruzada

Antes de entregar, revisa el proyecto **de tu pareja, en su computadora**, y ella el tuyo:

- [ ] `JerseyConfig` registra `CuentaResource` y los dos mappers  
- [ ] `CuentaResource` recibe la **interfaz** `CuentaService` por constructor y no tiene reglas de negocio  
- [ ] Con la app recién arrancada, las 12 peticiones responden lo esperado, en orden  
- [ ] El archivo `postman/cuentas-api.postman_collection.json` tiene las 12 peticiones (ábrelo en VS Code y búscalas)

## Criterios de terminado

- [ ] Los cinco endpoints responden 200, 201 con `Location`, 200 y 204 en la ruta feliz  
- [ ] Los errores responden 400, 404 y 409 con un `ErrorDto` en JSON  
- [ ] `JerseyConfig` tiene tres `register(...)`  
- [ ] La colección exportada está en `trabajo/cuentas-api/postman/` con sus 12 peticiones  
- [ ] `mvn test` termina en `BUILD SUCCESS` con 33 pruebas  
- [ ] Hay un commit por endpoint y todo está en tu repositorio, sin carpetas `target/`

## Cómo entregar

Desde la raíz de tu repositorio, con la colección ya en un commit:

```sh
cd ~/Documents/taller-java
git status          # nothing to commit, working tree clean
git tag m07
git push origin main
git push origin m07
```

El tag **`m07`** es tu entregable del módulo y el punto de partida del módulo 8\.

## Si algo falla

| Si ves… | Probablemente… | Haz esto |
| :---- | :---- | :---- |
| `404 Not Found` con una página HTML en `GET /cuentas` | `CuentaResource` no está registrado | Agrega `register(CuentaResource.class)` en `JerseyConfig` y reinicia |
| `500 Internal Server Error` con HTML | La excepción no tiene un mapper registrado | Escribe o registra el mapper; la excepción completa está en la consola |
| `409` y `CUENTA_NO_ENCONTRADA` al consultar la 99 | Falta registrar `RecursoNoEncontradoExceptionMapper`: la atrapa el de su padre | Agrega su `register(...)` |
| `415 Unsupported Media Type` en `POST` o `PUT` | El cuerpo va como *Text* | Body → raw → **JSON** |
| `500` en `POST` sin cuerpo | El DTO llegó `null` | Escribe el cuerpo JSON en la pestaña Body |
| `400` con un texto que termina en `at [Source: …]` | El JSON está mal escrito (falta una coma, una comilla o una llave) | Revisa el cuerpo en Postman |
| `400` `MONTO_INVALIDO`, "no puede ser negativo", aunque enviaste un saldo positivo | El campo no se llama `saldoInicial` (por ejemplo, `saldo`): Jackson ignora el campo desconocido y el saldo llega `null` | Usa exactamente `titular` y `saldoInicial` |
| Cambiaste el código y la respuesta es la misma | Sigue corriendo la app vieja | Ctrl+C y vuelve a arrancar |
| `Port 8081 was already in use` | Otra copia de la app sigue corriendo | Detenla (Ctrl+C en su terminal) y arranca de nuevo |
| `GET /cuentas/1` da 404 aunque abriste una cuenta | Reiniciaste la app: la memoria se borró | Envía la colección en orden desde la 01 |
| `Parameter 0 of constructor in … CuentaResource required a bean…` | Spring no encuentra un bean de `CuentaService`: a `CuentaServiceImpl` le falta `@Service` | Revisa la anotación de `CuentaServiceImpl` |

## Referencias

- Libro de trabajo, módulo 7 (te lo entrega el instructor, impreso o digital): pasos detallados y ficha de repaso de Java  
- Diapositivas del módulo 7 (las proyecta el instructor; te las entrega al final del taller)