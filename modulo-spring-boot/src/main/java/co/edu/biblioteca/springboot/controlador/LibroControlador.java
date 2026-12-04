package co.edu.biblioteca.springboot.controlador;

import co.edu.biblioteca.springboot.modelo.Libro;
import co.edu.biblioteca.springboot.servicio.LibroServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para la entidad Libro.
 * Expone endpoints HTTP para realizar operaciones CRUD sobre libros mediante JSON.
 *
 * Endpoints disponibles:
 *   GET    /api/libros                 -> lista todos los libros
 *   GET    /api/libros/{id}            -> consulta un libro por ID
 *   POST   /api/libros                 -> registra un nuevo libro
 *   PUT    /api/libros/{id}            -> actualiza un libro existente
 *   DELETE /api/libros/{id}            -> elimina un libro
 *   GET    /api/libros/autor/{idAutor} -> lista libros por autor
 *   GET    /api/libros/categoria/{id}  -> lista libros por categoría
 *
 * Estándares de nomenclatura aplicados:
 * - Clase: PascalCase (LibroControlador)
 * - Métodos: camelCase (listarLibros, registrarLibro, actualizarLibro, eliminarLibro)
 * - Variables: camelCase (libro, servicio, libros, respuesta)
 */
@RestController
@RequestMapping("/api/libros")
@CrossOrigin(origins = "*")
public class LibroControlador {

    @Autowired
    private LibroServicio servicio;

    /**
     * Obtiene la lista completa de libros.
     *
     * @return ResponseEntity con la lista de libros y código 200
     */
    @GetMapping
    public ResponseEntity<List<Libro>> listarLibros() {
        List<Libro> libros = servicio.listarLibros();
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }

    /**
     * Obtiene un libro por su identificador.
     *
     * @param id identificador del libro
     * @return ResponseEntity con el libro encontrado o código 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<Libro> consultarLibro(@PathVariable int id) {
        Libro libro = servicio.consultarLibroPorId(id);
        if (libro != null) {
            return new ResponseEntity<>(libro, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * Registra un nuevo libro recibiendo los datos en formato JSON.
     *
     * @param libro objeto Libro con los datos a insertar
     * @return ResponseEntity con el libro creado y código 201
     */
    @PostMapping
    public ResponseEntity<Libro> registrarLibro(@RequestBody Libro libro) {
        Libro libroGuardado = servicio.registrarLibro(libro);
        return new ResponseEntity<>(libroGuardado, HttpStatus.CREATED);
    }

    /**
     * Actualiza un libro existente identificador por su ID.
     *
     * @param id              identificador del libro a actualizar
     * @param libroActualizado objeto Libro con los datos actualizados
     * @return ResponseEntity con el libro actualizado o código 404 si no existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizarLibro(@PathVariable int id,
                                                 @RequestBody Libro libroActualizado) {
        Libro libro = servicio.actualizarLibro(id, libroActualizado);
        if (libro != null) {
            return new ResponseEntity<>(libro, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * Elimina un libro por su identificador.
     *
     * @param id identificador del libro a eliminar
     * @return ResponseEntity con código 204 si se eliminó, 404 si no existía
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable int id) {
        boolean eliminado = servicio.eliminarLibro(id);
        if (eliminado) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * Lista libros por identificador de autor.
     *
     * @param idAutor identificador del autor
     * @return ResponseEntity con la lista de libros del autor
     */
    @GetMapping("/autor/{idAutor}")
    public ResponseEntity<List<Libro>> listarPorAutor(@PathVariable int idAutor) {
        List<Libro> libros = servicio.listarLibrosPorAutor(idAutor);
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }

    /**
     * Lista libros por identificador de categoría.
     *
     * @param idCategoria identificador de la categoría
     * @return ResponseEntity con la lista de libros de la categoría
     */
    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<Libro>> listarPorCategoria(@PathVariable int idCategoria) {
        List<Libro> libros = servicio.listarLibrosPorCategoria(idCategoria);
        return new ResponseEntity<>(libros, HttpStatus.OK);
    }

    /**
     * Devuelve una respuesta de error personalizada.
     *
     * @param mensaje mensaje de error
     * @return mapa con el mensaje de error
     */
    private Map<String, String> respuestaError(String mensaje) {
        Map<String, String> error = new HashMap<>();
        error.put("error", mensaje);
        return error;
    }
}
