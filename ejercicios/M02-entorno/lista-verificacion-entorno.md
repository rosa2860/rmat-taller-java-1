# Lista de verificación de tu entorno

**Módulo 2 · Verificación del entorno (20 min).** Tu equipo ya trae instalado todo lo que usarás en el taller. Aquí compruebas, una herramienta a la vez, que cada una responde como debe.

**Cómo usarla:**

1. Abre **Git Bash** (menú Inicio → *Git Bash*). Todos los comandos de esta lista se escriben ahí.
2. Escribe el comando, pulsa Enter y compara lo que ves con la columna **Resultado esperado**. Los números exactos de versión pueden variar; lo que importa es lo que está en **negritas**.
3. Si coincide, marca la casilla ☐ → ☒. Si no, **no sigas peleando con esa herramienta**: levanta la mano y avisa al instructor; mientras te atiende, continúa con la siguiente.

Nombre: ______________________________ Fecha: ____ / ____ / ________

## 1. JDK 21

| # | Comando | Resultado esperado | ✔ |
|---|---|---|:-:|
| 1.1 | `java -version` | `openjdk version "`**`21`**`.0.x"` (puede decir `Temurin` u otro proveedor) | ☐ |
| 1.2 | `javac -version` | `javac `**`21`**`.0.x` | ☐ |
| 1.3 | `echo $JAVA_HOME` | Una ruta que apunta a la carpeta del **JDK 21** (por ejemplo `C:\...\jdk-21...`); no debe salir vacío | ☐ |

**Si no sale así, avisa al instructor.** Lo más común: `java` responde con otra versión (17, 1.8) porque hay dos JDK instalados, o `javac` no se encuentra porque solo hay un JRE.

> **Repaso de Java (5 min).** El **JDK** (*Java Development Kit*) es lo que necesitas para programar: trae `javac`, el compilador, que convierte tus `.java` en `.class` (bytecode). La **JVM** (*Java Virtual Machine*) es la que ejecuta ese bytecode; el comando `java` la arranca. El **JRE** (*Java Runtime Environment*) es la JVM más las bibliotecas estándar: alcanza para *ejecutar* programas, no para compilarlos. Por eso en 1.2 comprobaste `javac`: sin él no hay JDK.

## 2. JDK reconocido en VS Code

| # | Qué hacer | Resultado esperado | ✔ |
|---|---|---|:-:|
| 2.1 | Abre VS Code → **File → Open Folder…** y elige tu carpeta `ejercicios/M01-repaso-poo` del módulo 1 (la que contiene `pom.xml`). Espera a que la barra de estado indique que el proyecto Java terminó de cargarse | En la barra lateral aparece la vista **Java Projects** con `catalogo-poo` | ☐ |
| 2.2 | `Ctrl+Shift+P` → escribe **Java: Configure Java Runtime** → Enter | En la pestaña que se abre, el proyecto `catalogo-poo` usa un JDK **21** | ☐ |

**Si no sale así, avisa al instructor.** Si la vista *Java Projects* no aparece, casi siempre es porque se abrió una carpeta de más arriba o de más abajo que la que contiene `pom.xml`.

## 3. Maven

| # | Comando | Resultado esperado | ✔ |
|---|---|---|:-:|
| 3.1 | `mvn -v` | Primera línea: **`Apache Maven 3.`**`x.x`; más abajo: `Java version: `**`21`**`.0.x` | ☐ |

**Si no sale así, avisa al instructor.** Si `mvn` responde `command not found`, Maven no está en el `PATH`. Si Maven dice otra versión de Java, `JAVA_HOME` apunta a otro JDK (revisa 1.3).

## 4. Git

| # | Comando | Resultado esperado | ✔ |
|---|---|---|:-:|
| 4.1 | `git --version` | **`git version 2.`**`xx.x.windows.x` | ☐ |
| 4.2 | `git config --global user.name` | **Tu nombre y apellido** | ☐ |
| 4.3 | `git config --global user.email` | **El correo de tu cuenta de GitHub** | ☐ |
| 4.4 | `git config --global init.defaultBranch` | **`main`** (si sale vacío o `master`, configúralo abajo) | ☐ |

Si 4.2, 4.3 o 4.4 no muestran lo esperado, todavía no están configurados. Configúralos ahora (con tus datos, entre comillas) y vuelve a correr 4.2 a 4.4:

```bash
git config --global user.name "Nombre Apellido"
git config --global user.email "correo-de-tu-cuenta-de-github"
git config --global init.defaultBranch main
```

**Si no sale así, avisa al instructor.** Usa el mismo correo con el que abriste tu cuenta de GitHub: así GitHub reconoce tus commits como tuyos.

## 5. Extensiones de VS Code (incluye el soporte de Lombok)

| # | Qué hacer | Resultado esperado | ✔ |
|---|---|---|:-:|
| 5.1 | `code --list-extensions --show-versions` | La lista incluye **`vscjava.vscode-java-pack`** (Extension Pack for Java) y **`redhat.java@1.8.0`** o una versión mayor (Language Support for Java: desde la 1.8.0 ya trae el soporte de **Lombok**, no hace falta otra extensión) | ☐ |
| 5.2 | En la misma lista | Aparece **`vmware.vscode-boot-dev-pack`** (Spring Boot Extension Pack) | ☐ |

Lombok todavía no se usa: lo comprobarás con una clase `@Getter` en el módulo 3, cuando tu proyecto `cuentas-api` ya lo incluya.

**Si no sale así, avisa al instructor.** Si `code` no se reconoce en Git Bash, revisa las extensiones en la vista *Extensions* de VS Code (`Ctrl+Shift+X`): ahí se ve el nombre y la versión de cada una.

## 6. Postman

| # | Qué hacer | Resultado esperado | ✔ |
|---|---|---|:-:|
| 6.1 | Abre Postman desde el menú Inicio | La aplicación abre | ☐ |
| 6.2 | Inicia sesión con tu cuenta de Postman (la creaste antes del taller; si no puedes entrar, avisa al instructor) | Ves la pantalla principal con la opción **Workspaces** en la barra superior | ☐ |

**Si no sale así, avisa al instructor.** El workspace del taller lo creas más tarde, en la práctica de Postman.

---

## Resumen

| Herramienta | Verificada |
|---|:-:|
| JDK 21 | ☐ |
| JDK 21 reconocido en VS Code | ☐ |
| Maven | ☐ |
| Git con nombre y correo | ☐ |
| Extensiones de VS Code (con soporte de Lombok) | ☐ |
| Postman | ☐ |

**¿Terminaste antes?** Con tu carpeta del M01 abierta en VS Code, ve al panel *Testing* (icono de matraz) y pulsa **Run Tests**: tus **36 pruebas** del módulo 1 deben quedar en verde.

Al cierre del módulo, el instructor revisa contigo esta lista junto con tu repositorio `taller-java` en GitHub y firma tu lista de cotejo.
