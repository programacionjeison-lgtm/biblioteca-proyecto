package co.edu.biblioteca.prueba;

import co.edu.biblioteca.dao.LibroDAO;
import co.edu.biblioteca.modelo.Libro;
import java.sql.SQLException;
import java.util.List;

/**
 * Clase de prueba que ejecuta las operaciones CRUD del módulo LibroDAO
 * para validar el correcto funcionamiento de la conexión JDBC y las
 * sentencias SQL de inserción, consulta, actualización y eliminación.
 *
 * Estándares de nomenclatura aplicados:
 * - Clase: PascalCase (PruebaCrudLibro)
 * - Métodos: camelCase (main, mostrarLibros, pausar)
 * - Variables: camelCase (dao, libro, idLibro, libros, filasAfectadas)
 */
public class PruebaCrudLibro {

    public static void main(String[] args) {
        LibroDAO dao = new LibroDAO();

        System.out.println("=== PRUEBA CRUD MODULO LIBROS (JDBC) ===\n");

        // 1. INSERCIÓN
        System.out.println("1. INSERTAR libro...");
        Libro libroNuevo = new Libro("978-0-123456-78-9", "Código Limpio", 2008,
                true, 1, 1);
        try {
            int filasInsertadas = dao.insertarLibro(libroNuevo);
            System.out.println("   Filas insertadas: " + filasInsertadas);
            System.out.println("   ID generado: " + libroNuevo.getIdLibro());
        } catch (SQLException ex) {
            System.err.println("   Error al insertar: " + ex.getMessage());
        }

        // 2. CONSULTA POR ID
        System.out.println("\n2. CONSULTAR libro por ID...");
        int idLibro = libroNuevo.getIdLibro();
        try {
            Libro libroConsultado = dao.consultarLibroPorId(idLibro);
            if (libroConsultado != null) {
                System.out.println("   Libro encontrado: " + libroConsultado);
            } else {
                System.out.println("   No se encontró el libro con ID " + idLibro);
            }
        } catch (SQLException ex) {
            System.err.println("   Error al consultar: " + ex.getMessage());
        }

        // 3. LISTAR TODOS
        System.out.println("\n3. LISTAR todos los libros...");
        try {
            List<Libro> libros = dao.listarLibros();
            System.out.println("   Total de libros: " + libros.size());
            for (Libro libro : libros) {
                System.out.println("   - " + libro);
            }
        } catch (SQLException ex) {
            System.err.println("   Error al listar: " + ex.getMessage());
        }

        // 4. ACTUALIZACIÓN
        System.out.println("\n4. ACTUALIZAR libro...");
        Libro libroActualizar = new Libro(idLibro, "978-0-123456-78-9",
                "Código Limpio (Edición Revisada)", 2008, false, 1, 2);
        try {
            int filasActualizadas = dao.actualizarLibro(libroActualizar);
            System.out.println("   Filas actualizadas: " + filasActualizadas);
            Libro libroVerificado = dao.consultarLibroPorId(idLibro);
            System.out.println("   Libro tras actualización: " + libroVerificado);
        } catch (SQLException ex) {
            System.err.println("   Error al actualizar: " + ex.getMessage());
        }

        // 5. ELIMINACIÓN
        System.out.println("\n5. ELIMINAR libro...");
        try {
            int filasEliminadas = dao.eliminarLibro(idLibro);
            System.out.println("   Filas eliminadas: " + filasEliminadas);
            Libro libroBorrado = dao.consultarLibroPorId(idLibro);
            System.out.println("   Libro tras eliminación: " + libroBorrado);
        } catch (SQLException ex) {
            System.err.println("   Error al eliminar: " + ex.getMessage());
        }

        System.out.println("\n=== PRUEBA CRUD FINALIZADA ===");
    }
}
