# Práctica de Git: de tu carpeta a tu repositorio en GitHub

**Módulo 2 · Práctica guiada de Git (50 min), individual.** Hoy conviertes tu carpeta `taller-java/` (la del módulo 1, donde ya copiaste `ejercicios/M02-entorno/`) en un repositorio de Git y la subes a **tu propio repositorio** `taller-java` en tu cuenta de GitHub. Al terminar tendrás ahí cuatro commits tuyos (tus datos, tu M01 resuelto, tu `hola-maven` corregido y tu fecha) y el tag **`m02`**, que es tu entregable del módulo.

Avanza **un paso a la vez**: cada paso dice qué escribir y qué debes ver. Si lo que ves no se parece, no sigas: busca tu caso en [Si algo falla](#si-algo-falla) o levanta la mano.

## Antes de empezar

| Qué necesitas | Dónde está |
|---|---|
| Tu usuario y contraseña de GitHub | Tu cuenta (requisito de ingreso al taller) |
| Tu carpeta `taller-java/` | Donde descomprimiste el ZIP del módulo 1, por ejemplo `Documentos/taller-java`. Debe tener `README.md`, `.gitignore`, `ejercicios/M01-repaso-poo/` (tu M01 resuelto) y `ejercicios/M02-entorno/` (con el `hola-maven` que corregiste antes del receso) |

Todos los comandos se escriben en **Git Bash** (o en la terminal integrada de VS Code con el perfil *Git Bash*). Donde veas `<tu-usuario>`, escribe tu usuario de GitHub **sin** los signos `<` `>`. En Git Bash, tu carpeta `Documentos` se llama `~/Documents`.

> **Tu repositorio es público.** Cualquiera con la URL puede ver tu código. La URL se la das al instructor (paso 13); compartirla con tus compañeras o con alguien más es decisión tuya.

> **Avisos normales, no son errores.** En Windows, `git add` escribe a veces líneas como esta:
>
> ```
> warning: in the working copy of 'README.md', LF will be replaced by CRLF the next time Git touches it
> ```
>
> Es un aviso sobre los saltos de línea de Windows. Ignóralo y sigue.

## Git 1: tu repositorio y tu primer commit (pasos 1 a 4)

### Paso 1. Crea tu repositorio vacío en GitHub

1. En el navegador, inicia sesión en github.com con tu cuenta.
2. Arriba a la derecha, pulsa **+** → **New repository**.
3. Llena así:

   | Campo | Valor |
   |---|---|
   | *Repository name* | **`taller-java`** |
   | Visibilidad | **Public** |
   | *Add a README file* | **Sin marcar** |
   | *Add .gitignore* | **None** |
   | *Choose a license* | **None** |

4. Pulsa **Create repository**.

> **Importante: el repositorio debe nacer vacío.** Tu README y tu `.gitignore` ya están en tu carpeta y los vas a subir tú. Si marcas *Add a README file*, GitHub crea su propio commit y tu primer `push` (paso 8) será **rechazado**. Si ya lo creaste con README, ve a [Si algo falla](#si-algo-falla), primera fila.

**Debes ver:** una página que dice *Quick setup — if you've done this kind of thing before* con la dirección `https://github.com/<tu-usuario>/taller-java.git`. Deja esa pestaña abierta: la usarás en el paso 8.

### Paso 2. Configura Git en tu equipo

Cada commit lleva tu nombre y tu correo. Además, le dices a Git que la rama principal se llame `main`, igual que en GitHub:

```bash
git config --global user.name "Nombre Apellido"
git config --global user.email "correo-de-tu-cuenta-de-github"
git config --global init.defaultBranch main
```

Comprueba (cada comando responde una línea):

```bash
git config --global user.name
git config --global user.email
git config --global init.defaultBranch
```

**Debes ver:**

```
Ana López
ana.lopez@example.com
main
```

(con **tu** nombre y **tu** correo). Usa el mismo correo con el que abriste tu cuenta de GitHub: así GitHub reconoce tus commits como tuyos.

### Paso 3. Convierte tu carpeta en repositorio

Entra a tu carpeta `taller-java` (la de **arriba**, no a `ejercicios`) y créale su repositorio:

```bash
cd ~/Documents/taller-java
ls
```

**Debes ver:** `README.md  ejercicios/` (el `.gitignore` no sale porque empieza con punto; `ls -a` lo muestra). Si no ves eso, estás en otra carpeta: no sigas.

```bash
git init
git status
```

**Debes ver:**

```
Initialized empty Git repository in C:/Users/<tu-usuario-de-windows>/Documents/taller-java/.git/
On branch main

No commits yet

Untracked files:
  (use "git add <file>..." to include in what will be committed)
	.gitignore
	README.md
	ejercicios/

nothing added to commit but untracked files present (use "git add" to track)
```

Tres cosas que leer aquí:

- `On branch main`: tu rama se llama `main` gracias al paso 2. Si dice `master`, ve a [Si algo falla](#si-algo-falla).
- `Untracked files`: Git ve tus archivos, pero todavía no los sigue.
- **No aparece ninguna carpeta `target/`**, aunque Maven creó dos (en tu M01 y en `hola-maven`). El `.gitignore` le dice a Git que no las versione. Para verlo con tus ojos:

  ```bash
  git status --ignored
  ```

  Al final aparece:

  ```
  Ignored files:
    (use "git add -f <file>..." to include in what will be committed)
  	ejercicios/M01-repaso-poo/target/
  	ejercicios/M02-entorno/hola-maven/target/
  ```

### Paso 4. Tus datos y tu "Primer commit"

1. En VS Code abre `ejercicios/M02-entorno/participante.md`. Escribe tu nombre completo, tu usuario de GitHub y la URL de tu repositorio en lugar de cada `_____`. **Deja la fecha como está** (la llenas en el paso 9). Guarda (`Ctrl+S`).
2. Pasa al área de preparación (*staging*) solo estos tres archivos:

   ```bash
   git add .gitignore README.md ejercicios/M02-entorno/participante.md
   git status
   ```

   **Debes ver:**

   ```
   On branch main

   No commits yet

   Changes to be committed:
     (use "git rm --cached <file>..." to unstage)
   	new file:   .gitignore
   	new file:   README.md
   	new file:   ejercicios/M02-entorno/participante.md

   Untracked files:
     (use "git add <file>..." to include in what will be committed)
   	ejercicios/M01-repaso-poo/
   	ejercicios/M02-entorno/README.md
   	ejercicios/M02-entorno/hola-maven/
   	ejercicios/M02-entorno/lista-verificacion-entorno.md
   	ejercicios/M02-entorno/practica-git.md
   ```

   Arriba, lo que entra en el commit (*to be committed*); abajo, lo que se queda fuera por ahora.

3. Crea el commit:

   ```bash
   git commit -m "Primer commit"
   ```

   **Debes ver** (tu código de commit será otro):

   ```
   [main (root-commit) 03e45f4] Primer commit
    3 files changed, 25 insertions(+)
    create mode 100644 .gitignore
    create mode 100644 README.md
    create mode 100644 ejercicios/M02-entorno/participante.md
   ```

   `root-commit` quiere decir que es el primero de tu historia.

## Git 2: tus commits y tu primer `push` (pasos 5 a 8)

### Paso 5. "Agrega mi M01 resuelto"

```bash
git add ejercicios/M01-repaso-poo
git commit -m "Agrega mi M01 resuelto"
```

**Debes ver:** `[main b0047cd] Agrega mi M01 resuelto` y `14 files changed, ...` (el número puede variar un poco), seguido de una línea `create mode` por archivo: `pom.xml`, `README.md` y los `.java` de `src`. **Ningún** archivo de `target/`.

### Paso 6. "Agrega mi hola-maven corregido"

```bash
git add ejercicios/M02-entorno
git commit -m "Agrega mi hola-maven corregido"
git status
```

**Debes ver:** `[main 2d97cd5] Agrega mi hola-maven corregido` con `7 files changed` (el `pom.xml`, `App.java`, `Saludo.java` y `SaludoTest.java` de `hola-maven`, más `README.md`, `lista-verificacion-entorno.md` y esta `practica-git.md`). Después, `git status` dice:

```
On branch main
nothing to commit, working tree clean
```

*Working tree clean*: todo lo que hay en tu carpeta ya está guardado en un commit.

### Paso 7. Mira tu historia

```bash
git log --oneline
```

**Debes ver** (los códigos serán otros):

```
2d97cd5 Agrega mi hola-maven corregido
b0047cd Agrega mi M01 resuelto
03e45f4 Primer commit
```

El más reciente está **arriba**. Estos tres commits viven solo en tu equipo: GitHub todavía no sabe nada de ellos.

### Paso 8. Conecta tu repositorio con GitHub y haz tu primer `push`

Copia la dirección de la pestaña que dejaste abierta en el paso 1 (botón de copiar junto a `https://github.com/<tu-usuario>/taller-java.git`) y agrégala como remoto con el nombre `origin`:

```bash
git remote add origin https://github.com/<tu-usuario>/taller-java.git
git remote -v
```

**Debes ver** (dos líneas, con **tu** usuario):

```
origin	https://github.com/<tu-usuario>/taller-java.git (fetch)
origin	https://github.com/<tu-usuario>/taller-java.git (push)
```

Revisa letra por letra: tu usuario y `taller-java`. Si algo está mal escrito, corrígelo **antes** de seguir (ver [Si algo falla](#si-algo-falla)).

Sube tu rama `main`:

```bash
git push -u origin main
```

La primera vez, **Git Credential Manager** abre una ventana o el navegador para que inicies sesión en GitHub. Elige **Sign in with your browser**, autoriza con **tu** cuenta y regresa a Git Bash.

**Debes ver** (después de unas líneas `Enumerating objects`, `Counting objects`, `Writing objects`):

```
To https://github.com/<tu-usuario>/taller-java.git
 * [new branch]      main -> main
branch 'main' set up to track 'origin/main'.
```

`-u` deja enlazada tu rama `main` con la de GitHub: desde ahora basta con `git push` y `git pull`, sin repetir `origin main`.

**Comprobación:** recarga la página de tu repositorio en GitHub. Ves `README.md` y la carpeta `ejercicios`, y arriba dice **3 commits**. Entra a `ejercicios/M01-repaso-poo`: hay `pom.xml`, `README.md` y `src`, **sin** carpeta `target`.

## Git 3: un cambio, `git diff` y otro `push` (paso 9)

### Paso 9. Ve un cambio con `git diff` y súbelo

1. En VS Code, en `participante.md`, escribe la fecha de hoy en lugar del `_____` de la fila **Fecha** y guarda.
2. Antes de guardarlo en Git, mira qué cambió:

   ```bash
   git status
   git diff
   ```

   **Debes ver:** `git status` lista `modified:   ejercicios/M02-entorno/participante.md` en *Changes not staged for commit*, y `git diff` muestra:

   ```
   diff --git a/ejercicios/M02-entorno/participante.md b/ejercicios/M02-entorno/participante.md
   ...
    | URL de mi repositorio | https://github.com/<tu-usuario>/taller-java |
   -| Fecha | _____ |
   +| Fecha | 30/11/2026 |
   ```

   La línea con `-` (en rojo) es como estaba; la línea con `+` (en verde), como quedó. Si la salida no cabe en la pantalla, avanza con la barra espaciadora y sal con `q`.

3. Guárdalo y súbelo:

   ```bash
   git add ejercicios/M02-entorno/participante.md
   git commit -m "Completa mis datos"
   git push
   ```

   **Debes ver:** `[main e30f4a1] Completa mis datos` con `1 file changed, 1 insertion(+), 1 deletion(-)`, y al final del `push`:

   ```
   To https://github.com/<tu-usuario>/taller-java.git
      2d97cd5..e30f4a1  main -> main
   ```

   `2d97cd5..e30f4a1` quiere decir que GitHub pasó de tu commit anterior al nuevo.

## Git 4: una rama de prueba y tu tag `m02` (pasos 10 a 13)

### Paso 10. Una rama de prueba

Una rama es una línea de trabajo aparte. Crea una, haz un commit en ella y regresa a `main`:

```bash
git switch -c prueba
```

**Debes ver:** `Switched to a new branch 'prueba'`.

1. En VS Code, agrega al final de `participante.md` la línea `Esta línea solo existe en la rama prueba.` y guarda.
2. Crea el commit y regresa a `main`:

   ```bash
   git add ejercicios/M02-entorno/participante.md
   git commit -m "Prueba en una rama"
   git switch main
   ```

   **Debes ver:** `[prueba 2be42c8] Prueba en una rama` y después `Switched to branch 'main'`.

**Comprobación:** en VS Code, la línea que agregaste **desapareció** de `participante.md`: ese cambio vive solo en la rama `prueba`.

Ahora borra la rama:

```bash
git branch -d prueba
```

**Debes ver** que Git **se niega**, para protegerte:

```
error: the branch 'prueba' is not fully merged
hint: If you are sure you want to delete it, run 'git branch -D prueba'
```

Su commit no está en `main` y se perdería. Como era solo una prueba, bórrala a la fuerza con `-D` (mayúscula):

```bash
git branch -D prueba
git branch
```

**Debes ver:** `Deleted branch prueba (was 2be42c8).` y después `git branch` muestra solo `* main`.

### Paso 11. Trae cambios con `git pull`

`git pull` baja de GitHub lo que haya en tu repositorio y no tengas en tu equipo:

```bash
git pull
```

**Debes ver:** `Already up to date.` Todo lo que hay en GitHub lo subiste tú desde este equipo. Lo usarás cuando trabajes desde otro equipo, o si algún día editas un archivo directamente en la página de GitHub.

### Paso 12. Tu entregable: el tag `m02`

Un tag es una etiqueta fija sobre un commit. El tag `m02` marca cómo quedó tu repositorio al terminar el módulo:

```bash
git status
git tag m02
git push origin m02
```

`git status` debe decir `nothing to commit, working tree clean` antes de crear el tag. El `push` del tag responde:

```
To https://github.com/<tu-usuario>/taller-java.git
 * [new tag]         m02 -> m02
```

Comprueba toda tu historia de un vistazo:

```bash
git log --oneline --decorate
```

**Debes ver:**

```
e30f4a1 (HEAD -> main, tag: m02, origin/main) Completa mis datos
2d97cd5 Agrega mi hola-maven corregido
b0047cd Agrega mi M01 resuelto
03e45f4 Primer commit
```

`tag: m02` y `origin/main` en la misma línea que tu último commit: el tag está ahí y GitHub tiene todo lo que tú tienes. No aparece `Prueba en una rama`.

**Comprobación en GitHub:** en tu repositorio, abre el selector que dice `main` → pestaña **Tags**: aparece **`m02`**.

### Paso 13. Registra tu repositorio con el instructor

Cuando el instructor pase a tu lugar (o te llame), dicta o escribe en su registro:

- tu **usuario de GitHub**, y
- la **URL de tu repositorio**: `https://github.com/<tu-usuario>/taller-java`

El instructor revisa tu repositorio desde ahí en cada módulo.

## Para recordar: `git clone`

Si mañana se descompone tu equipo, no pierdes nada: en cualquier otro equipo con Git recuperas tu repositorio completo, con toda su historia, con

```bash
git clone https://github.com/<tu-usuario>/taller-java.git
```

Hoy no lo necesitas: tu repositorio ya está en tu equipo.

## Terminado cuando

- [ ] `https://github.com/<tu-usuario>/taller-java` existe, es público y se ven tus archivos
- [ ] `git log --oneline` muestra tus **4** commits, de abajo arriba: `Primer commit`, `Agrega mi M01 resuelto`, `Agrega mi hola-maven corregido`, `Completa mis datos`
- [ ] `git remote -v` muestra `origin` con **tu** usuario
- [ ] `participante.md` tiene tu nombre, tu usuario, tu URL y la fecha
- [ ] En GitHub no hay ninguna carpeta `target`
- [ ] `git branch` muestra solo `* main` (no queda la rama `prueba`)
- [ ] El tag **`m02`** aparece en GitHub
- [ ] El instructor registró tu usuario y la URL de tu repositorio

## Si algo falla

| Lo que ves | Qué pasa | Qué hacer |
|---|---|---|
| `git push -u origin main` responde `! [rejected]        main -> main (fetch first)` y `hint: Updates were rejected because the remote contains work that you do not have locally.` | Creaste el repositorio en GitHub **con** README (o con `.gitignore` o licencia): ya tiene un commit que tu equipo no tiene | **Avisa al instructor.** No hagas `git pull`: las dos historias no tienen nada en común y terminarías en un conflicto. Con el instructor: en GitHub, entra a tu repositorio → **Settings** → hasta abajo, en **Danger Zone**, **Delete this repository**; confirma y créalo otra vez **vacío** (paso 1) con el mismo nombre. La URL es la misma, así que solo repite `git push -u origin main`. Nunca uses `--force` ni `--allow-unrelated-histories` |
| Después del primer `push`, `git push` responde `! [rejected]        main -> main (fetch first)` | Editaste algo directamente en la página de GitHub y tu equipo no tiene ese commit | `git pull` y luego `git push`. Si `git pull` habla de un conflicto, avisa al instructor |
| `git push` responde `remote: Permission to <tu-usuario>/taller-java.git denied to <otro-usuario>.` y `The requested URL returned error: 403` | El equipo tiene guardada la cuenta de GitHub de otra persona (de un curso anterior, por ejemplo) | Menú Inicio → **Administrador de credenciales** → **Credenciales de Windows** → elimina la entrada `git:https://github.com` → repite `git push -u origin main` e inicia sesión con **tu** cuenta |
| `git push` responde `remote: Repository not found.` y `fatal: repository 'https://github.com/.../taler-java.git/' not found` | La URL de `origin` está mal escrita (tu usuario, o `taller-java`) o el repositorio no existe todavía | `git remote -v` para ver cómo quedó. Corrígela con `git remote set-url origin https://github.com/<tu-usuario>/taller-java.git`, revisa con `git remote -v` y repite el `push` |
| `git remote add origin ...` responde `error: remote origin already exists.` | Ya habías agregado `origin` (quizá con un error) | No se agrega dos veces: corrígelo con `git remote set-url origin https://github.com/<tu-usuario>/taller-java.git` y revisa con `git remote -v` |
| `git status` dice `On branch master`, o el `push` responde `error: src refspec main does not match any` | Hiciste `git init` antes de configurar `init.defaultBranch main` (paso 2), y tu rama se llama `master` | Renómbrala: `git branch -m main`. Revisa con `git branch` (debe decir `* main`) y repite el `push`. Configura el paso 2 para que no vuelva a pasar |
| `git commit` responde `Author identity unknown` y `*** Please tell me who you are.` | Te saltaste el paso 2 | Haz los `git config --global` de `user.name` y `user.email` del paso 2 y repite el commit |
| Después de `git commit` se abre en la terminal un editor raro (una pantalla con `~` a la izquierda) | Escribiste `git commit` sin `-m "mensaje"`, y Git abrió el editor *vim* para que escribas el mensaje | Pulsa `Esc`, escribe `:q!` y Enter. Git responde `Aborting commit due to empty commit message.` (no pasó nada). Repite con `-m "mensaje"` |
| `git status` (o `git commit`) lista archivos dentro de `target/` | Falta el `.gitignore` en tu carpeta `taller-java/`, o está en otra carpeta | **No** hagas el commit. Saca `target/` del área de preparación con `git rm -r --cached ejercicios/M01-repaso-poo/target` (o la ruta que aparezca) y avisa al instructor para recuperar el `.gitignore` |
| `fatal: not a git repository (or any of the parent directories): .git` | Estás en una carpeta fuera de tu repositorio | `cd ~/Documents/taller-java` y repite el comando |
| `git init` dijo `Initialized empty Git repository in` con otra ruta (por ejemplo `C:/Users/<tu-usuario-de-windows>/.git/`) | Hiciste `git init` en una carpeta equivocada | No borres nada por tu cuenta: avisa al instructor |
| `git commit` responde `no changes added to commit` o `nothing to commit` | Olvidaste `git add`, o no guardaste el archivo en VS Code | Guarda (`Ctrl+S`), haz `git add <archivo>` y repite el commit |
| La ventana de inicio de sesión de GitHub no aparece y el `push` se queda esperando | Git Credential Manager abrió el navegador en segundo plano | Busca la pestaña o ventana nueva del navegador. Si no está, cancela con `Ctrl+C` y repite el `push`; si vuelve a pasar, avisa al instructor |
| `git push origin m02` responde `error: src refspec m02 does not match any` | No creaste el tag | `git tag m02` y repite el `push` |
| `git tag m02` responde `fatal: tag 'm02' already exists` | Ya lo habías creado | Solo súbelo: `git push origin m02` |
| Tu commit en GitHub aparece con otro nombre o sin tu foto | `user.email` no coincide con el correo de tu cuenta de GitHub | Corrígelo con `git config --global user.email "..."`: los commits nuevos ya saldrán bien. Avisa al instructor |
