<?php
declare(strict_types=1);
header('Content-Type: application/json; charset=utf-8');
header('X-Content-Type-Options: nosniff');

// Configuración local XAMPP. Cambia estos valores si tu MySQL usa otra clave/puerto.
$host = getenv('BIBLIO_DB_HOST') ?: '127.0.0.1';
$port = getenv('BIBLIO_DB_PORT') ?: '3306';
$db   = getenv('BIBLIO_DB_NAME') ?: 'bibliosoft_db';
$user = getenv('BIBLIO_DB_USER') ?: 'root';
$pass = getenv('BIBLIO_DB_PASS') ?: '';

try {
    $pdo = new PDO("mysql:host={$host};port={$port};dbname={$db};charset=utf8mb4", $user, $pass, [
        PDO::ATTR_ERRMODE => PDO::ERRMODE_EXCEPTION,
        PDO::ATTR_DEFAULT_FETCH_MODE => PDO::FETCH_ASSOC,
        PDO::ATTR_EMULATE_PREPARES => false,
    ]);
} catch (PDOException $e) {
    http_response_code(500);
    echo json_encode(['ok' => false, 'mensaje' => 'No se pudo conectar con MySQL. Revisa api/config.php y ejecuta db/script.sql.']);
    exit;
}

function responder(array $datos, int $codigo = 200): never {
    http_response_code($codigo);
    echo json_encode($datos, JSON_UNESCAPED_UNICODE);
    exit;
}
