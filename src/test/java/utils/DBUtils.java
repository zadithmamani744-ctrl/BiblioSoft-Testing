package utils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Sesión 15: carga usuarios de prueba desde MySQL/XAMPP. */
public final class DBUtils {
    private static final String URL = System.getenv().getOrDefault(
            "TEST_DB_URL", "jdbc:mysql://localhost:3306/pruebas_db?useSSL=false&serverTimezone=UTC");
    private static final String USER = System.getenv().getOrDefault("TEST_DB_USER", "root");
    private static final String PASS = System.getenv().getOrDefault("TEST_DB_PASS", "");

    private DBUtils() { }

    public static Object[][] leerUsuarios() {
        List<Object[]> lista = new ArrayList<>();
        String sql = "SELECT usuario, clave, debe_entrar FROM usuarios_prueba ORDER BY id";

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Object[]{
                        rs.getString("usuario"),
                        rs.getString("clave"),
                        rs.getBoolean("debe_entrar")
                });
            }
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "No se pudo leer MySQL. Enciende MySQL en XAMPP y ejecuta db/script.sql. Detalle: "
                            + e.getMessage(), e);
        }

        if (lista.isEmpty()) {
            throw new IllegalStateException("La tabla usuarios_prueba no contiene datos.");
        }
        return lista.toArray(new Object[0][]);
    }
}
