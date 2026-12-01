package co.edu.biblioteca.web.modelo;

/**
 * Entidad Libro para el módulo web de la biblioteca.
 * Mapea directamente con la tabla 'libros' de la base de datos.
 *
 * Estándares de nomenclatura aplicados:
 * - Clase: PascalCase (Libro)
 * - Atributos: camelCase (idLibro, isbn, titulo, ...)
 * - Métodos: camelCase (getIdLibro, setTitulo, isDisponible, ...)
 */
public class Libro {

    private int idLibro;
    private String isbn;
    private String titulo;
    private int anioPublicacion;
    private boolean disponible;
    private int idAutor;
    private int idCategoria;

    public Libro() {
    }

    public Libro(String isbn, String titulo, int anioPublicacion,
                 boolean disponible, int idAutor, int idCategoria) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.disponible = disponible;
        this.idAutor = idAutor;
        this.idCategoria = idCategoria;
    }

    public Libro(int idLibro, String isbn, String titulo, int anioPublicacion,
                 boolean disponible, int idAutor, int idCategoria) {
        this.idLibro = idLibro;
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
