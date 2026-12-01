-- Script de creación de la base de datos y tablas para el módulo JDBC de la biblioteca.
-- Este esquema es coherente con el backend existente (Node.js/Express) del proyecto.
--
-- Ejecutar en MySQL antes de correr las pruebas del módulo Java.

-- Crear base de datos si no existe
CREATE DATABASE IF NOT EXISTS `biblioteca`
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `biblioteca`;

-- Tabla: autores
CREATE TABLE IF NOT EXISTS `autores` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `nombre` VARCHAR(100) NOT NULL,
    `nacionalidad` VARCHAR(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla: categorias
CREATE TABLE IF NOT EXISTS `categorias` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `nombre` VARCHAR(80) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla: libros
CREATE TABLE IF NOT EXISTS `libros` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `isbn` VARCHAR(20) NOT NULL UNIQUE,
    `titulo` VARCHAR(150) NOT NULL,
    `anio_publicacion` YEAR DEFAULT NULL,
    `disponible` TINYINT(1) NOT NULL DEFAULT 1,
    `autor_id` INT NOT NULL,
    `categoria_id` INT NOT NULL,
    CONSTRAINT `fk_libros_autor` FOREIGN KEY (`autor_id`) REFERENCES `autores` (`id`),
    CONSTRAINT `fk_libros_categoria` FOREIGN KEY (`categoria_id`) REFERENCES `categorias` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla: socios
CREATE TABLE IF NOT EXISTS `socios` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `documento` VARCHAR(20) NOT NULL UNIQUE,
    `nombre` VARCHAR(100) NOT NULL,
    `correo` VARCHAR(100) NOT NULL,
    `telefono` VARCHAR(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla: prestamos
CREATE TABLE IF NOT EXISTS `prestamos` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `libro_id` INT NOT NULL,
    `socio_id` INT NOT NULL,
    `fecha_prestamo` DATE NOT NULL DEFAULT (CURRENT_DATE),
    `fecha_devolucion` DATE DEFAULT NULL,
    CONSTRAINT `fk_prestamos_libro` FOREIGN KEY (`libro_id`) REFERENCES `libros` (`id`),
    CONSTRAINT `fk_prestamos_socio` FOREIGN KEY (`socio_id`) REFERENCES `socios` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Datos de prueba mínimos para validar el CRUD de libros
INSERT IGNORE INTO `autores` (`nombre`, `nacionalidad`) VALUES
    ('Robert C. Martin', 'Estadounidense'),
    ('Eric Freeman', 'Estadounidense');

INSERT IGNORE INTO `categorias` (`nombre`) VALUES
    ('Programación'),
    ('Diseño de Software');

INSERT IGNORE INTO `libros` (`isbn`, `titulo`, `anio_publicacion`, `disponible`, `autor_id`, `categoria_id`) VALUES
    ('978-0-13235088-4', 'Clean Code', 2008, 1, 1, 1),
    ('978-0-59600-712-6', 'Head First Design Patterns', 2004, 1, 2, 1);

SELECT 'Esquema y datos de prueba creados correctamente' AS mensaje;
