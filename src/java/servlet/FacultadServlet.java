package servlet;

import beans.Facultad;
import daos.FacultadDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "FacultadServlet",
        urlPatterns = {"/FacultadServlet"})
public class FacultadServlet extends HttpServlet {

    private final FacultadDao dao = new FacultadDao();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");

        try {

            if (opcion == null || "1".equals(opcion)) {
                mostrarBusqueda(request, response);

            } else if ("2".equals(opcion)) {
                buscarFacultades(request, response);

            } else if ("3".equals(opcion)) {
                prepararInsertar(request, response);

            } else if ("4".equals(opcion)) {
                prepararActualizar(request, response);

            } else if ("5".equals(opcion)) {
                prepararEliminar(request, response);

            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);

        } catch (SQLException e) {
            throw new ServletException("Error al consultar facultades", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String opcion = request.getParameter("opcion");

        try {

            if ("6".equals(opcion)) {
                guardarFacultad(request, response, false);

            } else if ("7".equals(opcion)) {
                guardarFacultad(request, response, true);

            } else if ("8".equals(opcion)) {
                eliminarFacultad(request, response);

            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);

        } catch (SQLException e) {
            throw new ServletException("Error en el mantenimiento de facultades", e);
        }
    }

    private void listarFacultades(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        request.setAttribute("facultades",
                dao.listarFacultades());

        request.getRequestDispatcher("/views/facultad/buscar.jsp")
                .forward(request, response);
    }

    private void mostrarBusqueda(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/views/facultad/buscar.jsp")
                .forward(request, response);
    }

    private void buscarFacultades(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        String busqueda = obtenerTexto(request, "busqueda");
        String criterio = request.getParameter("criterio");

        if ("todos".equals(criterio)) {
            listarFacultades(request, response);
            return;
        }

        if (busqueda.isEmpty() || busqueda.length() > 100) {

            request.setAttribute("mensaje",
                    "Ingrese un nombre o sigla valida");

            mostrarBusqueda(request, response);
            return;
        }

        request.setAttribute("facultades",
                dao.buscarFacultades(busqueda));

        mostrarBusqueda(request, response);
    }

    private void prepararInsertar(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/views/facultad/insertar.jsp")
                .forward(request, response);
    }

    private void prepararActualizar(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Facultad f = dao.obtenerFacultad(id);

        if (f == null || f.getEstado() != 1) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("facultad", f);

        request.getRequestDispatcher("/views/facultad/actualizar.jsp")
                .forward(request, response);
    }

    private void prepararEliminar(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Facultad f = dao.obtenerFacultad(id);

        if (f == null || f.getEstado() != 1) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("facultad", f);

        request.getRequestDispatcher("/views/facultad/eliminar.jsp")
                .forward(request, response);
    }

    private void guardarFacultad(HttpServletRequest request,
            HttpServletResponse response, boolean actualizar)
            throws SQLException, ServletException, IOException {

        String vista = actualizar
                ? "/views/facultad/actualizar.jsp"
                : "/views/facultad/insertar.jsp";

        Facultad f = new Facultad();

        if (actualizar) {
            f.setIdFacultad(
                    Integer.parseInt(request.getParameter("id")));
        }

        f.setNombreFacultad(obtenerTexto(request, "nombreFacultad"));
        f.setSigla(obtenerTexto(request, "sigla"));

        if (f.getNombreFacultad().isEmpty()
                || f.getNombreFacultad().length() > 100
                || f.getSigla().isEmpty()
                || f.getSigla().length() > 20) {

            request.setAttribute("mensaje",
                    "Verifique los campos del formulario");

            request.getRequestDispatcher(vista)
                    .forward(request, response);

            return;
        }

        try {

            if (actualizar) {
                dao.actualizarFacultad(f);
            } else {
                dao.insertarFacultad(f);
            }

            response.sendRedirect(request.getContextPath()
                    + "/FacultadServlet?opcion=2&criterio=todos");

        } catch (SQLException e) {

            request.setAttribute("mensaje", obtenerMensajeError(e));

            request.getRequestDispatcher(vista)
                    .forward(request, response);
        }
    }

    private void eliminarFacultad(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {

            dao.eliminarFacultad(id);

            response.sendRedirect(request.getContextPath()
                    + "/FacultadServlet?opcion=2&criterio=todos");

        } catch (SQLException e) {

            request.setAttribute("mensaje", obtenerMensajeError(e));

            listarFacultades(request, response);
        }
    }

    private String obtenerTexto(HttpServletRequest request,
            String parametro) {

        String valor = request.getParameter(parametro);

        return valor == null ? "" : valor.trim();
    }

    private String obtenerMensajeError(SQLException e)
            throws SQLException {

        if ("45000".equals(e.getSQLState())) {
            return e.getMessage();
        }

        if (e.getErrorCode() == 1062) {
            return "La facultad ya se encuentra registrada";
        }

        throw e;
    }
}
