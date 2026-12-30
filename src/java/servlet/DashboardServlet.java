/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import beans.Facultad;
import beans.Escuela;

import daos.DashboardDao;
import daos.FacultadDao;
import daos.EscuelaDao;

import dto.DashboardResumenDTO;
import dto.DashboardDistribucionFacultadDTO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author JEFERSON
 */
@WebServlet(name = "DashboardServlet", urlPatterns = {"/DashboardServlet"})
public class DashboardServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    private static final String VISTA = "/views/dashboards/";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // Obtener los filtros seleccionados
            int idFacultad = leerFiltro(request, "idFacultad");
            int idEscuela = leerFiltro(request, "idEscuela");

            // Crear los DAO
            DashboardDao dashboardDao = new DashboardDao();
            FacultadDao facultadDao = new FacultadDao();
            EscuelaDao escuelaDao = new EscuelaDao();

            // Listar facultades activas
            List<Facultad> facultades
                    = facultadDao.listarFacultadesActivas();

            // Listar escuelas activas
            List<Escuela> todasLasEscuelas = escuelaDao.listarEscuelas();

            List<Escuela> escuelas = new ArrayList<>();

            for (Escuela e : todasLasEscuelas) {

                if (e.getEstado() == 1
                        && e.getFacultad() != null
                        && (idFacultad == 0
                        || e.getFacultad().getIdFacultad() == idFacultad)) {

                    escuelas.add(e);
                }
            }

            // Obtener los indicadores
            DashboardResumenDTO resumen
                    = dashboardDao.obtenerResumenDistribucion(
                            idFacultad, idEscuela);

            // Obtener la distribución por facultad
            List<DashboardDistribucionFacultadDTO> distribucion
                    = dashboardDao.listarDistribucionFacultades(
                            idFacultad, idEscuela);

            // Enviar información a la JSP
            request.setAttribute("facultades", facultades);
            request.setAttribute("escuelas", escuelas);

            request.setAttribute("idFacultad", idFacultad);
            request.setAttribute("idEscuela", idEscuela);

            request.setAttribute("resumen", resumen);
            request.setAttribute("distribucion", distribucion);

            // Mostrar dashboard
            mostrar(request, response, "d03_distribucion.jsp");

        } catch (NumberFormatException ex) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "El filtro seleccionado no es válido"
            );

        } catch (SQLException ex) {

            throw new ServletException(
                    "Error al consultar el dashboard de distribución", ex
            );
        }
    }

    private int leerFiltro(HttpServletRequest request, String parametro) {

        String valor = request.getParameter(parametro);

        if (valor == null || valor.trim().isEmpty()) {
            return 0;
        }

        int codigo = Integer.parseInt(valor);

        if (codigo < 0) {
            throw new NumberFormatException("Código no válido");
        }

        return codigo;
    }

    private void mostrar(HttpServletRequest request,
            HttpServletResponse response, String jsp)
            throws ServletException, IOException {

        request.getRequestDispatcher(VISTA + jsp).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
