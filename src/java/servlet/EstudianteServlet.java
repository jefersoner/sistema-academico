package servlet;

import beans.Estudiante;
import beans.EstudianteVista;
import daos.EstudianteDao;
import daos.FacultadDao;
import daos.EscuelaDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import util.FotoUtil;
import jakarta.servlet.http.HttpSession;

@WebServlet(name = "EstudianteServlet",
        urlPatterns = {"/EstudianteServlet"})
public class EstudianteServlet extends HttpServlet {

    private final EstudianteDao dao = new EstudianteDao();
    private final FacultadDao facultadDao = new FacultadDao();
    private final EscuelaDao escuelaDao = new EscuelaDao();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");

        try {

            if (opcion == null || "1".equals(opcion)) {
                mostrarBusqueda(request, response);

            } else if ("2".equals(opcion)) {
                buscarEstudiantes(request, response);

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
            throw new ServletException("Error al consultar estudiantes", e);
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
                guardarEstudiante(request, response, false);

            } else if ("7".equals(opcion)) {
                guardarEstudiante(request, response, true);

            } else if ("8".equals(opcion)) {
                eliminarEstudiante(request, response);

            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);

        } catch (SQLException e) {
            throw new ServletException("Error en el mantenimiento de estudiantes", e);
        }
    }

    // Mostrar la pantalla inicial de busqueda
    private void mostrarBusqueda(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        limpiarFotoTemporal(request);

        request.getRequestDispatcher("/views/estudiante/buscar.jsp")
                .forward(request, response);
    }

    // Buscar estudiantes
    private void buscarEstudiantes(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        String criterio = request.getParameter("criterio");
        String busqueda = obtenerTexto(request, "busqueda");

        List<EstudianteVista> lista;

        if ("todos".equals(criterio)) {

            lista = dao.listarEstudiantes();

        } else if ("nombre".equals(criterio)) {

            if (busqueda.isEmpty() || busqueda.length() > 262) {

                request.setAttribute("mensaje",
                        "Ingrese un nombre valido");

                mostrarBusqueda(request, response);
                return;
            }

            lista = dao.buscarPorNombre(busqueda);

        } else if ("dni".equals(criterio)) {

            if (!busqueda.matches("[0-9]{8}")) {

                request.setAttribute("mensaje",
                        "El DNI debe contener 8 digitos");

                mostrarBusqueda(request, response);
                return;
            }

            lista = dao.buscarPorDni(busqueda);

        } else {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        request.setAttribute("estudiantes", lista);

        mostrarBusqueda(request, response);
    }

    // Preparar formulario de registro
    private void prepararInsertar(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        limpiarFotoTemporal(request);

        cargarCatalogos(request);

        request.getRequestDispatcher("/views/estudiante/insertar.jsp")
                .forward(request, response);
    }

    // Preparar formulario de actualizacion
    private void prepararActualizar(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        limpiarFotoTemporal(request);

        int id = Integer.parseInt(request.getParameter("id"));

        EstudianteVista e = dao.obtenerEstudiante(id);

        if (e == null || e.getEstado() != 1) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("estudiante", e);

        cargarCatalogos(request);

        request.getRequestDispatcher("/views/estudiante/actualizar.jsp")
                .forward(request, response);
    }

    // Preparar confirmacion de eliminacion
    private void prepararEliminar(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        EstudianteVista e = dao.obtenerEstudiante(id);

        if (e == null || e.getEstado() != 1) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        request.setAttribute("estudiante", e);

        request.getRequestDispatcher("/views/estudiante/eliminar.jsp")
                .forward(request, response);
    }

    // Insertar o actualizar estudiante
    private void guardarEstudiante(HttpServletRequest request,
            HttpServletResponse response, boolean actualizar)
            throws SQLException, ServletException, IOException {

        String vista = actualizar
                ? "/views/estudiante/actualizar.jsp"
                : "/views/estudiante/insertar.jsp";

        Estudiante e = new Estudiante();

        if (actualizar) {
            e.setIdEstudiante(
                    Integer.parseInt(request.getParameter("id")));
        }

        e.setCodigo(obtenerTexto(request, "codigo"));
        e.setDni(obtenerTexto(request, "dni"));
        e.setNombreEstudiante(obtenerTexto(request, "nombreEstudiante"));
        e.setApellidoPa(obtenerTexto(request, "apellidoPa"));
        e.setApellidoMa(obtenerTexto(request, "apellidoMa"));

        try {

            e.setIdEscuela(
                    Integer.parseInt(request.getParameter("idEscuela")));

            e.setFechaNac(
                    LocalDate.parse(obtenerTexto(request, "fechaNac")));

        } catch (NumberFormatException | DateTimeParseException ex) {

            request.setAttribute("mensaje",
                    "Seleccione una escuela y una fecha valida");

            cargarCatalogos(request);

            request.getRequestDispatcher(vista)
                    .forward(request, response);

            return;
        }

        // Validar los campos antes de enviarlos a MySQL
        if (e.getCodigo().isEmpty()
                || e.getCodigo().length() > 20
                || !e.getDni().matches("[0-9]{8}")
                || e.getNombreEstudiante().isEmpty()
                || e.getNombreEstudiante().length() > 100
                || e.getApellidoPa().isEmpty()
                || e.getApellidoPa().length() > 80
                || e.getApellidoMa().isEmpty()
                || e.getApellidoMa().length() > 80) {

            request.setAttribute("mensaje",
                    "Verifique los campos del formulario");

            cargarCatalogos(request);

            request.getRequestDispatcher(vista)
                    .forward(request, response);

            return;
        }

        HttpSession sesion = request.getSession();

        byte[] fotoTemporal
                = (byte[]) sesion.getAttribute("fotoTemporal");

        String nombreFoto = null;

        try {

            if (fotoTemporal != null) {

                nombreFoto = FotoUtil.guardarFoto(fotoTemporal);

                e.setFoto(nombreFoto);
            }

            if (actualizar) {

                dao.actualizarEstudiante(e);

            } else {

                dao.insertarEstudiante(e);
            }

        } catch (SQLException ex) {

            if (nombreFoto != null) {

                try {

                    FotoUtil.eliminarFoto(nombreFoto);

                } catch (IOException errorArchivo) {

                    log("No se pudo limpiar la fotografía",
                            errorArchivo);
                }
            }

            request.setAttribute("mensaje",
                    obtenerMensajeError(ex));

            cargarCatalogos(request);

            request.getRequestDispatcher(vista)
                    .forward(request, response);

            return;

        } catch (IOException ex) {

            log("Error al guardar fotografía", ex);

            request.setAttribute("mensaje",
                    "No se pudo guardar la fotografía.");

            cargarCatalogos(request);

            request.getRequestDispatcher(vista)
                    .forward(request, response);

            return;
        }

        limpiarFotoTemporal(request);

        response.sendRedirect(request.getContextPath()
                + "/EstudianteServlet?opcion=2&criterio=todos");
    }

    // Eliminacion logica
    private void eliminarEstudiante(HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {

            dao.eliminarEstudiante(id);

            response.sendRedirect(request.getContextPath()
                    + "/EstudianteServlet?opcion=2&criterio=todos");

        } catch (SQLException e) {

            request.setAttribute("mensaje", obtenerMensajeError(e));

            mostrarBusqueda(request, response);
        }
    }

    // Cargar facultades y escuelas activas
    private void cargarCatalogos(HttpServletRequest request)
            throws SQLException {

        request.setAttribute("facultades",
                facultadDao.listarFacultadesActivas());

        request.setAttribute("escuelas",
                escuelaDao.listarEscuelasActivas());
    }

    // Recuperar texto evitando valores nulos
    private String obtenerTexto(HttpServletRequest request,
            String parametro) {

        String valor = request.getParameter(parametro);

        return valor == null ? "" : valor.trim();
    }

    // Obtener mensaje de las reglas de negocio
    private String obtenerMensajeError(SQLException e)
            throws SQLException {

        if ("45000".equals(e.getSQLState())) {
            return e.getMessage();
        }

        if (e.getErrorCode() == 1062) {
            return "El DNI o codigo ya se encuentra registrado";
        }

        throw e;
    }

    private void limpiarFotoTemporal(
            HttpServletRequest request) {

        HttpSession sesion = request.getSession(false);

        if (sesion != null) {

            sesion.removeAttribute("fotoTemporal");

            sesion.removeAttribute("extensionTemporal");
        }
    }
}
