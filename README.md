# Proyecto Final de Testing – BiblioSoft

Proyecto académico integrado para practicar pruebas de software. Incluye la aplicación web BiblioSoft, backend PHP, base de datos MySQL, pruebas automatizadas con Java/Selenium/TestNG, pruebas unitarias, una API de práctica y una colección Postman.

## Contenido principal

| Carpeta/archivo | Para qué sirve |
|---|---|
| `web/` | Interfaz de BiblioSoft (HTML, CSS y JavaScript). |
| `api/` | Backend PHP para consultar, registrar y eliminar libros. |
| `db/` | Scripts SQL para BiblioSoft y la práctica SauceDemo. |
| `src/main/` | Código Java de la lógica de descuentos y API de práctica. |
| `src/test/` | Pruebas JUnit y Selenium/TestNG, Page Objects, utilidades y capturas. |
| `postman/` | Colección de solicitudes para probar la API. |
| `docs/` | Notas de pruebas. |
| `pom.xml` | Dependencias y configuración Maven. |
| `testng*.xml` | Suites de ejecución de pruebas. |

## Requisitos

- JDK 17 o superior.
- IntelliJ IDEA con Maven.
- Google Chrome para las pruebas Selenium principales.
- XAMPP (Apache, PHP y MySQL) para ejecutar BiblioSoft con persistencia.

## Ejecutar BiblioSoft en local

1. Inicia Apache y MySQL desde XAMPP.
2. Copia las carpetas `web` y `api` a `C:/xampp/htdocs/bibliosoft/`.
3. Importa `db/script.sql` desde phpMyAdmin. Crea una base independiente `bibliosoft_db`; no modifica `dsi_yzmamani`.
4. Abre `http://localhost/bibliosoft/web/index.html`.
5. Comprueba la API en `http://localhost/bibliosoft/api/estado.php`.

La configuración local por defecto de `api/config.php` usa `127.0.0.1`, puerto `3306`, base `bibliosoft_db`, usuario `root` y contraseña vacía. Ajusta esos valores solo en tu equipo; nunca publiques contraseñas reales.

## Abrir en IntelliJ y ejecutar pruebas

1. En IntelliJ selecciona **File > Open** y abre la carpeta que contiene `pom.xml`.
2. Espera a que Maven descargue las dependencias.
3. Para pruebas unitarias, ejecuta `src/test/java/unit/DescuentoTest.java`.
4. Para pruebas web de SauceDemo, ejecuta `testng.xml`.
5. Para pruebas de BiblioSoft, primero inicia XAMPP y abre la aplicación en `http://localhost/bibliosoft/web/index.html`; luego ejecuta la suite `testng.xml` solo si la configuración de la suite apunta a BiblioSoft, o ejecuta `BiblioTest` desde IntelliJ.
6. Las capturas nuevas se guardan en `evidencias/capturas/`.

También puedes usar `mvn test` desde la terminal. Las pruebas que necesitan MySQL o sitios externos dependen de que esos servicios estén disponibles.

## Importante sobre GitHub

Este ZIP no incluye `.git` para evitar mezclar o sobrescribir el historial de tu repositorio actual. Lee `SUBIR_A_GITHUB_PASO_A_PASO.md` antes de copiar los archivos o ejecutar comandos Git. Verifica siempre que la raíz Git sea la carpeta correcta del proyecto, no `C:/Users/YESSMI`.

GitHub Pages solo publica contenido estático HTML/CSS/JavaScript; no ejecuta PHP ni MySQL. Para que el registro de libros se guarde en una base de datos en internet, el backend PHP y MySQL necesitan un servidor compatible.
