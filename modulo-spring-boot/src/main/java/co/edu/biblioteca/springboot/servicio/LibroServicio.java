package co.edu.biblioteca.springboot.servicio;

import co.edu.biblioteca.springboot.modelo.Libro;
import co.edu.biblioteca.springboot.repositorio.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

/**
 * Servicio de negocio para la gestión de libros.
 * Contiene la lógica de negocio y coordina el acceso a datos a través del repositorio.
 *
 * Estándares de nomenclatura aplicados:
 * - Clase: PascalCase (LibroServicio)
 * - Métodos: camelCase (registrarLibro, consultarLibroPorId, listarLibros,
 *   actualizarLibro, eliminarLibro, existeLibro)
 * - Variables: camelCase (repositorio, libro, libros, opcional)
 */
@Service
public class LibroServicio {

    @Autowired
    private LibroRepository repositorio;

    /**
     * Registra un nuevo libro en la base de datos.
     *
     * @param libro libro a registrar
     * @return el libro guardado con su identificador asignado
     */
    @Transactional
    public Libro registrarLibro(Libro libro) {
        return repositorio.save(libro);
    }

    /**
     * Consulta un libro por su identificador.
     *
     * @param idLibro identificador del libro
     * @return el libro encontrado o null si no existe
     */
    public Libro consultarLibroPorId(int idLibro) {
        Optional<Libro> opcional = repositorio.findById(idLibro);
        return opcional.orElse(null);
    }

    /**
     * Lista todos los libros registrados en la base de datos.
     *
     * @return lista de libros (puede estar vacía)
     */
    public List<Libro> listarLibros() {
        return repositorio.findAll();
    }

    /**
     * Actualiza los datos de un libro existente.
     *
     * @param idLibro   identificador del libro a actualizar
     * @param libroActualizado datos actualizados del libro
     * @return el libro actualizado o null si no existe
     */
    @Transactional
    public Libro actualizarLibro(int idLibro, Libro libroActualizado) {
        if (repositorio.existsById(idLibro)) {
            libroActualizado.setIdLibro(idLibro);
            return repositorio.save(libroActualizado);
        }
        return null;
    }

    /**
     * Elimina un libro de la base de datos por su identificador.
     *
     * @param idLibro identificador del libro a eliminar
     * @return true si se eliminó, false si no existía
     */
    @Transactional
    public boolean eliminarLibro(int idLibro) {
        if (repositorio.existsById(idLibro)) {
            repositorio.deleteById(idLibro);
            return true;
        }
        return false;
    }

    /**
     * Consulta libros por identificador de autor.
     *
     * @param idAutor identificador del autor
     * @return lista de libros del autor
     */
    public List<Libro> listarLibrosPorAutor(int idAutor) {
        return repositorio.findByIdAutor(idAutor);
    }

    /**
     * Consulta libros por identificador de categoría.
     *
     * @param idCategoria identificador de la categoría
     * @return lista de libros de la categoría
     */
    public List<Libro> listarLibrosPorCategoria(int idCategoria) {
        return repositorio.findByIdCategoria(idCategoria);
    }
}
