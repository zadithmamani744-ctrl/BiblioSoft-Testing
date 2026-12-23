-- Base de datos independiente para la práctica anterior de login SauceDemo.
-- Se conserva para no romper LoginBDTest/DBUtils.
CREATE DATABASE IF NOT EXISTS pruebas_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pruebas_db;

CREATE TABLE IF NOT EXISTS usuarios_prueba (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario VARCHAR(80) NOT NULL,
    clave VARCHAR(120) NOT NULL,
    debe_entrar BOOLEAN NOT NULL
);

DELETE FROM usuarios_prueba;
INSERT INTO usuarios_prueba (usuario, clave, debe_entrar) VALUES
('standard_user', 'secret_sauce', TRUE),
('locked_out_user', 'secret_sauce', FALSE),
('standard_user', 'clave_mala', FALSE),
('problem_user', 'secret_sauce', TRUE);
