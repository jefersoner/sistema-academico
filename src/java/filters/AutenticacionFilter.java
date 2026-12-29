package filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {
    "/views/*",
    "/EstudianteServlet",
    "/FacultadServlet",
    "/EscuelaServlet",
    "/ReporteServlet",
    "/FotoServlet"
})
public class AutenticacionFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
            ServletResponse response,
            FilterChain fc)
            throws IOException, ServletException {

        HttpServletRequest req
                = (HttpServletRequest) request;

        HttpServletResponse resp
                = (HttpServletResponse) response;

        HttpSession sesion = req.getSession(false);

        // Verificar que exista una sesión iniciada
        if (sesion == null
                || sesion.getAttribute("idUsuario") == null
                || sesion.getAttribute("nombreRol") == null) {

            resp.sendRedirect(
                    req.getContextPath() + "/UsuarioServlet");

            return;
        }

        String rol = (String) sesion.getAttribute("nombreRol");

        String ruta = req.getServletPath();

        // El administrador tiene acceso a todos los módulos actuales
        if ("ADMINISTRADOR".equals(rol)) {

            fc.doFilter(request, response);
            return;
        }

        // Opciones permitidas para el registrador
        if ("REGISTRADOR".equals(rol)) {

            if ("REGISTRADOR".equals(rol)) {

                if (ruta.equals("/views/menu.jsp")
                        || ruta.equals("/EstudianteServlet")
                        || ruta.startsWith("/views/estudiante/")
                        || ruta.equals("/ReporteServlet")
                        || ruta.equals("/FotoServlet")) {

                    fc.doFilter(request, response);
                    return;
                }
            }
        }
        // Denegar cualquier acceso sin permiso
        resp.sendError(
                HttpServletResponse.SC_FORBIDDEN,
                "No tiene permisos para acceder a esta opción.");
    }
}
