package co.edu.biblioteca.web.servlet;

import co.edu.biblioteca.web.dao.LibroDAO;
import co.edu.biblioteca.web.modelo.Libro;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet que gestiona las operaciones CRUD de libros mediante peticiones HTTP
 * GET y POST, conectando formularios HTML y JSP con la base de datos a través de JDBC.
 *
 * <p>Mapeo de peticiones:</p>
 * <ul>
 *   <li>GET  /libros?accion=listar       -> lista todos los libros (JSP)</li>
 *   <li>GET  /libros?accion=nuevo        -> muestra formulario para registrar (JSP)</li>
 *   <li>GET  /libros?accion=editar&amp;id=X -> muestra formulario para editar (JSP)</li>
 *   <li>GET  /libros?accion=eliminar&amp;id=X -> elimina un libro</li>
 *   <li>POST /libros?accion=insertar     -> inserta un libro desde el formulario</li>
 *   <li>POST /libros?accion=actualizar   -> actualiza un libro desde el formulario</li>
 * </ul>
 *
 * Estándares de nomenclatura aplicados:
 * - Clase: PascalCase (LibroServlet)
 * - Métodos: camelCase (doGet, doPost, procesarListar, procesarInsertar, ...)
 * - Atributos: camelCase (dao, libros, libro, idLibro)
 */
@WebServlet(name = "LibroServlet", urlPatterns = {"/libros"})
public class LibroServlet extends HttpServlet {

    private LibroDAO dao;

    @Override
    public void init() throws ServletException {
        dao = new LibroDAO();
    }

    /**
     * Maneja peticiones HTTP GET.
     * Dependiendo del parámetro 'accion', realiza: listar, nuevo, editar o eliminar.
     *
     * @param request  objeto HttpServletRequest
     * @param response objeto HttpServletResponse
     * @throws ServletException si ocurre un error de servlet
     * @throws IOException      si ocurre un error de entrada/salida
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {
            accion = "listar";
        }

        try {
            switch (accion) {
                case "nuevo":
                    mostrarFormulario(request, response, null);
                    break;
                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Libro libro = dao.consultarLibroPorId(idEditar);
                    mostrarFormulario(request, response, libro);
                    break;
                case "eliminar":
                    int idEliminar = Integer.parseInt(request.getParameter("id"));
                    dao.eliminarLibro(idEliminar);
                    response.sendRedirect(request.getContextPath() + "/libros?accion=listar");
                    break;
                case "listar":
                default:
                    listarLibros(request, response);
                    break;
            }
        } catch (Exception ex) {
            request.setAttribute("error", ex.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/error.jsp");
            dispatcher.forward(request, response);
        }
    }

    /**
     * Maneja peticiones HTTP POST.
     * Dependiendo del parámetro 'accion', realiza: insertar o actualizar.
     *
     * @param request  objeto HttpServletRequest
     * @param response objeto HttpServletResponse
     * @throws ServletException si ocurre un error de servlet
     * @throws IOException      si ocurre un error de entrada/salida
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        try {
            switch (accion) {
                case "insertar":
                    insertarLibro(request, response);
                    break;
                case "actualizar":
                    actualizarLibro(request, response);
                    break;
                default:
                    response.sendRedirect(request.getContextPath() + "/libros?accion=listar");
                    break;
            }
        } catch (Exception ex) {
            request.setAttribute("error", ex.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/error.jsp");
            dispatcher.forward(request, response);
        }
    }

    // ==================== MÉTODOS AUXILIARES ====================

    private void listarLibros(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        List<Libro> libros = dao.listarLibros();
        request.setAttribute("libros", libros);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/listar.jsp");
        dispatcher.forward(request, response);
    }

    private void mostrarFormulario(HttpServletRequest request, HttpServletResponse response,
                                   Libro libro) throws Exception {
        request.setAttribute("libro", libro);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/formulario.jsp");
        dispatcher.forward(request, response);
    }

    private void insertarLibro(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        String isbn = request.getParameter("isbn");
        String titulo = request.getParameter("titulo");
        int anioPublicacion = Integer.parseInt(request.getParameter("anio_publicacion"));
        boolean disponible = "on".equals(request.getParameter("disponible"));
        int idAutor = Integer.parseInt(request.getParameter("autor_id"));
        int idCategoria = Integer.parseInt(request.getParameter("categoria_id"));

        Libro libro = new Libro(isbn, titulo, anioPublicacion, disponible, idAutor, idCategoria);
        dao.insertarLibro(libro);

        response.sendRedirect(request.getContextPath() + "/libros?accion=listar");
    }

    private void actualizarLibro(HttpServletRequest request, HttpServletResponse response)
            throws Exception {
        int idLibro = Integer.parseInt(request.getParameter("id_libro"));
        String isbn = request.getParameter("isbn");
        String titulo = request.getParameter("titulo");
        int anioPublicacion = Integer.parseInt(request.getParameter("anio_publicacion"));
        boolean disponible = "on".equals(request.getParameter("disponible"));
        int idAutor = Integer.parseInt(request.getParameter("autor_id"));
        int idCategoria = Integer.parseInt(request.getParameter("categoria_id"));

        Libro libro = new Libro(idLibro, isbn, titulo, anioPublicacion, disponible, idAutor, idCategoria);
        dao.actualizarLibro(libro);

        response.sendRedirect(request.getContextPath() + "/libros?accion=listar");
    }
}
