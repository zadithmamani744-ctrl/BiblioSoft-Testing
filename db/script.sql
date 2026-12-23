-- BiblioSoft: base de datos propia. No modifica dsi_yzmamani ni otras bases.
CREATE DATABASE IF NOT EXISTS bibliosoft_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bibliosoft_db;

CREATE TABLE IF NOT EXISTS libros (
  id INT AUTO_INCREMENT PRIMARY KEY,
  titulo VARCHAR(120) NOT NULL,
  autor VARCHAR(100) NOT NULL,
  categoria VARCHAR(50) NOT NULL,
  creado_en TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_libros_titulo (titulo),
  INDEX idx_libros_categoria (categoria)
) ENGINE=InnoDB;

-- Datos de ejemplo: solo se insertan si la tabla está vacía.
INSERT INTO libros (titulo, autor, categoria)
SELECT * FROM (
  SELECT 'El principito' titulo, 'Antoine de Saint-Exupéry' autor, 'Infantil' categoria UNION ALL
  SELECT 'Cien años de soledad', 'Gabriel García Márquez', 'Novela' UNION ALL
  SELECT 'Breve historia del tiempo', 'Stephen Hawking', 'Ciencia'
) AS ejemplos
WHERE NOT EXISTS (SELECT 1 FROM libros LIMIT 1);
