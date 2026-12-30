package servlet;

import beans.Escuela;
import beans.Facultad;
import daos.EscuelaDao;
import daos.FacultadDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet(name = "EscuelaServlet",
        urlPatterns = {"/EscuelaServlet"})
public class EscuelaServlet extends HttpServlet {

    private final EscuelaDao dao = new EscuelaDao();
    private final FacultadDao facultadDao = new FacultadDao();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");

        try {

            if (opcion == null || "1".equals(opcion)) {
                mostrarBusqueda(request, response);

            } else if ("2".equals(opcion)) {
                buscarEscuelas(request, response);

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
            throw new ServletException("Error al consultar escuelas", e);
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
                guardarEscuela(request, response, false);

            } else if ("7".equals(opcion)) {
                guardarEscuela(request, response, true);

            } else if ("8".equals(opcion)) {
                eliminarEscuela(request, response);

            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);

        } catch (SQLException e) {
            throw new ServletException("Error en el mantenimiento de escuelas", e);
        }
    }

    private void mostrarBusqueda(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/views/escuela/buscar.jsp")
                .forward(request, response);
    }

    private void listarEscuelas(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        request.setAttribute("escuelas",
                dao.listarEscuelas());

        mostrarBusqueda(request, response);
    }

    private void buscarEscuelas(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        String busqueda = obtenerTexto(request, "busqueda");
        String criterio = request.getParameter("criterio");

        if ("todos".equals(criterio)) {
            listarEscuelas(request, response);
            return;
        }

        if (busqueda.isEmpty() || busqueda.length() > 100) {

            request.setAttribute("mensaje",
                    "Ingrese una busqueda valida");

            mostrarBusqueda(request, response);
            return;
        }

        request.setAttribute("escuelas",
                dao.buscarEscuelas(busqueda));

        mostrarBusqueda(request, response);
    }

    private void prepararInsertar(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        cargarFacultades(request);

        request.getRequestDispatcher("/views/escuela/insertar.jsp")
                .forward(request, response);
    }

    private void prepararActualizar(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Escuela es = dao.obtenerEscuela(id);

        if (es == null || es.getEstado() != 1) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("escuela", es);

        cargarFacultades(request);

        request.getRequestDispatcher("/views/escuela/actualizar.jsp")
                .forward(request, response);
    }

    private void prepararEliminar(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Escuela es = dao.obtenerEscuela(id);

        if (es == null || es.getEstado() != 1) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("escuela", es);

        request.getRequestDispatcher("/views/escuela/eliminar.jsp")
                .forward(request, response);
    }

    private void guardarEscuela(HttpServletRequest request,
            HttpServletResponse response, boolean actualizar)
            throws SQLException, ServletException, IOException {

        String vista = actualizar
                ? "/views/escuela/actualizar.jsp"
                : "/views/escuela/insertar.jsp";

        Escuela es = new Escuela();

        if (actualizar) {
            es.setIdEscuela(
                    Integer.parseInt(request.getParameter("id")));
        }

        es.setNombreEscuela(
                obtenerTexto(request, "nombreEscuela"));

        es.setSigla(
                obtenerTexto(request, "sigla"));

        try {

            int idFacultad = Integer.parseInt(
                    request.getParameter("idFacultad"));

            if (idFacultad <= 0) {
                throw new NumberFormatException();
            }

            Facultad facultad = new Facultad();
            facultad.setIdFacultad(idFacultad);

            es.setFacultad(facultad);

        } catch (NumberFormatException e) {

            request.setAttribute("mensaje",
                    "Seleccione una facultad");

            cargarFacultades(request);

            request.getRequestDispatcher(vista)
                    .forward(request, response);

            return;
        }

        if (es.getNombreEscuela().isEmpty()
                || es.getNombreEscuela().length() > 100
                || es.getSigla().isEmpty()
                || es.getSigla().length() > 20) {

            request.setAttribute("mensaje",
                    "Verifique los campos del formulario");

            cargarFacultades(request);

            request.getRequestDispatcher(vista)
                    .forward(request, response);

            return;
        }

        try {

            if (actualizar) {
                dao.actualizarEscuela(es);
            } else {
                dao.insertarEscuela(es);
            }

            response.sendRedirect(request.getContextPath()
                    + "/EscuelaServlet?opcion=2&criterio=todos");

        } catch (SQLException e) {

            request.setAttribute("mensaje", obtenerMensajeError(e));

            cargarFacultades(request);

            request.getRequestDispatcher(vista)
                    .forward(request, response);
        }
    }

    private void eliminarEscuela(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {

            dao.eliminarEscuela(id);

            response.sendRedirect(request.getContextPath()
                    + "/EscuelaServlet?opcion=2&criterio=todos");

        } catch (SQLException e) {

            request.setAttribute("mensaje", obtenerMensajeError(e));

            listarEscuelas(request, response);
        }
    }

    private void cargarFacultades(HttpServletRequest request)
            throws SQLException {

        request.setAttribute("facultades",
                facultadDao.listarFacultadesActivas());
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
            return "La escuela ya se encuentra registrada";
        }

        throw e;
    }
}
