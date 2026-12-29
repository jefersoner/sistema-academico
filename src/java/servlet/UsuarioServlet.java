package servlet;

import beans.Usuario;
import daos.UsuarioDao;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.SQLException;
import util.ContraseniaUtil;

/**
 *
 * @author JEFERSON
 */
@WebServlet(name = "UsuarioServlet", urlPatterns = {"/UsuarioServlet"})
public class UsuarioServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession(false);
        if (sesion != null && sesion.getAttribute("idUsuario") != null) {
            response.sendRedirect(request.getContextPath() + "/views/menu.jsp");
        } else {
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String opcion = request.getParameter("opcion");

        try {
            if ("1".equals(opcion)) {
                iniciarSesion(request, response);
            } else if ("2".equals(opcion)) {
                cerrarSesion(request, response);
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }

        } catch (SQLException e) {
            throw new ServletException("Error durante la autenticación", e);
        }
    }

    private void iniciarSesion(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException, ServletException {
        String nombreUsuario = request.getParameter("nombreUsuario");
        String contrasenia = request.getParameter("contrasenia");

        if (nombreUsuario == null || nombreUsuario.isBlank()
                || contrasenia == null || contrasenia.isEmpty()) {

            request.setAttribute("mensaje", "Debes completar los campos de inicio de sesion");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        UsuarioDao dao = new UsuarioDao();

        Usuario u = dao.obtenerUsuario(nombreUsuario);

        if (u != null && u.getEstado() == 1 && ContraseniaUtil.verificarContrasenia(contrasenia, u.getContraseniaHash())) {
            HttpSession sesion = request.getSession();

            request.changeSessionId();

            sesion.setMaxInactiveInterval(30 * 60);

            sesion.setAttribute("idUsuario", u.getIdUsuario());
            sesion.setAttribute("nombreUsuario", u.getNombreUsuario());
            
            sesion.setAttribute("idRol", u.getRol().getIdRol());

            sesion.setAttribute("nombreRol", u.getRol().getNombreRol());

            response.sendRedirect(request.getContextPath() + "/views/menu.jsp");
        } else {
            request.setAttribute("mensaje", "Usuario o contraseña incorrectos");
            request.getRequestDispatcher("/login.jsp").forward(request, response);

        }
    }

    private void cerrarSesion(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession sesion = request.getSession(false);

        if (sesion != null) {
            sesion.invalidate();
        }

        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }

}
