package co.edu.biblioteca.web.dao;

import co.edu.biblioteca.web.modelo.Libro;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de acceso a datos (DAO) para la entidad Libro en el módulo web.
 * Implementa las operaciones CRUD sobre la tabla 'libros' utilizando JDBC.
 *
 * Estándares de nomenclatura aplicados:
 * - Paquete: minúsculas (co.edu.biblioteca.web.dao)
 * - Clase: PascalCase (LibroDAO)
 * - Constantes SQL: MAYÚSCULAS_GUION_BAJO
 * - Métodos: camelCase (insertarLibro, consultarLibroPorId, listarLibros,
 *   actualizarLibro, eliminarLibro, cerrarRecursos)
 * - Variables: camelCase (conexion, sentencia, resultado, filasAfectadas)
 */
public class LibroDAO {

    private static final String URL = "jdbc:mysql://localhost:3306/biblioteca?"
            + "useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    private static final String SQL_INSERTAR = "INSERT INTO libros "
            + "(isbn, titulo, anio_publicacion, disponible, autor_id, categoria_id) "
            + "VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SQL_CONSULTAR_POR_ID = "SELECT id, isbn, titulo, "
            + "anio_publicacion, disponible, autor_id, categoria_id "
            + "FROM libros WHERE id = ?";
    private static final String SQL_LISTAR = "SELECT id, isbn, titulo, anio_publicacion, "
            + "disponible, autor_id, categoria_id FROM libros ORDER BY id DESC";
    private static final String SQL_ACTUALIZAR = "UPDATE libros SET isbn = ?, titulo = ?, "
            + "anio_publicacion = ?, disponible = ?, autor_id = ?, categoria_id = ? "
            + "WHERE id = ?";
    private static final String SQL_ELIMINAR = "DELETE FROM libros WHERE id = ?";

    /**
     * Obtiene una conexión a la base de datos.
     *
     * @return objeto Connection
     * @throws Exception si ocurre un error al conectar
     */
    public Connection obtenerConexion() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    /**
     * Inserta un nuevo libro en la base de datos.
     *
     * @param libro libro a insertar
     * @return cantidad de filas insertadas
     * @throws Exception si ocurre un error de base de datos
     */
    public int insertarLibro(Libro libro) throws Exception {
        Connection conexion = null;
        PreparedStatement sentencia = null;
        try {
            conexion = obtenerConexion();
            sentencia = conexion.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS);
            sentencia.setString(1, libro.getIsbn());
            sentencia.setString(2, libro.getTitulo());
            sentencia.setInt(3, libro.getAnioPublicacion());
            sentencia.setBoolean(4, libro.isDisponible());
            sentencia.setInt(5, libro.getIdAutor());
            sentencia.setInt(6, libro.getIdCategoria());

            int filasAfectadas = sentencia.executeUpdate();

            ResultSet claves = sentencia.getGeneratedKeys();
            if (claves.next()) {
                libro.setIdLibro(claves.getInt(1));
            }

            return filasAfectadas;
        } finally {
            cerrarRecursos(conexion, sentencia, null);
        }
    }

    /**
     * Consulta un libro por su identificador.
     *
     * @param idLibro identificador del libro
     * @return objeto Libro encontrado o null si no existe
     * @throws Exception si ocurre un error de base de datos
     */
    public Libro consultarLibroPorId(int idLibro) throws Exception {
        Connection conexion = null;
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        try {
            conexion = obtenerConexion();
            sentencia = conexion.prepareStatement(SQL_CONSULTAR_POR_ID);
            sentencia.setInt(1, idLibro);

            resultado = sentencia.executeQuery();
            if (resultado.next()) {
                return mapearLibro(resultado);
            }
            return null;
        } finally {
            cerrarRecursos(conexion, sentencia, resultado);
        }
    }

    /**
     * Lista todos los libros registrados.
     *
     * @return lista de objetos Libro (puede estar vacía)
     * @throws Exception si ocurre un error de base de datos
     */
    public List<Libro> listarLibros() throws Exception {
        Connection conexion = null;
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        try {
            conexion = obtenerConexion();
            sentencia = conexion.prepareStatement(SQL_LISTAR);
            resultado = sentencia.executeQuery();

            List<Libro> libros = new ArrayList<Libro>();
            while (resultado.next()) {
                libros.add(mapearLibro(resultado));
            }
            return libros;
        } finally {
            cerrarRecursos(conexion, sentencia, resultado);
        }
    }

    /**
     * Actualiza los datos de un libro existente.
     *
     * @param libro libro con datos actualizados (debe tener id asignado)
     * @return cantidad de filas actualizadas
     * @throws Exception si ocurre un error de base de datos
     */
    public int actualizarLibro(Libro libro) throws Exception {
        Connection conexion = null;
        PreparedStatement sentencia = null;
        try {
            conexion = obtenerConexion();
            sentencia = conexion.prepareStatement(SQL_ACTUALIZAR);
            sentencia.setString(1, libro.getIsbn());
            sentencia.setString(2, libro.getTitulo());
            sentencia.setInt(3, libro.getAnioPublicacion());
            sentencia.setBoolean(4, libro.isDisponible());
            sentencia.setInt(5, libro.getIdAutor());
            sentencia.setInt(6, libro.getIdCategoria());
            sentencia.setInt(7, libro.getIdLibro());

            return sentencia.executeUpdate();
        } finally {
            cerrarRecursos(conexion, sentencia, null);
        }
    }

    /**
     * Elimina un libro por su identificador.
     *
     * @param idLibro identificador del libro a eliminar
     * @return cantidad de filas eliminadas
     * @throws Exception si ocurre un error de base de datos
     */
    public int eliminarLibro(int idLibro) throws Exception {
        Connection conexion = null;
        PreparedStatement sentencia = null;
        try {
            conexion = obtenerConexion();
            sentencia = conexion.prepareStatement(SQL_ELIMINAR);
            sentencia.setInt(1, idLibro);

            return sentencia.executeUpdate();
        } finally {
            cerrarRecursos(conexion, sentencia, null);
        }
    }

    /**
     * Mapea una fila del ResultSet a un objeto Libro.
     *
     * @param resultado resultado de consulta posicionado en una fila válida
     * @return objeto Libro construido a partir de la fila actual
     * @throws Exception si ocurre un error al leer los datos
     */
    private Libro mapearLibro(ResultSet resultado) throws Exception {
        Libro libro = new Libro();
        libro.setIdLibro(resultado.getInt("id"));
        libro.setIsbn(resultado.getString("isbn"));
        libro.setTitulo(resultado.getString("titulo"));
        libro.setAnioPublicacion(resultado.getInt("anio_publicacion"));
        libro.setDisponible(resultado.getBoolean("disponible"));
        libro.setIdAutor(resultado.getInt("autor_id"));
        libro.setIdCategoria(resultado.getInt("categoria_id"));
        return libro;
    }

    /**
     * Cierra de forma segura los recursos JDBC.
     *
     * @param conexion conexión a cerrar (puede ser null)
     * @param sentencia sentencia preparada a cerrar (puede ser null)
     * @param resultado conjunto de resultados a cerrar (puede ser null)
     */
    private void cerrarRecursos(Connection conexion, PreparedStatement sentencia,
                                ResultSet resultado) {
        if (resultado != null) {
            try {
                resultado.close();
            } catch (Exception ex) {
                // Se ignora
            }
        }
        if (sentencia != null) {
            try {
                sentencia.close();
            } catch (Exception ex) {
                // Se ignora
            }
        }
        if (conexion != null) {
            try {
                conexion.close();
            } catch (Exception ex) {
                // Se ignora
            }
        }
    }
}
