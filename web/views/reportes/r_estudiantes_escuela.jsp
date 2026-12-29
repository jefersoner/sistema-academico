<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@page import="beans.EstudianteVista"%>
<%@page import="beans.Escuela"%>
<%@page import="java.util.List"%>
<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="util.HtmlUtil"%>

<%
    List<EstudianteVista> estudiantes =
            (List<EstudianteVista>) request.getAttribute("estudiantes");

    Escuela escuela =
            (Escuela) request.getAttribute("escuela");

    if (estudiantes == null || escuela == null) {

        response.sendRedirect(
                request.getContextPath() + "/ReporteServlet?opcion=1");

        return;
    }

    int numero = 1;

    DateTimeFormatter formatoFecha =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");
%>

<!DOCTYPE html>

<html lang="es">

    <head>

        <meta charset="UTF-8">

        <title>Estudiantes por escuela</title>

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

                            <div class="datos-reporte">

                                <div>

                                    <strong>Facultad:</strong>

                                    <%= HtmlUtil.escapar(
                                            escuela.getNombreFacultad())%>

                                </div>

                                <div>

                                    <strong>Escuela profesional:</strong>

                                    <%= HtmlUtil.escapar(
                                            escuela.getNombreEscuela())%>

                                </div>

                            </div>

                        </th>

                    </tr>

                    <tr class="columnas">

                        <th>N.º</th>
                        <th>Código</th>
                        <th>DNI</th>
                        <th>Apellidos y nombres</th>
                        <th>Fecha de nacimiento</th>

                    </tr>

                </thead>

                <tbody>

                    <% if (estudiantes.isEmpty()) { %>

                    <tr>

                        <td colspan="5" class="sin-datos">

                            No existen estudiantes activos
                            en esta escuela.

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

                            <%= HtmlUtil.escapar(e.getDni())%>

                        </td>

                        <td>

                            <%= HtmlUtil.escapar(e.getApellidoPa())%>

                            <%= HtmlUtil.escapar(e.getApellidoMa())%>,

                            <%= HtmlUtil.escapar(e.getNombreEstudiante())%>

                        </td>

                        <td class="centrado">

                            <%= e.getFechaNac().format(formatoFecha)%>

                        </td>

                    </tr>

                    <% } %>

                    <% } %>

                </tbody>

            </table>

            <p class="total">

                Total de estudiantes de la escuela:

                <strong><%= estudiantes.size()%></strong>

            </p>

        </main>

    </body>

</html>