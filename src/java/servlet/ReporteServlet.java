package servlet;

import beans.Escuela;
import beans.EstudianteVista;
import beans.Facultad;

import daos.EscuelaDao;
import daos.EstudianteDao;
import daos.FacultadDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@WebServlet(name = "ReporteServlet",
        urlPatterns = {"/ReporteServlet"})

public class ReporteServlet extends HttpServlet {

    private final EstudianteDao estudianteDao =
            new EstudianteDao();

    private final FacultadDao facultadDao =
            new FacultadDao();

    private final EscuelaDao escuelaDao =
            new EscuelaDao();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String opcion = request.getParameter("opcion");

        try {

            if (opcion == null || "1".equals(opcion)) {

                mostrarConsultas(request, response);

            } else if ("2".equals(opcion)) {

                reporteGeneral(request, response);

            } else if ("3".equals(opcion)) {

                reportePorFacultad(request, response);

            } else if ("4".equals(opcion)) {

                reportePorEscuela(request, response);

            } else {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST);
            }

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Seleccione una opción válida.");

        } catch (SQLException e) {

            throw new ServletException(
                    "Error al generar el reporte", e);
        }
    }

    private void mostrarConsultas(
            HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        request.setAttribute("facultades",
                facultadDao.listarFacultadesActivas());

        request.setAttribute("escuelas",
                escuelaDao.listarEscuelasActivas());

        request.getRequestDispatcher(
                "/views/reportes/consultas.jsp")
                .forward(request, response);
    }

    // Reporte general de estudiantes

    private void reporteGeneral(
            HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        List<EstudianteVista> lista =
                estudianteDao.listarEstudiantes();

        mostrarReporte(
                request,
                response,
                lista,
                "Listado general de estudiantes activos",
                "r_estudiantes.jsp"
        );
    }

    // Reporte de estudiantes por facultad

    private void reportePorFacultad(
            HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int idFacultad = Integer.parseInt(
                request.getParameter("idFacultad"));

        Facultad facultad =
                facultadDao.obtenerFacultad(idFacultad);

        if (facultad == null || facultad.getEstado() != 1) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Facultad no encontrada.");

            return;
        }

        List<EstudianteVista> lista =
                estudianteDao.listarPorFacultad(idFacultad);

        Map<String, Integer> resumenEscuelas =
                new TreeMap<>();

        for (EstudianteVista e : lista) {

            String escuela = e.getNombreEscuela();

            int cantidad = resumenEscuelas
                    .getOrDefault(escuela, 0);

            resumenEscuelas.put(escuela, cantidad + 1);
        }

        request.setAttribute("facultad", facultad);

        request.setAttribute("resumenEscuelas",
                resumenEscuelas);

        mostrarReporte(
                request,
                response,
                lista,
                "Reporte de estudiantes por facultad",
                "r_estudiantes_facultad.jsp"
        );
    }

    // Reporte de estudiantes por escuela

    private void reportePorEscuela(
            HttpServletRequest request,
            HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        int idEscuela = Integer.parseInt(
                request.getParameter("idEscuela"));

        Escuela escuela =
                escuelaDao.obtenerEscuela(idEscuela);

        if (escuela == null || escuela.getEstado() != 1) {

            response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Escuela no encontrada.");

            return;
        }

        List<EstudianteVista> lista =
                estudianteDao.listarPorEscuela(idEscuela);

        request.setAttribute("escuela", escuela);

        mostrarReporte(
                request,
                response,
                lista,
                "Reporte de estudiantes por escuela",
                "r_estudiantes_escuela.jsp"
        );
    }

    // Enviar información a la vista correspondiente

    private void mostrarReporte(
            HttpServletRequest request,
            HttpServletResponse response,
            List<EstudianteVista> lista,
            String titulo,
            String vista)
            throws ServletException, IOException {

        request.setAttribute("estudiantes", lista);

        request.setAttribute("titulo", titulo);

        request.getRequestDispatcher(
                "/views/reportes/" + vista)
                .forward(request, response);
    }
}