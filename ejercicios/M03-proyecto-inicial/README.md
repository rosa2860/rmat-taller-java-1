# Módulo 3 · Proyecto base en Java y Spring Boot

## Objetivo

Vas a generar y arrancar tu propio proyecto Spring Boot con Spring Initializr, en pareja y con roles que rotan, para contar con **`cuentas-api`**: el proyecto único que harás crecer hasta el módulo 10.

Al terminar, tu proyecto tendrá: la clase `CuentasApiApplication` que generó Initializr, tu primer componente `InicioRunner` (escribe `cuentas-api iniciada` al arrancar) y un `application.properties` con el puerto, el nivel de log y Spring Security y Spring Data JPA **en espera** hasta sus módulos.

### Cómo trabajan en pareja

Cada una genera y conserva **su propio proyecto** en su propio repositorio, pero avanzan juntas y nadie pasa al siguiente paso sin que su pareja entienda el código.

- La **piloto** escribe y explica en voz alta; la **copiloto** lee, pregunta y detecta errores.
- **Cada paso se hace dos veces:** primero en el equipo de la piloto, con la copiloto revisando; luego cambian de rol y lo hacen en el equipo de la otra.
- Así en las tres prácticas. Si un paso es largo, el instructor avisa cuándo cambiar (cada 20-25 min).

## Punto de partida

Tu repositorio `taller-java` (rama `main`) con el tag **`m02`**, y esta carpeta `ejercicios/M03-proyecto-inicial/`, que llega en el ZIP del módulo (`taller-java-M03.zip`). Descomprímelo **dentro** de tu carpeta `taller-java/`: debe quedar `taller-java/ejercicios/M03-proyecto-inicial/README.md`, junto a las carpetas del M01 y del M02. Si tu descompresor crea una carpeta de más (por ejemplo `taller-java-M03/ejercicios/…`), mueve `M03-proyecto-inicial` a `taller-java/ejercicios/`.

```bash
cd ~/Documents/taller-java
git status          # solo aparece como nueva la carpeta ejercicios/M03-proyecto-inicial/
git log --oneline   # el commit más reciente tiene el tag m02
```

Si tu repositorio no llegó al tag `m02`, avísale al instructor antes de empezar.

Desde hoy tu código vive en una carpeta nueva de tu repositorio: **`taller-java/trabajo/cuentas-api/`**. Ahí trabajarás hasta el módulo 10.

## Material base

Este módulo no trae archivos para copiar: el proyecto lo genera Spring Initializr y el resto lo escribes tú. Lo único que copias de aquí es el texto de la exclusión del paso 4 de la práctica guiada 2.

## Práctica guiada 1: genera y arranca tu proyecto

1. **Genera el proyecto** en [start.spring.io](https://start.spring.io) con **exactamente** estos datos:

   | Campo | Valor |
   |---|---|
   | Project | **Maven** |
   | Language | **Java** |
   | Spring Boot | **4.1.2** |
   | Group | `mx.taller` |
   | Artifact | `cuentas-api` |
   | Name | `cuentas-api` |
   | Package name | **`mx.taller.cuentas`** (si dejas el que propone Initializr, el paquete queda `mx.taller.cuentas_api`: cámbialo) |
   | Packaging | **Jar** |
   | Java | **21** |
   | Dependencies | **Jersey**, **Lombok**, **Spring Data JPA**, **H2 Database** y **Spring Security** |

   Si **4.1.2** no aparece en la lista de versiones, **no** elijas otra: avisa al instructor, que tiene el proyecto generado con esa versión.

   Antes de pulsar **Generate**, revisa que sean **exactamente esas 5 dependencias**: **sin Spring Web**. Se descarga `cuentas-api.zip`.

   En el `pom.xml` generado, esas 5 aparecen como `spring-boot-starter-jersey`, `lombok`, `spring-boot-starter-data-jpa`, `h2` y `spring-boot-starter-security`. Initializr agrega por su cuenta `spring-boot-h2console` y tres starters de prueba que terminan en `-test`: son normales.

2. **Descomprímelo** dentro de `taller-java/trabajo/` (crea la carpeta `trabajo` si no existe). Debe quedar `taller-java/trabajo/cuentas-api/pom.xml`. Si quedó una carpeta de más (por ejemplo `trabajo/cuentas-api/cuentas-api/pom.xml`), mueve la carpeta interior a `trabajo/`.

3. **Ábrelo en VS Code:** **File → Open Folder…** (*Archivo → Abrir carpeta…*) → `taller-java/trabajo/cuentas-api`. Espera a que termine de cargar; la primera vez Maven descarga las dependencias y puede tardar unos minutos.

4. **Arráncalo** en Git Bash (o en la terminal de VS Code con el perfil Git Bash):

   ```bash
   cd ~/Documents/taller-java/trabajo/cuentas-api
   mvn spring-boot:run
   ```

   **Debes ver**, entre otras líneas:
   - `HikariPool-1 - Start completed.` (Spring Data JPA y H2 están activos: es normal por ahora)
   - `Using generated security password: …` (Spring Security está activa: es normal por ahora)
   - `Tomcat started on port 8080 (http)`
   - `Started CuentasApiApplication in … seconds`

   La aplicación **no termina sola**: se queda escuchando. Detenla con **Ctrl+C**.

5. **Commit** desde la raíz de tu repositorio:

   ```bash
   cd ~/Documents/taller-java
   git add ejercicios/M03-proyecto-inicial trabajo/cuentas-api
   git status          # no debe aparecer ninguna carpeta target/
   git commit -m "Genera cuentas-api con Spring Initializr"
   ```

## Práctica guiada 2: tu primer componente

Todos los comandos `mvn` de esta práctica y de la siguiente se corren en la carpeta del proyecto:

```bash
cd ~/Documents/taller-java/trabajo/cuentas-api
```

1. **Crea la clase `InicioRunner`** en el paquete `mx.taller.cuentas.config`: crea la carpeta `config` dentro de `src/main/java/mx/taller/cuentas/` y, en ella, el archivo `InicioRunner.java`. Tiene que quedar **debajo** del paquete de `CuentasApiApplication`: Spring solo encuentra las clases de `mx.taller.cuentas` y sus subpaquetes.

2. **Hazla un componente que corra al arrancar:**
   - anotada con `@Component` (Spring crea el objeto) y con `@Slf4j` de Lombok (te da el atributo `log`);
   - que implemente `CommandLineRunner`, cuyo único método es `public void run(String... args)`;
   - que en `run` escriba con `log.info` el mensaje **`cuentas-api iniciada`**.

   `Ctrl+.` sobre lo que salga en rojo te ofrece agregar los `import` y el método por implementar. Si `log` sigue en rojo con su `import`, el soporte de Lombok no está activo: avisa al instructor.

3. **Comprueba `@Getter` de Lombok** con una clase de prueba que **no** se queda en el proyecto:
   - crea `PruebaLombok` en el mismo paquete `mx.taller.cuentas.config`, anotada con `@Getter`;
   - dale el atributo `private String mensaje = "Lombok funciona";` y un método `String probar()` que regrese `getMensaje()`;
   - `getMensaje()` **no** debe salir en rojo en VS Code, y `mvn compile` debe terminar en `BUILD SUCCESS`;
   - **borra** el archivo `PruebaLombok.java` al terminar: no entra en el commit.

4. **Pon Security y JPA en espera.** Spring Boot activa lo que encuentra en el `pom.xml` (autoconfiguración); esta exclusión se lo impide **sin quitar las dependencias**, y en los módulos 8 y 9 se borra para activarlas. Agrega al final de `src/main/resources/application.properties` este bloque, **copiado tal cual** (sin espacios después de cada `\`):

   ```properties
   # Security (módulo 8) y JPA (módulo 9) quedan en espera hasta su módulo
   spring.autoconfigure.exclude=\
     org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration,\
     org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration,\
     org.springframework.boot.security.autoconfigure.web.servlet.ServletWebSecurityAutoConfiguration,\
     org.springframework.boot.security.autoconfigure.web.servlet.SecurityFilterAutoConfiguration,\
     org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration,\
     org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration
   ```

   Son las **6 clases**: no quites ninguna. En Spring Boot 4, si excluyes solo `SecurityAutoConfiguration`, la aplicación no arranca.

5. **Arranca de nuevo** con `mvn spring-boot:run`.

   **Debes ver:** `Started CuentasApiApplication` y, después, una línea de `InicioRunner` con **`cuentas-api iniciada`**. Ya **no** aparecen `Using generated security password` ni las líneas de `HikariPool`. Detén con Ctrl+C.

6. **Commit**, sin `PruebaLombok.java`:

   ```bash
   cd ~/Documents/taller-java
   git add trabajo/cuentas-api
   git status          # sin PruebaLombok.java ni carpetas target/
   git commit -m "Agrega InicioRunner y pone en espera Security y JPA"
   ```

## Práctica autónoma: configura tu aplicación

Solo con `application.properties`, sin tocar el código:

1. Que la aplicación arranque en el puerto **8081**.
2. Que el nombre de la aplicación sea `cuentas-api` (comprueba la línea que dejó Initializr).
3. Que los logs del paquete **`mx.taller.cuentas`** se vean desde el nivel **DEBUG**. Lo notarás porque al arrancar aparece además la línea `Running with Spring Boot v4.1.2, Spring v7.0.10`.
4. Corre las pruebas desde `trabajo/cuentas-api` con `mvn test`. **Debes ver** `Tests run: 1, Failures: 0, Errors: 0, Skipped: 0` y `BUILD SUCCESS`. Esa prueba la generó Initializr y arranca la aplicación completa, por eso en su salida también aparece `cuentas-api iniciada`.
5. Commit desde la raíz del repositorio (`git add trabajo/cuentas-api`): `Configura puerto, nombre y nivel de log`.

Pista: cuando escribes una clave en `application.properties`, VS Code te sugiere las que existen (prueba con `server.` y con `logging.level.`).

**Si terminas antes (opcional):** agrega en `InicioRunner` un `log.debug(…)` con otro mensaje. ¿Se ve al arrancar? ¿Y si cambias el nivel de `mx.taller.cuentas` a `INFO`? Deja el nivel en `DEBUG` al terminar.

## Verificación cruzada

Antes de entregar, revisa el proyecto **de tu pareja, en su equipo**, y ella el tuyo:

- [ ] Su `pom.xml` **no** tiene `spring-boot-starter-webmvc` ni `spring-boot-starter-web`
- [ ] Arranca en el **8081** y escribe **`cuentas-api iniciada`**
- [ ] No aparece `Using generated security password`
- [ ] Su `InicioRunner` está en `mx.taller.cuentas.config`

Si algo falla, corríjanlo juntas antes del tag.

## Criterios de terminado

- [ ] Tu `pom.xml` tiene `spring-boot-starter-jersey`, `lombok`, `spring-boot-starter-data-jpa`, `h2` y `spring-boot-starter-security` (más lo que Initializr agrega solo) y **no** tiene `spring-boot-starter-webmvc` ni `spring-boot-starter-web`
- [ ] Tu proyecto está en `taller-java/trabajo/cuentas-api/` y su paquete raíz es `mx.taller.cuentas`
- [ ] `InicioRunner` está en `mx.taller.cuentas.config` y escribe `cuentas-api iniciada` al arrancar
- [ ] Al arrancar no aparece `Using generated security password`
- [ ] La consola dice `Tomcat started on port 8081`
- [ ] `mvn test` termina en `BUILD SUCCESS`
- [ ] Tu pareja revisó tu proyecto (verificación cruzada) y tú el suyo
- [ ] Todo está en commits en tu repositorio, sin `PruebaLombok.java` ni carpetas `target/`

## Cómo entregar

Desde la raíz de tu repositorio, después de tu último commit:

```bash
cd ~/Documents/taller-java
git status          # nothing to commit, working tree clean
git tag m03
git push origin main
git push origin m03
```

El tag **`m03`** es tu entregable del módulo y el punto de partida del módulo 4. En GitHub, la pestaña **Tags** muestra `m03`.

## Si algo falla

| Si ves… | Probablemente… | Haz esto |
|---|---|---|
| `no POM in this directory` o `there is no POM` | Estás en otra carpeta | `cd ~/Documents/taller-java/trabajo/cuentas-api` (ahí está el `pom.xml`) |
| `spring-boot-starter-webmvc` en tu `pom.xml` | Marcaste Spring Web | Genera el proyecto otra vez con las 5 dependencias y reemplaza la carpeta (ver la nota debajo de la tabla) |
| Tu clase principal está en `mx/taller/cuentas_api/` | No cambiaste el Package name | Genera el proyecto otra vez con `mx.taller.cuentas` y reemplaza la carpeta (ver la nota debajo de la tabla) |
| `NoSuchBeanDefinitionException` … `SecurityProperties` | La exclusión no tiene las 6 clases | Copia otra vez el bloque completo del paso 4 |
| `cuentas-api iniciada` no aparece | `InicioRunner` está fuera de `mx.taller.cuentas` o le falta `@Component` | Revisa el `package` de la clase y sus anotaciones |
| `Port 8080 was already in use` (o el 8081) | Otra ejecución sigue abierta | Detén la otra terminal con Ctrl+C y vuelve a arrancar |
| `log` o `getMensaje()` en rojo en VS Code | Falta el `import` o el soporte de Lombok no está activo | `Ctrl+.` para el `import`; si sigue en rojo, avisa al instructor |

**Si regeneras el proyecto después de la práctica 2**, no pierdas tu trabajo: antes de reemplazar la carpeta, copia fuera de ella `src/main/java/mx/taller/cuentas/config/InicioRunner.java` y `src/main/resources/application.properties`; reemplaza el proyecto, vuelve a ponerlos en su lugar, arranca para comprobar y haz un commit nuevo.

## Referencias

- Libro de trabajo, módulo 3 (te lo entrega el instructor, impreso o digital): pasos detallados y ficha de repaso de Java
- Diapositivas del módulo 3 (las proyecta el instructor; te las entrega al final del taller)
