# BiblioSoft – Biblioteca web conectada a MySQL

Proyecto académico integrado con HTML, CSS, JavaScript, PHP, MySQL, Java, Maven, Selenium y TestNG.

## 1. Requisitos
- XAMPP con Apache, MySQL y PHP habilitados.
- Extensión PDO MySQL habilitada en PHP (normalmente viene activa en XAMPP).
- JDK 17 o superior, IntelliJ IDEA, Maven y Google Chrome.

## 2. Instalar la web en XAMPP
1. Copia la carpeta `web` y la carpeta `api` dentro de `C:/xampp/htdocs/bibliosoft/`.
2. Debe quedar `C:/xampp/htdocs/bibliosoft/web/index.html` y `C:/xampp/htdocs/bibliosoft/api/libros.php`.
3. Abre XAMPP Control Panel y enciende **Apache** y **MySQL**.
4. En el navegador abre `http://localhost/bibliosoft/web/index.html`.

## 3. Crear la base de datos
1. Entra a `http://localhost/phpmyadmin`.
2. Selecciona **Importar**.
3. Elige el archivo `db/script.sql` del proyecto y pulsa **Importar** o **Continuar**.
4. Se creará una base independiente llamada `bibliosoft_db` con su tabla `libros` y tres registros de ejemplo.

**Seguridad de tus datos:** este script solo crea/usa `bibliosoft_db`. No elimina ni modifica `dsi_yzmamani` ni otras bases. No ejecutes `DROP DATABASE`. El archivo `db/script_saucedemo.sql` conserva la base `pruebas_db` que utiliza la práctica anterior de login con `DBUtils`; no la confundas con la base de BiblioSoft.

## 4. Configurar MySQL
Abre `C:/xampp/htdocs/bibliosoft/api/config.php`. Por defecto usa host `127.0.0.1`, puerto `3306`, usuario `root`, contraseña vacía y base `bibliosoft_db`. Si tu instalación usa otra contraseña o puerto, modifica esos valores. No subas contraseñas reales a GitHub.

## 5. Comprobar conexión
Abre `http://localhost/bibliosoft/api/estado.php`. Debe responder `Conexión con MySQL correcta.`. Luego abre la web y verifica el indicador verde **Conectado a MySQL**. Registra un libro, actualiza el navegador y comprueba que sigue apareciendo.

## 6. Abrir en IntelliJ y ejecutar Selenium
1. Abre la carpeta que contiene `pom.xml`.
2. Espera a que Maven descargue dependencias.
3. Comprueba que XAMPP Apache y MySQL sigan encendidos.
4. Ejecuta `testng.xml` o desde la terminal: `mvn test`.
5. La URL por defecto es `http://localhost/bibliosoft/web/index.html`. Si usas otra, ejecuta `mvn test -Dbiblio.url=http://localhost/tu-ruta/web/index.html`.
6. Las capturas se guardan en `evidencias/capturas/`; el reporte de TestNG está en `target/surefire-reports/`.

## 7. Pruebas automatizadas
- Conexión visible con MySQL.
- Listado de libros guardados.
- Registro persistente en MySQL.
- Validación del formulario vacío.
- Búsqueda por título/autor.
- Filtro por categoría.
- Eliminación persistente.

## 8. Estructura
- `web/`: interfaz HTML, estilos y JavaScript.
- `api/`: backend PHP para listar, registrar y eliminar libros.
- `db/script.sql`: creación de base y tabla con datos iniciales.
- `src/test/java/base/`: navegador y configuración de pruebas.
- `src/test/java/pages/`: Page Object.
- `src/test/java/tests/`: pruebas TestNG.

## 9. GitHub y ramas
Trabaja sobre tu repositorio existente y conserva las ramas anteriores. Integra la aplicación completa en `rama-05-proyecto-final`; lleva los tests Selenium a `rama-03-selenium` y los componentes de TestNG/Page Object a `rama-04-automatizacion`. Antes de fusionar o copiar archivos, ejecuta `git status` y confirma la rama con `git branch --show-current`. No uses `git push --force`.
