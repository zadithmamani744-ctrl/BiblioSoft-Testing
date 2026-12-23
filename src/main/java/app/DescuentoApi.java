package app;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.net.URLDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * API sencilla del proyecto. Expone por HTTP la clase Descuento y un login de prueba,
 * para poder probarlos con Postman y Newman (pruebas de integración).
 *
 * Para encenderla: clic derecho en esta clase, Run 'DescuentoApi.main()'.
 * Queda escuchando en http://localhost:8080 hasta que se detenga (botón cuadrado rojo).
 */
public class DescuentoApi {

    private static final int PUERTO = 8080;
    private static final Descuento DESCUENTO = new Descuento();

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(PUERTO), 0);
        server.createContext("/health", DescuentoApi::health);
        server.createContext("/descuento", DescuentoApi::descuento);
        server.createContext("/login", DescuentoApi::login);
        server.start();
        System.out.println("API encendida en http://localhost:" + PUERTO);
        System.out.println("Rutas: GET /health | GET /descuento?monto=200&cliente=false | POST /login");
    }

    // GET /health
    private static void health(HttpExchange ex) throws IOException {
        responder(ex, 200, "{\"estado\":\"ok\"}");
    }

    // GET /descuento?monto=200&cliente=true
    private static void descuento(HttpExchange ex) throws IOException {
        if (!"GET".equals(ex.getRequestMethod())) {
            responder(ex, 405, "{\"error\":\"Metodo no permitido\"}");
            return;
        }
        Map<String, String> q = parametros(ex.getRequestURI().getRawQuery());
        double monto;
        try {
            monto = Double.parseDouble(q.getOrDefault("monto", ""));
            if (!Double.isFinite(monto)) {
                throw new NumberFormatException("monto no finito");
            }
        } catch (NumberFormatException e) {
            responder(ex, 400, "{\"error\":\"monto invalido\"}");
            return;
        }
        String valorCliente = q.getOrDefault("cliente", "false");
        if (!"true".equalsIgnoreCase(valorCliente) && !"false".equalsIgnoreCase(valorCliente)) {
            responder(ex, 400, "{\"error\":\"cliente debe ser true o false\"}");
            return;
        }
        boolean cliente = Boolean.parseBoolean(valorCliente);
        double total = Math.round(DESCUENTO.calcular(monto, cliente) * 100.0) / 100.0;
        responder(ex, 200, String.format(Locale.US,
                "{\"monto\":%s,\"cliente\":%s,\"total\":%s}", monto, cliente, total));
    }

    // POST /login   cuerpo: {"usuario":"standard_user","clave":"secret_sauce"}
    private static void login(HttpExchange ex) throws IOException {
        if (!"POST".equals(ex.getRequestMethod())) {
            responder(ex, 405, "{\"error\":\"Metodo no permitido\"}");
            return;
        }
        String cuerpo = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        String usuario = campo(cuerpo, "usuario");
        String clave = campo(cuerpo, "clave");

        if ("locked_out_user".equals(usuario) && "secret_sauce".equals(clave)) {
            responder(ex, 403, "{\"acceso\":false,\"motivo\":\"usuario bloqueado\"}");
        } else if (usuario.matches("standard_user|problem_user|performance_glitch_user|visual_user")
                && "secret_sauce".equals(clave)) {
            responder(ex, 200, "{\"acceso\":true,\"usuario\":\"" + usuario + "\"}");
        } else {
            responder(ex, 401, "{\"acceso\":false,\"motivo\":\"credenciales incorrectas\"}");
        }
    }

    // ---------- utilidades ----------
    private static Map<String, String> parametros(String query) {
        Map<String, String> mapa = new HashMap<>();
        if (query == null) return mapa;
        for (String par : query.split("&")) {
            String[] kv = par.split("=", 2);
            String clave = URLDecoder.decode(kv[0], StandardCharsets.UTF_8);
            String valor = kv.length > 1 ? URLDecoder.decode(kv[1], StandardCharsets.UTF_8) : "";
            mapa.put(clave, valor);
        }
        return mapa;
    }

    private static String campo(String json, String nombre) {
        Matcher m = Pattern.compile("\"" + nombre + "\"\\s*:\\s*\"([^\"]*)\"").matcher(json);
        return m.find() ? m.group(1) : "";
    }

    private static void responder(HttpExchange ex, int codigo, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(codigo, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }
}
