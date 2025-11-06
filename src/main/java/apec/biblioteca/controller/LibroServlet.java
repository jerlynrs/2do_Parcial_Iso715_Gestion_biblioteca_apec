package apec.biblioteca.controller;

import apec.biblioteca.dao.LibroDAO;
import apec.biblioteca.dao.AutorDAO;
import apec.biblioteca.dao.EditoraDAO;
import apec.biblioteca.dao.IdiomaDAO;
import apec.biblioteca.dao.CienciaDAO;
import apec.biblioteca.model.Libro;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/libros")
public class LibroServlet extends HttpServlet {

    private LibroDAO libroDAO;
    private AutorDAO autorDAO;
    private EditoraDAO editoraDAO;
    private IdiomaDAO idiomaDAO;
    private CienciaDAO cienciaDAO;

    @Override
    public void init() throws ServletException {
        libroDAO = new LibroDAO();
        autorDAO = new AutorDAO();
        editoraDAO = new EditoraDAO();
        idiomaDAO = new IdiomaDAO();
        cienciaDAO = new CienciaDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            action = "listar";
        }

        switch (action) {
            case "listar":
                listarLibros(request, response);
                break;
            case "editar":
                mostrarFormularioEditar(request, response);
                break;
            case "eliminar":
                eliminarLibro(request, response);
                break;
            default:
                listarLibros(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("crear".equals(action)) {
            crearLibro(request, response);
        } else if ("actualizar".equals(action)) {
            actualizarLibro(request, response);
        }
    }

    private void listarLibros(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Libro> libros = libroDAO.listarTodos();
        request.setAttribute("libros", libros);
        request.setAttribute("autores", autorDAO.listarTodos());
        request.setAttribute("editoras", editoraDAO.listarTodos());
        request.setAttribute("idiomas", idiomaDAO.listarTodos());
        request.setAttribute("ciencias", cienciaDAO.listarTodos());
        request.getRequestDispatcher("/WEB-INF/views/libros.jsp").forward(request, response);
    }

    private void mostrarFormularioEditar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Libro libro = libroDAO.obtenerPorId(id);
        List<Libro> libros = libroDAO.listarTodos();
        request.setAttribute("libro", libro);
        request.setAttribute("libros", libros);
        request.setAttribute("autores", autorDAO.listarTodos());
        request.setAttribute("editoras", editoraDAO.listarTodos());
        request.setAttribute("idiomas", idiomaDAO.listarTodos());
        request.setAttribute("ciencias", cienciaDAO.listarTodos());
        request.getRequestDispatcher("/WEB-INF/views/libros.jsp").forward(request, response);
    }

    private void crearLibro(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Libro libro = new Libro();
        libro.setDescripcion(request.getParameter("descripcion"));
        libro.setIsbn(request.getParameter("isbn"));
        libro.setTipoBibliografiaId(1);
        libro.setAutorId(Integer.parseInt(request.getParameter("autorId")));
        libro.setEditoraId(Integer.parseInt(request.getParameter("editoraId")));
        libro.setAnioPublicacion(Integer.parseInt(request.getParameter("anioPublicacion")));
        libro.setCienciaId(Integer.parseInt(request.getParameter("cienciaId")));
        libro.setIdiomaId(Integer.parseInt(request.getParameter("idiomaId")));
        libro.setEstado(true);

        boolean creado = libroDAO.crear(libro);

        if (creado) {
            request.setAttribute("exito", "Libro creado exitosamente");
        } else {
            request.setAttribute("error", "Error al crear libro");
        }
        listarLibros(request, response);
    }

    private void actualizarLibro(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Libro libro = new Libro();
        libro.setId(Integer.parseInt(request.getParameter("id")));
        libro.setDescripcion(request.getParameter("descripcion"));
        libro.setIsbn(request.getParameter("isbn"));
        libro.setTipoBibliografiaId(1);
        libro.setAutorId(Integer.parseInt(request.getParameter("autorId")));
        libro.setEditoraId(Integer.parseInt(request.getParameter("editoraId")));
        libro.setAnioPublicacion(Integer.parseInt(request.getParameter("anioPublicacion")));
        libro.setCienciaId(Integer.parseInt(request.getParameter("cienciaId")));
        libro.setIdiomaId(Integer.parseInt(request.getParameter("idiomaId")));
        libro.setEstado(Boolean.parseBoolean(request.getParameter("estado")));

        boolean actualizado = libroDAO.actualizar(libro);

        if (actualizado) {
            request.setAttribute("exito", "Libro actualizado exitosamente");
        } else {
            request.setAttribute("error", "Error al actualizar libro");
        }
        listarLibros(request, response);
    }

    private void eliminarLibro(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        boolean eliminado = libroDAO.eliminar(id);

        if (eliminado) {
            request.setAttribute("exito", "Libro eliminado exitosamente");
        } else {
            request.setAttribute("error", "Error al eliminar libro");
        }
        listarLibros(request, response);
    }
}
