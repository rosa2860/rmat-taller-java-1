# Módulo 8 · Seguridad de servicios con Spring Security

## Objetivo

Vas a **proteger tu API con usuario y contraseña**. Activarás Spring Security, que ya está en tu proyecto desde el módulo 3, fijarás unas credenciales de práctica y escribirás una clase `SecurityConfig` con la cadena de filtros mínima que deja pasar los cinco endpoints solo con autenticación básica. Lo compruebas todo con Postman.

Al terminar, tu proyecto tendrá: `application.properties` sin la exclusión de Security y con credenciales fijas, `config/SecurityConfig` y la colección `postman/cuentas-api.postman_collection.json` con autenticación básica a nivel de colección y 14 peticiones.

### Cómo trabajas hoy

Hoy el trabajo es **individual**: cada una hace todo en su propio proyecto y su propio Postman. Tu pareja fija sigue a tu lado: pueden comparar resultados, pero cada una escribe su código. Al final se revisan entre ellas (verificación cruzada).

## Punto de partida

Tu repositorio `taller-java` (rama `main`) con el tag **`m07`** y tu proyecto en `taller-java/trabajo/cuentas-api/`, con 33 pruebas en verde y la colección de 12 peticiones. Esta carpeta, `ejercicios/M08-seguridad/`, llega en el ZIP del módulo (`taller-java-M08.zip`); descomprímelo **dentro** de `taller-java/`.

```sh
cd ~/Documents/taller-java
git status          # solo aparece como nueva la carpeta ejercicios/M08-seguridad/
git log --oneline   # el commit más reciente de tu proyecto tiene el tag m07
```

Si tu proyecto no llegó al tag `m07`, avísale al instructor antes de empezar.

## Material base

Hoy **no hay archivos que copiar**: Spring Security ya está en tu `pom.xml` (`spring-boot-starter-security`) desde que generaste el proyecto en el módulo 3\. Lo que cambia es que hoy **dejas de excluirlo**.

## Arrancar, probar y detener

Desde `trabajo/cuentas-api`:

```sh
mvn spring-boot:run
```

**Debes ver:** `Tomcat started on port 8081` y `cuentas-api iniciada`. Para detenerla: **Ctrl+C**. Después de cada cambio en el código o en `application.properties`, **detén la app y vuelve a arrancarla**. Las cuentas viven en memoria: al reiniciar, envía la colección en orden desde la 01\.

En Postman, la autenticación se configura en la pestaña **Authorization**: tipo **Basic Auth**, con **Username** y **Password**. Postman arma por ti la cabecera `Authorization: Basic …`.

## Práctica guiada: el flujo 401 → 200 → 403 → 201

Repites en tu proyecto las dos demos del instructor, en este orden. En cada paso, **observa el código antes de corregir**: cada respuesta te dice qué filtro te detuvo.

**Paso 1 · Activa Spring Security.**

- En `application.properties`, **borra de la exclusión las cuatro clases de Security** (las que empiezan con `org.springframework.boot.security`). Quedan solo las dos de JPA: `DataSourceAutoConfiguration` y `HibernateJpaAutoConfiguration`, que se van en el módulo 9\.  
- La última línea de la lista **no** lleva `,\` al final.  
- Arranca. En el log aparece `Using generated security password: …`: es la contraseña que Spring Security inventa en cada arranque, para el usuario `user`.  
- En Postman envía `01 Listar cuentas` **sin** autenticación: **401 Unauthorized**.

**Paso 2 · Fija las credenciales.**

- Agrega a `application.properties` las dos propiedades de la práctica:

  ```properties

  spring.security.user.name=taller

  spring.security.user.password=taller123

  ```

- Reinicia. El log **ya no** muestra la contraseña generada.

- `01 Listar cuentas` sin autenticación: **401**. En su pestaña **Authorization**, elige **Basic Auth** con `taller` y `taller123` y guarda la petición: **200** y `[]`.

- Commit desde la raíz del repositorio (incluye esta carpeta del ejercicio):

```sh
cd ~/Documents/taller-java
git add ejercicios/M08-seguridad trabajo/cuentas-api
git commit -m "Activa Spring Security con credenciales fijas"
```

**Paso 3 · El 403 de CSRF.**

- En `02 Abrir cuenta con saldo`, pestaña **Authorization**: **Basic Auth** con `taller` y `taller123`. Envíala: **403 Forbidden**, en HTML.  
- Las credenciales son correctas (con ellas, el `GET` dio 200). Lo que te detiene es la **protección CSRF**, que Spring Security activa por omisión para `POST`, `PUT` y `DELETE`.

**Paso 4 · `SecurityConfig`.**

- `config/SecurityConfig`: clase con `@Configuration` y un método `@Bean` que recibe un `HttpSecurity` y devuelve un `SecurityFilterChain`, como el de la demo. Sobre `http`, encadena tres configuraciones:  
  - **CSRF desactivado:** el método `csrf`, con una lambda que desactiva el configurador que recibe.  
  - **Toda petición autenticada:** el método `authorizeHttpRequests`, con una lambda que exige autenticación para cualquier petición (`anyRequest`).  
  - **Autenticación básica:** el método `httpBasic`, con la configuración por omisión (`withDefaults`, importación estática de `Customizer`).  
  - Al final, el método construye la cadena con `build()` y la devuelve. La firma declara `throws Exception`.  
- Reinicia y repite `02 Abrir cuenta con saldo`: **201** y `Location: http://localhost:8081/cuentas/1`.  
- Commit desde la raíz (`git add trabajo/cuentas-api`): `SecurityConfig: CSRF desactivado y Basic Auth`.

| Paso | Petición | Autenticación | Debe responder |
| :---- | :---- | :---- | :---- |
| 1 | `GET /cuentas` | Ninguna | 401 (con la contraseña generada en el log) |
| 2 | `GET /cuentas` | Ninguna | 401 |
| 2 | `GET /cuentas` | Basic Auth `taller` / `taller123` | 200 y `[]` |
| 3 | `POST /cuentas` (Ana López, 100.00) | Basic Auth `taller` / `taller123` | 403 (CSRF) |
| 4 | `POST /cuentas` (Ana López, 100.00) | Basic Auth `taller` / `taller123` | 201 y `Location` `…/cuentas/1` |

## Práctica autónoma: toda la colección, protegida

Sin ayuda directa del instructor.

1. **Autenticación a nivel de colección.** Abre la colección **cuentas-api** (clic en su nombre) → pestaña **Authorization** → **Basic Auth** con `taller` y `taller123`. Guarda.  
2. **Que todas la hereden.** En `01` y `02`, pestaña **Authorization**, cambia el tipo a **Inherit auth from parent**. Las demás peticiones ya heredan: compruébalo en su pestaña **Authorization**.  
3. **Prueba el CRUD completo.** Reinicia la app y envía de la `01` a la `12` en orden: cada una debe responder **lo mismo que en el módulo 7** (200, 201, 400, 404, 409 y 204). Los cuatro verbos pasan solo con credenciales.  
4. **Prueba el 401\.** Agrega dos peticiones a la colección:

| Petición en Postman | Envía | Autenticación | Debe responder |
| :---- | :---- | :---- | :---- |
| `13 Listar sin credenciales` | `GET {{baseUrl}}/cuentas` | **No Auth** (no hereda) | 401 y la cabecera `WWW-Authenticate: Basic realm="Realm", charset="UTF-8"` |
| `14 Abrir con contraseña incorrecta` | `POST {{baseUrl}}/cuentas` con `{ "titular": "Carla Díaz", "saldoInicial": 10 }` | **Basic Auth** `taller` / `otra` | 401; la cuenta **no** se crea |

5. Reinicia y envía las **14 en orden**. Después de la 14, `01 Listar cuentas` sigue mostrando una sola cuenta: la 14 no creó nada.

```sh
mvn test
```

**Debes ver:** `Tests run: 33, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`. Hoy no hay pruebas nuevas: las dos con `@SpringBootTest` siguen en verde con la seguridad activa.

**Si terminas antes (opcional):**

- En `SecurityConfig`, comenta la línea de `httpBasic(...)`, reinicia y envía `01`. ¿Qué código recibes, aun con credenciales correctas? ¿Por qué? Vuelve a dejar la línea y reinicia.  
- En la pestaña **Headers** de la `01`, busca la cabecera `Authorization` que Postman generó (puede estar entre las ocultas). Copia lo que va después de `Basic`  y decodifícalo en tu terminal con `echo <texto> | base64 -d` (en Git Bash). ¿Qué sale? ¿Qué te dice eso sobre enviar Basic Auth sin HTTPS?

## Guarda la colección en tu repositorio

1. En Postman, en la colección **cuentas-api**: menú **···** → **Export** → **Collection v2.1**.  
2. Guárdala en `trabajo/cuentas-api/postman/` con el nombre `cuentas-api.postman_collection.json`, **reemplazando** la del módulo 7\.  
3. Commit desde la raíz:

```sh
cd ~/Documents/taller-java
git add trabajo/cuentas-api
git commit -m "Colección Postman del M08"
```

La colección exportada incluye `taller123`: es una contraseña **de práctica**, por eso puede ir en un repositorio público. Una contraseña real nunca se sube a un repositorio.

## Verificación cruzada

Antes de entregar, revisa el proyecto **de tu pareja, en su computadora**, y ella el tuyo:

- [ ] `application.properties` ya no excluye ninguna clase de Security, y sí las dos de JPA  
- [ ] Al arrancar, el log **no** muestra `Using generated security password`  
- [ ] `SecurityConfig` tiene `@Configuration`, un solo `@Bean` y las tres configuraciones (CSRF, autenticación de toda petición, Basic Auth)  
- [ ] Con la app recién arrancada, las 14 peticiones responden lo esperado, en orden  
- [ ] La autenticación está **en la colección**, no petición por petición (salvo la 13 y la 14\)

## Criterios de terminado

- [ ] Sin credenciales, cualquier endpoint responde 401  
- [ ] Con `taller` / `taller123`, los cuatro verbos responden como en el módulo 7, incluidos `POST`, `PUT` y `DELETE`  
- [ ] `config/SecurityConfig` existe con un único `SecurityFilterChain`  
- [ ] La colección exportada está en `trabajo/cuentas-api/postman/` con Basic Auth a nivel de colección y sus 14 peticiones  
- [ ] `mvn test` termina en `BUILD SUCCESS` con 33 pruebas  
- [ ] Hay un commit por paso y todo está en tu repositorio, sin carpetas `target/`

## Cómo entregar

Desde la raíz de tu repositorio, con la colección ya en un commit:

```sh
cd ~/Documents/taller-java
git status          # nothing to commit, working tree clean
git tag m08
git push origin main
git push origin m08
```

El tag **`m08`** es tu entregable del módulo y el punto de partida del módulo 9\.

## Si algo falla

| Si ves… | Probablemente… | Haz esto |
| :---- | :---- | :---- |
| `401` con credenciales que crees correctas | Hay un error de escritura en el usuario o la contraseña, en Postman o en `application.properties` | Compara letra por letra: `taller` y `taller123`, sin espacios al final |
| `Using generated security password` en el log, aunque fijaste las credenciales | El nombre de una propiedad está mal escrito y Spring no la reconoce | Debe ser exactamente `spring.security.user.name` y `spring.security.user.password`; reinicia |
| `401` con el usuario `user` y la contraseña del log | Ya fijaste tus credenciales: la generada dejó de existir | Usa `taller` / `taller123` |
| `403 Forbidden` en `POST`, `PUT` o `DELETE`, con credenciales correctas | Todavía no existe `SecurityConfig`, o Spring no la usa | Escríbela; revisa que la clase tenga `@Configuration` y el método `@Bean`; reinicia |
| `403` en **todas** las peticiones, incluso en `GET` con credenciales | A la cadena le falta `httpBasic(...)`: ya no sabe pedir credenciales | Agrega la línea con `withDefaults()` y reinicia |
| Al arrancar aparecen `HikariPool-1 - Start completed` y `Spring Data JPA repositories` | La lista de la exclusión quedó mal escrita y `DataSourceAutoConfiguration` ya no está excluida (por ejemplo, a `spring.autoconfigure.exclude=\` le falta la `\` del final), así que JPA se activó antes de tiempo. La app arranca igual, por eso pasa desapercibido | La línea `spring.autoconfigure.exclude=\` termina en `\`; la de `DataSourceAutoConfiguration`, en `,\`; la última, sin nada. Reinicia y comprueba que Hikari ya no aparece |
| `withDefaults` aparece en rojo en VS Code | Falta la importación estática | `import static org.springframework.security.config.Customizer.withDefaults;` (o `Ctrl+.` sobre la palabra) |
| La petición `13` responde 200 | Hereda la autenticación de la colección | En su pestaña **Authorization**, elige **No Auth** |
| `GET /cuentas/1` da 404 aunque abriste una cuenta | Reiniciaste la app: la memoria se borró | Envía la colección en orden desde la 01 |
| Cambiaste el código y la respuesta es la misma | Sigue corriendo la app vieja | Ctrl+C y vuelve a arrancar |
| `Port 8081 was already in use` | Otra copia de la app sigue corriendo | Detenla (Ctrl+C en su terminal) y arranca de nuevo |

## Referencias

- Libro de trabajo, módulo 8 (te lo entrega el instructor, impreso o digital): pasos detallados y ficha de repaso de Java  
- Diapositivas del módulo 8 (las proyecta el instructor; te las entrega al final del taller)