<?php
declare(strict_types=1);
require __DIR__ . '/config.php';
$metodo = $_SERVER['REQUEST_METHOD'] ?? 'GET';

if ($metodo === 'GET') {
    $buscar = trim($_GET['buscar'] ?? '');
    $categoria = trim($_GET['categoria'] ?? '');
    $sql = 'SELECT id, titulo, autor, categoria FROM libros WHERE 1=1';
    $params = [];
    if ($buscar !== '') { $sql .= ' AND (titulo LIKE :buscarTitulo OR autor LIKE :buscarAutor)'; $params[':buscarTitulo'] = '%' . $buscar . '%'; $params[':buscarAutor'] = '%' . $buscar . '%'; }
    if ($categoria !== '') { $sql .= ' AND categoria = :categoria'; $params[':categoria'] = $categoria; }
    $sql .= ' ORDER BY creado_en DESC, id DESC';
    $stmt = $pdo->prepare($sql); $stmt->execute($params);
    responder(['ok' => true, 'libros' => $stmt->fetchAll()]);
}

if ($metodo === 'POST') {
    $datos = json_decode(file_get_contents('php://input'), true) ?? [];
    $titulo = trim((string)($datos['titulo'] ?? ''));
    $autor = trim((string)($datos['autor'] ?? ''));
    $categoria = trim((string)($datos['categoria'] ?? ''));
    $categorias = ['Novela','Ciencia','Historia','Infantil','Tecnología','Educación'];
    if ($titulo === '' || $autor === '' || $categoria === '') responder(['ok'=>false,'mensaje'=>'Completa todos los campos.'], 422);
    if (mb_strlen($titulo) > 120 || mb_strlen($autor) > 100 || !in_array($categoria, $categorias, true)) responder(['ok'=>false,'mensaje'=>'Verifica los datos ingresados.'], 422);
    $stmt = $pdo->prepare('INSERT INTO libros (titulo, autor, categoria) VALUES (:titulo, :autor, :categoria)');
    $stmt->execute([':titulo'=>$titulo, ':autor'=>$autor, ':categoria'=>$categoria]);
    responder(['ok'=>true,'mensaje'=>'Libro registrado correctamente.','id'=>(int)$pdo->lastInsertId()], 201);
}

if ($metodo === 'DELETE') {
    $datos = json_decode(file_get_contents('php://input'), true) ?? [];
    $id = filter_var($datos['id'] ?? null, FILTER_VALIDATE_INT);
    if (!$id || $id < 1) responder(['ok'=>false,'mensaje'=>'Identificador de libro no válido.'], 422);
    $stmt = $pdo->prepare('DELETE FROM libros WHERE id = :id'); $stmt->execute([':id'=>$id]);
    if ($stmt->rowCount() === 0) responder(['ok'=>false,'mensaje'=>'No se encontró el libro.'], 404);
    responder(['ok'=>true,'mensaje'=>'Libro eliminado correctamente.']);
}

header('Allow: GET, POST, DELETE');
responder(['ok'=>false,'mensaje'=>'Método no permitido.'], 405);
