-- Proyecto: Sistema de Gestión de un Taller Mecánico
-- Base de datos: taller_mecanico
-- Motor: MySQL 8 / InnoDB
-- Este script crea la estructura y carga los registros de prueba del proyecto.

CREATE DATABASE IF NOT EXISTS taller_mecanico
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE taller_mecanico;

CREATE TABLE IF NOT EXISTS cliente (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    telefono VARCHAR(30),
    correo VARCHAR(150)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS vehiculo (
    id_vehiculo INT AUTO_INCREMENT PRIMARY KEY,
    patente VARCHAR(20) NOT NULL UNIQUE,
    marca VARCHAR(80) NOT NULL,
    modelo VARCHAR(80) NOT NULL,
    anio INT NOT NULL,
    id_cliente INT NOT NULL,
    CONSTRAINT fk_vehiculo_cliente
        FOREIGN KEY (id_cliente) REFERENCES cliente(id_cliente)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS servicio (
    id_servicio INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    precio DECIMAL(10,2) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS orden_trabajo (
    id_orden INT AUTO_INCREMENT PRIMARY KEY,
    id_vehiculo INT NOT NULL,
    fecha_ingreso DATE NOT NULL,
    fecha_entrega DATE NULL,
    estado VARCHAR(50) NOT NULL,
    observaciones VARCHAR(500),
    CONSTRAINT fk_orden_vehiculo
        FOREIGN KEY (id_vehiculo) REFERENCES vehiculo(id_vehiculo)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS detalle_orden (
    id_detalle INT AUTO_INCREMENT PRIMARY KEY,
    id_orden INT NOT NULL,
    id_servicio INT NOT NULL,
    cantidad INT NOT NULL,
    precio_aplicado DECIMAL(10,2) NOT NULL,
    CONSTRAINT fk_detalle_orden
        FOREIGN KEY (id_orden) REFERENCES orden_trabajo(id_orden),
    CONSTRAINT fk_detalle_servicio
        FOREIGN KEY (id_servicio) REFERENCES servicio(id_servicio)
) ENGINE=InnoDB;

-- Datos de prueba conocidos del proyecto.
-- INSERT IGNORE evita duplicar los IDs si ya existen en la base de datos.

INSERT IGNORE INTO cliente
    (id_cliente, nombre, apellido, telefono, correo)
VALUES
    (1, 'Roodensley', 'Pierre', '32455026', 'pierreroodensley3@gmail.com'),
    (2, 'Michelle', 'Arcila Alcaino', NULL, NULL);

INSERT IGNORE INTO vehiculo
    (id_vehiculo, patente, marca, modelo, anio, id_cliente)
VALUES
    (1, 'ABCD12', 'Toyota', 'Corolla', 2018, 1);

INSERT IGNORE INTO servicio
    (id_servicio, nombre, descripcion, precio)
VALUES
    (1, 'Cambio de aceite', 'Cambio de aceite de motor', 36000.00);

INSERT IGNORE INTO orden_trabajo
    (id_orden, id_vehiculo, fecha_ingreso, fecha_entrega, estado, observaciones)
VALUES
    (1, 1, '2026-12-13', NULL, 'En reparación', 'Mantención general');

INSERT IGNORE INTO detalle_orden
    (id_detalle, id_orden, id_servicio, cantidad, precio_aplicado)
VALUES
    (1, 1, 1, 1, 35000.00);
