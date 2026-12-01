package co.edu.biblioteca.conexion;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Clase encargada de establecer y gestionar la conexión con la base de datos
 * mediante la API JDBC de Java.
 *
 * Estándares de nomenclatura aplicados:
 * - Paquete: minúsculas (co.edu.biblioteca.conexion)
 * - Clase: PascalCase (ConexionBD)
 * - Constantes: MAYÚSCULAS_GUION_BAJO (URL_BD, USUARIO_BD, CLAVE_BD)
 * - Métodos: camelCase (obtenerConexion, cerrarConexion, cargarConfiguracion)
 */
public class ConexionBD {

    private static String urlBD;
    private static String usuarioBD;
    private static String claveBD;

    static {
        cargarConfiguracion();
    }

    /**
     * Carga los parámetros de conexión desde el archivo bd.properties.
     * Si el archivo no existe, se asignan valores por defecto.
     */
    private static void cargarConfiguracion() {
        Properties propiedades = new Properties();
        InputStream entrada = null;
        try {
            entrada = new FileInputStream("src/main/resources/bd.properties");
            propiedades.load(entrada);

            urlBD = propiedades.getProperty("bd.url");
            usuarioBD = propiedades.getProperty("bd.usuario");
            claveBD = propiedades.getProperty("bd.clave");
        } catch (IOException ex) {
            // Valores por defecto cuando no se encuentra el archivo de configuración
            urlBD = "jdbc:mysql://localhost:3306/biblioteca?"
                    + "useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
            usuarioBD = "root";
            claveBD = "";
            System.err.println("Advertencia: no se encontró bd.properties. "
                    + "Se usarán valores de conexión por defecto.");
        } finally {
            if (entrada != null) {
                try {
                    entrada.close();
                } catch (IOException ex) {
                    // Se ignora el error al cerrar el archivo de configuración
                }
            }
        }
    }

    /**
     * Obtiene una conexión abierta a la base de datos.
     *
     * @return objeto {@link Connection} listo para usarse
     * @throws SQLException si ocurre un error al establecer la conexión
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(urlBD, usuarioBD, claveBD);
    }

    /**
     * Cierra una conexión de base de datos de forma segura.
     *
     * @param conexion conexión a cerrar (puede ser null)
     */
    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException ex) {
                System.err.println("Error al cerrar la conexión: " + ex.getMessage());
            }
        }
    }
}
