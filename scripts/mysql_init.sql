-- 1) Base de datos de Mascotas
CREATE DATABASE IF NOT EXISTS mascotas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE mascotas_db;

CREATE TABLE IF NOT EXISTS mascotas (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  especie VARCHAR(50) NOT NULL,
  raza VARCHAR(100),
  fecha_nacimiento DATE,
  duenio_nombre VARCHAR(120) NOT NULL,
  duenio_telefono VARCHAR(40),
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO mascotas (nombre, especie, raza, fecha_nacimiento, duenio_nombre, duenio_telefono) VALUES
('Luna', 'perro', 'Labrador', '2020-05-10', 'Ana Pérez', '3001234567'),
('Michi', 'gato', 'Criollo', '2019-11-01', 'Carlos Gómez', '3107654321');

-- 2) Base de datos de Citas
CREATE DATABASE IF NOT EXISTS citas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE citas_db;

CREATE TABLE IF NOT EXISTS citas (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  mascota_id BIGINT NOT NULL,
  fecha DATETIME NOT NULL,
  motivo VARCHAR(255) NOT NULL,
  veterinario VARCHAR(120) NOT NULL,
  estado VARCHAR(40) NOT NULL DEFAULT 'PROGRAMADA',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  INDEX idx_mascota (mascota_id)
);

INSERT INTO citas (mascota_id, fecha, motivo, veterinario, estado) VALUES
(1, '2025-10-20 10:00:00', 'Vacunación', 'Dra. Ruiz', 'PROGRAMADA'),
(2, '2025-10-21 15:30:00', 'Control general', 'Dr. López', 'PROGRAMADA');
