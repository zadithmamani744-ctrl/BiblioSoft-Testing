# Cómo integrar BiblioSoft en tu repositorio sin perder trabajos

> Repositorio esperado: `proyecto-final-testing`. Haz primero una copia de seguridad de la carpeta del repositorio.

## A. Actualizar la rama del proyecto final

1. Abre en IntelliJ la carpeta de tu repositorio que ya está conectada a GitHub (no abras una carpeta nueva si quieres conservar el remoto).
2. Abre **Terminal** y ejecuta:

```bash
git status
git remote -v
git branch -a
```

3. Si `git status` muestra cambios tuyos sin guardar, haz commit antes de continuar o guarda una copia. No continúes si no sabes qué cambios son.
4. Cambia a la rama final que ya existe:

```bash
git switch rama-05-proyecto-final
git pull origin rama-05-proyecto-final
```

Si el nombre no aparece en `git branch -a`, no crees otra rama a ciegas: revisa el nombre exacto en GitHub.

5. Descomprime el ZIP actualizado en otra carpeta. Copia el contenido de `proyecto-final-pruebas` a la carpeta raíz del repositorio abierto en IntelliJ. Revisa los avisos de reemplazo antes de aceptar. Conserva carpetas/archivos que no estén en el ZIP.
6. Comprueba qué cambiará:

```bash
git status
git diff --stat
```

7. Sube los cambios:

```bash
git add README.md README_BIBLIO.md GITHUB_RAMAS.md pom.xml web api db src/test/java/base/BiblioBaseTest.java src/test/java/pages/BiblioPage.java src/test/java/tests/BiblioTest.java testng.xml .gitignore
git commit -m "Integra BiblioSoft con MySQL y Selenium"
git push origin rama-05-proyecto-final
```

Si alguna ruta no existe en tu copia, revisa la estructura antes de ejecutar `git add`.

## B. Llevar pruebas a las ramas de Selenium y automatización

No copies la aplicación completa a todas las ramas. En `rama-03-selenium` incorpora los archivos de Page Object y pruebas Selenium; en `rama-04-automatizacion` incorpora los archivos de configuración/ejecución de TestNG que correspondan a tu trabajo. Antes de cada cambio:

```bash
git switch rama-03-selenium
git pull origin rama-03-selenium
git status
```

Copia únicamente los archivos que correspondan a esa rama, revisa `git diff`, y luego:

```bash
git add src/test/java/pages/BiblioPage.java src/test/java/base/BiblioBaseTest.java src/test/java/tests/BiblioTest.java
git commit -m "Agrega pruebas Selenium de BiblioSoft"
git push origin rama-03-selenium
```

Para la rama de automatización:

```bash
git switch rama-04-automatizacion
git pull origin rama-04-automatizacion
```

Copia únicamente los archivos de automatización que tu docente haya solicitado, revisa los cambios, y realiza `git add`, `git commit` y `git push` con esa rama. No reemplaces todos sus archivos por los de la rama final.

## C. Volver a la rama final

```bash
git switch rama-05-proyecto-final
git status
```

En IntelliJ, el nombre de la rama activa aparece en la parte inferior derecha o en el widget Git. Confírmalo con `git branch --show-current`.

**Nunca uses `git push --force`, `git reset --hard` ni borres ramas para resolver conflictos.** Si Git informa un conflicto, detente y revisa los archivos antes de continuar.
