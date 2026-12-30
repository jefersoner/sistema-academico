<%@page import="dto.EstudianteVista"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>


<%@page import="beans.Facultad"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Map"%>
<%@page import="util.HtmlUtil"%>

<%
    List<EstudianteVista> estudiantes
            = (List<EstudianteVista>) request.getAttribute("estudiantes");

    Facultad facultad
            = (Facultad) request.getAttribute("facultad");

    Map<String, Integer> resumenEscuelas
            = (Map<String, Integer>) request.getAttribute("resumenEscuelas");

    if (estudiantes == null
            || facultad == null
            || resumenEscuelas == null) {

        response.sendRedirect(
                request.getContextPath() + "/ReporteServlet?opcion=1");

        return;
    }

    int numero = 1;

    int total = estudiantes.size();
%>

<!DOCTYPE html>

<html lang="es">

    <head>

        <meta charset="UTF-8">

        <title>Estudiantes por facultad</title>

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

                        <th colspan="4" class="encabezado">

                            <%@include file="/WEB-INF/fragmentos/encabezado-reporte.jspf" %>

                            <div class="datos-reporte">

                                <strong>Facultad:</strong>

                                <%= HtmlUtil.escapar(
                                        facultad.getNombreFacultad())%>

                            </div>

                        </th>

                    </tr>

                    <tr class="columnas">

                        <th>N.º</th>
                        <th>Código</th>
                        <th>Apellidos y nombres</th>
                        <th>Escuela profesional</th>

                    </tr>

                </thead>

                <tbody>

                    <% if (estudiantes.isEmpty()) { %>

                    <tr>

                        <td colspan="4" class="sin-datos">

                            No existen estudiantes activos
                            en esta facultad.

                        </td>

                    </tr>

                    <% } else { %>

                    <% for (EstudianteVista e : estudiantes) {%>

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

                            <%= HtmlUtil.escapar(
                                    e.getNombreEscuela())%>

                        </td>

                    </tr>

                    <% } %>

                    <% }%>

                </tbody>

            </table>

            <p class="total">

                Total de estudiantes de la facultad:

                <strong><%= total%></strong>

            </p>




            <% if (total > 0) { %>

            <section class="resumen-reporte">

                <h3>Distribución de estudiantes por escuela</h3>

                <table id="tablaResumenEscuelas">

                    <thead>

                        <tr class="columnas">

                            <th>Escuela profesional</th>
                            <th>Cantidad</th>
                            <th>Participación</th>

                        </tr>

                    </thead>

                    <tbody>

                        <%
                            for (Map.Entry<String, Integer> fila
                                    : resumenEscuelas.entrySet()) {

                                double porcentaje
                                        = fila.getValue() * 100.0 / total;
                        %>

                        <tr>

                            <td>

                                <%= HtmlUtil.escapar(fila.getKey())%>

                            </td>

                            <td class="centrado">

                                <%= fila.getValue()%>

                            </td>

                            <td class="centrado">

                                <%= String.format("%.2f", porcentaje)%> %

                            </td>

                        </tr>

                        <% }%>

                    </tbody>

                    <tfoot>

                        <tr>

                            <td>Total</td>

                            <td class="centrado">
                                <%= total%>
                            </td>

                            <td class="centrado">
                                100 %
                            </td>

                        </tr>

                    </tfoot>

                </table>

            </section>

            <div class="grafico-reporte">

                <h3>Gráfico de estudiantes por escuela</h3>

                <div class="contenedor-grafico">
                    <canvas id="graficoEscuelas"></canvas>
                </div>

            </div>

            <% }%>

        </main>

        <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
        <script>

                document.addEventListener("DOMContentLoaded", function () {

                    const tabla = document.getElementById("tablaResumenEscuelas");
                    const lienzo = document.getElementById("graficoEscuelas");

                    if (tabla === null || lienzo === null || typeof Chart === "undefined") {
                        return;
                    }

                    const filas = tabla.querySelectorAll("tbody tr");

                    const escuelas = [];
                    const cantidades = [];

                    filas.forEach(function (fila) {

                        if (fila.cells.length >= 2) {

                            escuelas.push(fila.cells[0].textContent.trim());

                            cantidades.push(Number(fila.cells[1].textContent.trim()));

                        }

                    });

                    if (escuelas.length === 0 || cantidades.some(Number.isNaN)) {
                        return;
                    }

                    new Chart(lienzo, {

                        type: "bar",

                        data: {

                            labels: escuelas,

                            datasets: [{
                                    label: "Cantidad de estudiantes",
                                    data: cantidades,
                                    backgroundColor: "#354B29",
                                    borderRadius: 5,
                                    maxBarThickness: 60
                                }]

                        },

                        options: {

                            responsive: true,

                            maintainAspectRatio: false,

                            animation: false,
                            
                            plugins: {

                                legend: {
                                    display: false
                                }

                            },

                            scales: {

                                y: {
                                    beginAtZero: true,
                                    ticks: {
                                        precision: 0
                                    },
                                    title: {
                                        display: true,
                                        text: "Cantidad de estudiantes"
                                    }
                                },

                                x: {
                                    title: {
                                        display: true,
                                        text: "Escuela profesional"
                                    }
                                }

                            }

                        }

                    });

                });

        </script>

    </body>

</html>