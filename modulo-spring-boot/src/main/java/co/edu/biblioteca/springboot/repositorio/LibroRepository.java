package co.edu.biblioteca.springboot.repositorio;

import co.edu.biblioteca.springboot.modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio de datos para la entidad Libro.
 * Extiende JpaRepository para obtener automáticamente operaciones CRUD
 * (insertar, consultar, actualizar, eliminar) sin escribir SQL manual.
 *
 * Estándares de nomenclatura aplicados:
 * - Interfaz: PascalCase (LibroRepository)
 * - Métodos heredados: save, findById, findAll, deleteById, etc.
 */
@Repository
public interface LibroRepository extends JpaRepository<Libro, Integer> {

    /**
     * Consulta libros por identificador de autor.
     *
     * @param idAutor identificador del autor
     * @return lista de libros del autor especificado
     */
    java.util.List<Libro> findByIdAutor(int idAutor);

    /**
     * Consulta libros por identificador de categoría.
     *
     * @param idCategoria identificador de la categoría
     * @return lista de libros de la categoría especificada
     */
    java.util.List<Libro> findByIdCategoria(int idCategoria);
}
