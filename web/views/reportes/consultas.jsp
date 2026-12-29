<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%@page import="beans.Facultad"%>
<%@page import="beans.Escuela"%>
<%@page import="java.util.List"%>
<%@page import="util.HtmlUtil"%>

<%
    List<Facultad> facultades
            = (List<Facultad>) request.getAttribute("facultades");

    List<Escuela> escuelas
            = (List<Escuela>) request.getAttribute("escuelas");
%>

<!DOCTYPE html>
<html lang="es">

    <head>

        <meta charset="UTF-8">

        <title>Consultas y Reportes</title>

        <link rel="stylesheet"
              href="<%= request.getContextPath()%>/css/estilos.css?v=2">

    </head>

    <body>

        <div class="layout">

            <%@include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Consultas y Reportes</h1>

                <section class="panel">

                    <div class="campo">

                        <label for="buscarReporte">
                            Buscar reporte
                        </label>

                        <input type="text"
                               id="buscarReporte"
                               placeholder="Ingrese el nombre del reporte"
                               oninput="buscarReportes()">

                    </div>

                </section>

                <section class="panel">

                    <table class="tabla">

                        <thead>

                            <tr>
                                <th>N.º</th>
                                <th>Descripción</th>
                                <th>Acción</th>
                            </tr>

                        </thead>

                        <tbody id="listaReportes">

                            <tr>

                                <td>1</td>

                                <td>Estudiantes por escuela</td>

                                <td>

                                    <button type="button"
                                            class="btn"
                                            onclick="mostrarFiltro('filtroEscuela')">

                                        Seleccionar

                                    </button>

                                </td>

                            </tr>

                            <tr>

                                <td>2</td>

                                <td>Estudiantes por facultad</td>

                                <td>

                                    <button type="button"
                                            class="btn"
                                            onclick="mostrarFiltro('filtroFacultad')">

                                        Seleccionar

                                    </button>

                                </td>

                            </tr>

                            <tr>

                                <td>3</td>

                                <td>Listado general de estudiantes</td>

                                <td>

                                    <a class="btn"
                                       href="<%= request.getContextPath()%>/ReporteServlet?opcion=2"
                                       target="_blank">

                                        Generar

                                    </a>

                                </td>

                            </tr>

                        </tbody>

                    </table>

                </section>

                <!-- FILTRO POR FACULTAD -->

                <div id="filtroFacultad" hidden>

                    <section class="panel">

                        <h3>Estudiantes por facultad</h3>

                        <form action="<%= request.getContextPath()%>/ReporteServlet"
                              method="GET"
                              target="_blank">

                            <input type="hidden"
                                   name="opcion"
                                   value="3">

                            <div class="campo">

                                <label for="idFacultad">
                                    Facultad
                                </label>

                                <select name="idFacultad"
                                        id="idFacultad"
                                        required>

                                    <option value="">
                                        Seleccione una facultad
                                    </option>

                                    <% for (Facultad f : facultades) {%>

                                    <option value="<%= f.getIdFacultad()%>">

                                        <%= HtmlUtil.escapar(
                                                f.getNombreFacultad())%>

                                    </option>

                                    <% }%>

                                </select>

                            </div>

                            <br>

                            <button type="submit" class="btn">
                                Generar reporte
                            </button>

                        </form>

                    </section>

                </div>

                <!-- FILTRO POR ESCUELA -->

                <div id="filtroEscuela" hidden>

                    <section class="panel">

                        <h3>Estudiantes por escuela</h3>

                        <form action="<%= request.getContextPath()%>/ReporteServlet"
                              method="GET"
                              target="_blank">

                            <input type="hidden"
                                   name="opcion"
                                   value="4">

                            <div class="campo">

                                <label for="idEscuela">
                                    Escuela
                                </label>

                                <select name="idEscuela"
                                        id="idEscuela"
                                        required>

                                    <option value="">
                                        Seleccione una escuela
                                    </option>

                                    <% for (Escuela e : escuelas) {%>

                                    <option value="<%= e.getIdEscuela()%>">

                                        <%= HtmlUtil.escapar(
                                                e.getNombreEscuela())%>

                                    </option>

                                    <% }%>

                                </select>

                            </div>

                            <br>

                            <button type="submit" class="btn">
                                Generar reporte
                            </button>

                        </form>

                    </section>

                </div>

            </main>

        </div>

        <script>

            function mostrarFiltro(id) {

                document.getElementById("filtroFacultad").hidden = true;

                document.getElementById("filtroEscuela").hidden = true;

                document.getElementById(id).hidden = false;
            }

            function buscarReportes() {

                const texto = document
                        .getElementById("buscarReporte")
                        .value.toLowerCase().trim();

                const filas = document.querySelectorAll(
                        "#listaReportes tr");

                filas.forEach(function (fila) {

                    const nombre =
                            fila.cells[1].textContent.toLowerCase();

                    fila.hidden = !nombre.includes(texto);
                });

                document.getElementById("filtroFacultad").hidden = true;
                document.getElementById("filtroEscuela").hidden = true;
            }

        </script>

    </body>

</html>