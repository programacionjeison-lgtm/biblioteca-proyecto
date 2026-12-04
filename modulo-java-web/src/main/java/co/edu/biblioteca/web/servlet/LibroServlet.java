package co.edu.biblioteca.web.servlet;

import co.edu.biblioteca.web.dao.LibroDAO;
import co.edu.biblioteca.web.modelo.Libro;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * Servlet que gestiona las operaciones CRUD de libros mediante peticiones HTTP
 * GET y POST, conectando formularios HTML y JSP con la base de datos a través de JDBC.
 *
 * Compatible con Tomcat 8.5 (javax.servlet.*)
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