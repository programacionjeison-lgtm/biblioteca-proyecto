package co.edu.biblioteca.springboot.aplicacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Clase principal de la aplicación Spring Boot para el módulo de la biblioteca.
 * Anotada con @SpringBootApplication para habilitar la configuración automática,
 * el escaneo de componentes y la funcionalidad de aplicación web.
 *
 * Estándares de nomenclatura aplicados:
 * - Clase: PascalCase (BibliotecaAplicacion)
 * - Métodos: camelCase (main)
 */
@SpringBootApplication
@ComponentScan(basePackages = "co.edu.biblioteca.springboot")
@EntityScan(basePackages = "co.edu.biblioteca.springboot.modelo")
@EnableJpaRepositories(basePackages = "co.edu.biblioteca.springboot.repositorio")
public class BibliotecaAplicacion {

    /**
     * Punto de entrada de la aplicación Spring Boot.
     *
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(BibliotecaAplicacion.class, args);
    }
}