package apec.biblioteca.controller;

import apec.biblioteca.dao.UsuarioDAO;
import apec.biblioteca.model.Usuario;
import apec.biblioteca.util.CedulaValidator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;

@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    private UsuarioDAO usuarioDAO;

    @Override
    public void init() throws ServletException {
        usuarioDAO = new UsuarioDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String cedula = request.getParameter("cedula");
        String carnet = request.getParameter("carnet");
        String tipopersona = request.getParameter("tipopersona");
        String rol = request.getParameter("rol");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (nombre == null || nombre.isEmpty() ||
            cedula == null || cedula.isEmpty() ||
            carnet == null || carnet.isEmpty() ||
            rol == null || rol.isEmpty() ||
            password == null || password.isEmpty()) {

            request.setAttribute("error", "Todos los campos son obligatorios");
            request.getRequestDispatcher("/WEB-INF/views/registro.jsp").forward(request, response);
            return;
        }

        if (!CedulaValidator.validarCedula(cedula)) {
            request.setAttribute("error", "La cedula ingresada no es valida");
            request.setAttribute("nombre", nombre);
            request.setAttribute("cedula", cedula);
            request.setAttribute("carnet", carnet);
            request.getRequestDispatcher("/WEB-INF/views/registro.jsp").forward(request, response);
            return;
        }

        if (usuarioDAO.existeCedula(cedula)) {
            request.setAttribute("error", "Ya existe un usuario registrado con esta cedula");
            request.setAttribute("nombre", nombre);
            request.setAttribute("carnet", carnet);
            request.getRequestDispatcher("/WEB-INF/views/registro.jsp").forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Las contrasenas no coinciden");
            request.setAttribute("nombre", nombre);
            request.setAttribute("cedula", cedula);
            request.setAttribute("carnet", carnet);
            request.getRequestDispatcher("/WEB-INF/views/registro.jsp").forward(request, response);
            return;
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setCedula(cedula);
        usuario.setCarnet(carnet);
        usuario.setTipopersona(tipopersona != null ? tipopersona : "Estudiante");
        usuario.setRol(rol);
        usuario.setEstado(true);
        usuario.setPasswordHash(BCrypt.hashpw(password, BCrypt.gensalt()));

        boolean registrado = usuarioDAO.registrar(usuario);

        if (registrado) {
            request.setAttribute("exito", "Usuario registrado exitosamente. Ahora puede iniciar sesion.");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Error al registrar el usuario. Intente nuevamente.");
            request.getRequestDispatcher("/WEB-INF/views/registro.jsp").forward(request, response);
        }
    }
}
