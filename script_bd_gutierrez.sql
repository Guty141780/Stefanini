CREATE DATABASE IF NOT EXISTS bd_gutierrez
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_general_ci;

USE bd_gutierrez;

CREATE TABLE IF NOT EXISTS person (
  id INT NOT NULL AUTO_INCREMENT,
  nombre VARCHAR(100) NOT NULL,
  apellido VARCHAR(100) NOT NULL,
  fecha_nacimiento DATE NOT NULL,
  puesto VARCHAR(150) NOT NULL,
  sueldo DECIMAL(10,2) NOT NULL,
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE USER IF NOT EXISTS 'conexion'@'localhost' IDENTIFIED BY 'conexion123';
GRANT ALL PRIVILEGES ON bd_gutierrez.* TO 'conexion'@'localhost';
FLUSH PRIVILEGES;

INSERT INTO person (nombre, apellido, fecha_nacimiento, puesto, sueldo) VALUES
  ('Juan', 'Perez', '1990-05-15', 'Desarrollador', 25000.00),
  ('Maria', 'Lopez', '1985-08-22', 'Analista', 30000.00),
  ('Carlos', 'Garcia', '1992-12-01', 'Tester', 20000.00);
