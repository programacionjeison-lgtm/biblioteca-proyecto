-- Script de base de datos para el módulo Spring Boot de la biblioteca.
-- Ejecutar en MySQL antes de iniciar la aplicación si se desea iniciar desde cero.
-- Nota: Con spring.jpa.hibernate.ddl-auto=update, las tablas se crean automáticamente.

CREATE DATABASE IF NOT EXISTS `biblioteca`
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `biblioteca`;

CREATE TABLE IF NOT EXISTS `autores` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `nombre` VARCHAR(100) NOT NULL,
    `nacionalidad` VARCHAR(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `categorias` (
    `id` INT AUTO_INCREMENT PRIMARY KEY,
    `nombre` VARCHAR(80) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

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

-- Datos de prueba
INSERT IGNORE INTO `autores` (`nombre`, `nacionalidad`) VALUES
    ('Robert C. Martin', 'Estadounidense'),
    ('Eric Freeman', 'Estadounidense');

INSERT IGNORE INTO `categorias` (`nombre`) VALUES
    ('Programación'),
    ('Diseño de Software');

INSERT IGNORE INTO `libros` (`isbn`, `titulo`, `anio_publicacion`, `disponible`, `autor_id`, `categoria_id`) VALUES
    ('978-0-13235088-4', 'Clean Code', 2008, 1, 1, 1),
    ('978-0-59600-712-6', 'Head First Design Patterns', 2004, 1, 2, 1);
