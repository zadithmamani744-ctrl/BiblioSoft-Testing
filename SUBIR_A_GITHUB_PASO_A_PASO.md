# Subir este proyecto a GitHub desde IntelliJ (Windows)

## Antes de empezar

Este ZIP contiene el proyecto, no contiene la carpeta interna `.git`. Eso es intencional: no reemplaza ni mezcla historiales de Git anteriores.

1. Descomprime el ZIP en una carpeta nueva, por ejemplo `C:\Users\YESSMI\Documents\BiblioSoft-listo`.
2. En IntelliJ usa **File > Open** y abre la carpeta `proyecto-final-pruebas` que esta dentro del ZIP.
3. Abre **View > Tool Windows > Terminal** (o presiona `Alt + F12`).
4. Ejecuta estos comandos, uno por uno:

```powershell
git rev-parse --show-toplevel
git status
git remote -v
```

Si `git rev-parse --show-toplevel` muestra `C:\Users\YESSMI` u otra carpeta que no sea la carpeta `proyecto-final-pruebas`, DETENTE. No ejecutes `git add .`. Estas instrucciones no deben usarse desde una carpeta padre equivocada.

## Preparar el repositorio correcto

Si vas a usar el repositorio que ya tienes en GitHub, abre en IntelliJ la carpeta local correcta de ese repositorio (la que contiene su `.git`). Antes de copiar archivos, haz una copia de seguridad de esa carpeta. Copia despues los archivos del proyecto de este ZIP a esa carpeta, revisando los reemplazos y conservando archivos que no esten en el ZIP.

Comprueba que el remoto sea el repositorio esperado:

```powershell
git remote -v
```

En tu caso, anteriormente aparecio `https://github.com/zadithmamani744-ctrl/trabajo_1.git`. Si aparece otro repositorio, no cambies el remoto sin verificarlo primero.

## Guardar y subir el trabajo a la rama actual

Primero mira la rama y los cambios:

```powershell
git branch --show-current
git status
```

Cuando confirmes que estas en la rama correcta y que solo aparecen archivos de este proyecto, guarda los archivos:

```powershell
git add README.md README_BIBLIO.md SUBIR_A_GITHUB_PASO_A_PASO.md GITHUB_RAMAS.md .gitignore pom.xml web api db src postman testng.xml testng-crossbrowser.xml testng-db.xml docs evidencias
git status
git commit -m "Actualiza proyecto de pruebas y BiblioSoft"
git push -u origin NOMBRE-DE-LA-RAMA
```

Sustituye `NOMBRE-DE-LA-RAMA` por el nombre exacto que mostro `git branch --show-current`. No copies literalmente ese texto de ejemplo.

## Subir las otras ramas

Una rama local se sube con:

```powershell
git push -u origin NOMBRE-DE-LA-RAMA
```

Repite solo despues de verificar cada rama con `git branch --list` y comprobar que contiene el trabajo esperado. No crees ramas nuevas ni elimines las existentes sin revisar su contenido. Para ver ramas locales y remotas:

```powershell
git branch -a
```

## Seguridad

- No subas carpetas personales de Windows, `.ssh`, `AppData`, OneDrive ni contrasenas.
- No uses `git add .` hasta confirmar que el repositorio raiz es exactamente el proyecto.
- No uses `git push --force`, `git reset --hard` ni borres ramas para resolver problemas.
- Si aparece un conflicto o un mensaje que no entiendes, detente y guarda una captura para revisarlo.
