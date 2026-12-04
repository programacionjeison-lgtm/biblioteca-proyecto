package co.edu.biblioteca.springboot.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad Libro para el módulo Spring Boot.
 * Mapea directamente con la tabla 'libros' de la base de datos MySQL.
 *
 * Estándares de nomenclatura aplicados:
 * - Clase: PascalCase (Libro)
 * - Atributos: camelCase (idLibro, isbn, titulo, ...)
 * - Métodos: camelCase (getIdLibro, setTitulo, isDisponible, ...)
 * - Constantes: ninguna en esta clase
 */
@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int idLibro;

    private String isbn;
    private String titulo;
    private int anioPublicacion;
    private boolean disponible;
    private int idAutor;
    private int idCategoria;

    /**
     * Constructor vacío requerido por JPA.
     */
    public Libro() {
    }

    /**
     * Constructor con parámetros para crear un nuevo libro.
     *
     * @param isbn           código ISBN del libro
     * @param titulo         título del libro
     * @param anioPublicacion año de publicación
     * @param disponible     indica si el libro está disponible
     * @param idAutor        identificador del autor
     * @param idCategoria    identificador de la categoría
     */
    public Libro(String isbn, String titulo, int anioPublicacion,
                 boolean disponible, int idAutor, int idCategoria) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.disponible = disponible;
        this.idAutor = idAutor;
        this.idCategoria = idCategoria;
    }

    public int getIdLibro() {
        return idLibro;
    }

    public void setIdLibro(int idLibro) {
        this.idLibro = idLibro;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(int idAutor) {
        this.idAutor = idAutor;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    @Override
    public String toString() {
        return "Libro{"
                + "idLibro=" + idLibro
                + ", isbn='" + isbn + '\''
                + ", titulo='" + titulo + '\''
                + ", anioPublicacion=" + anioPublicacion
                + ", disponible=" + disponible
                + ", idAutor=" + idAutor
                + ", idCategoria=" + idCategoria
                + '}';
    }
}