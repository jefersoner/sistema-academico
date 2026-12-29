<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@page import="beans.EstudianteVista"%>
<%@page import="java.util.List"%>
<%@page import="util.HtmlUtil"%>

<%
    List<EstudianteVista> estudiantes =
            (List<EstudianteVista>) request.getAttribute("estudiantes");

    if (estudiantes == null) {

        response.sendRedirect(
                request.getContextPath() + "/ReporteServlet?opcion=1");

        return;
    }

    int numero = 1;
%>

<!DOCTYPE html>

<html lang="es">

    <head>

        <meta charset="UTF-8">

        <title>Reporte general de estudiantes</title>

        <link rel="stylesheet"
              href="<%= request.getContextPath()%>/css/reportes.css?v=2">

    </head>

    <body>

        <div class="acciones-reporte">

            <button type="button" onclick="window.print()">
                Imprimir / Guardar PDF
            </button>

        </div>

        <main class="reporte">

            <table>

                <thead>

                    <tr>

                        <th colspan="5" class="encabezado">

                            <%@include file="/WEB-INF/fragmentos/encabezado-reporte.jspf" %>

                        </th>

                    </tr>

                    <tr class="columnas">

                        <th>N.º</th>
                        <th>Código</th>
                        <th>Apellidos y nombres</th>
                        <th>Escuela profesional</th>
                        <th>Facultad</th>

                    </tr>

                </thead>

                <tbody>

                    <% if (estudiantes.isEmpty()) { %>

                    <tr>

                        <td colspan="5" class="sin-datos">
                            No se encontraron estudiantes.
                        </td>

                    </tr>

                    <% } else { %>

                    <% for (EstudianteVista e : estudiantes) { %>

                    <tr>

                        <td><%= numero++%></td>

                        <td>
                            <%= HtmlUtil.escapar(e.getCodigo())%>
                        </td>

                        <td>

                            <%= HtmlUtil.escapar(e.getApellidoPa())%>

                            <%= HtmlUtil.escapar(e.getApellidoMa())%>,

                            <%= HtmlUtil.escapar(e.getNombreEstudiante())%>

                        </td>

                        <td>
                            <%= HtmlUtil.escapar(e.getNombreEscuela())%>
                        </td>

                        <td>
                            <%= HtmlUtil.escapar(e.getNombreFacultad())%>
                        </td>

                    </tr>

                    <% } %>

                    <% } %>

                </tbody>

            </table>

            <p class="total">

                Total de estudiantes activos:

                <strong><%= estudiantes.size()%></strong>

            </p>

        </main>

    </body>

</html>