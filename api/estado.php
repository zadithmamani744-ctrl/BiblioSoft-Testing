<?php
require __DIR__ . '/config.php';
try { $pdo->query('SELECT 1'); responder(['ok'=>true,'mensaje'=>'Conexión con MySQL correcta.']); }
catch (Throwable $e) { responder(['ok'=>false,'mensaje'=>'No se pudo verificar la base de datos.'],500); }
