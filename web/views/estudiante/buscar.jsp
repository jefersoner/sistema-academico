<%@page import="util.HtmlUtil"%>
<%@page import="beans.EstudianteVista"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    List<EstudianteVista> lista
            = (List<EstudianteVista>) request.getAttribute("estudiantes");

    String mensaje = (String) request.getAttribute("mensaje");

    String criterio = request.getParameter("criterio");
    String busqueda = request.getParameter("busqueda");

    if (busqueda == null) {
        busqueda = "";
    }
%>

<!DOCTYPE html>
<html lang="es">

    <head>
        <meta charset="UTF-8">
        <title>Mantenimiento de estudiantes</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">
    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Mantenimiento de estudiantes</h1>

                <div class="panel">

                    <form class="formulario-busqueda"
                          action="${pageContext.request.contextPath}/EstudianteServlet"
                          method="GET">

                        <input type="hidden" name="opcion" value="2">

                        <div class="criterios-busqueda">

                            <label>
                                <input type="radio" name="criterio"
                                       value="nombre"
                                       <%= !"dni".equals(criterio) ? "checked" : ""%>>
                                Nombre
                            </label>

                            <label>
                                <input type="radio" name="criterio"
                                       value="dni"
                                       <%= "dni".equals(criterio) ? "checked" : ""%>>
                                DNI
                            </label>

                        </div>

                        <div class="grupo-busqueda">

                            <input type="text" name="busqueda"
                                   value="<%= HtmlUtil.escapar(busqueda)%>"
                                   placeholder="Ingrese nombre o DNI"
                                   maxlength="262" required>

                            <button type="submit" class="btn">
                                Buscar
                            </button>

                        </div>

                    </form>

                    <div class="acciones">

                        <a class="btn-secundario"
                           href="${pageContext.request.contextPath}/EstudianteServlet?opcion=2&criterio=todos">
                            Listar todos
                        </a>

                        <a class="btn-secundario"
                           href="${pageContext.request.contextPath}/EstudianteServlet?opcion=1">
                            Limpiar
                        </a>

                        <a class="btn"
                           href="${pageContext.request.contextPath}/EstudianteServlet?opcion=3">
                            Nuevo estudiante
                        </a>

                    </div>

                </div>

                <% if (mensaje != null) {%>

                <p class="mensaje-error">
                    <%= HtmlUtil.escapar(mensaje)%>
                </p>

                <% } %>

                <div class="tabla-contenedor">

                    <table class="tabla">

                        <thead>
                            <tr>
                                <th>DNI</th>
                                <th>Estudiante</th>
                                <th>Escuela</th>
                                <th>Facultad</th>
                                <th>Modificar</th>
                                <th>Eliminar</th>
                            </tr>
                        </thead>

                        <tbody>

                            <% if (lista != null) {

                                    for (EstudianteVista e : lista) {%>

                            <tr>
                                <td>
                                    <%= HtmlUtil.escapar(e.getDni())%>
                                </td>

                                <td>
                                    <%= HtmlUtil.escapar(e.getNombreCompleto())%>
                                </td>

                                <td>
                                    <%= HtmlUtil.escapar(e.getNombreEscuela())%>
                                </td>

                                <td>
                                    <%= HtmlUtil.escapar(e.getNombreFacultad())%>
                                </td>

                                <td>
                                    <a class="btn-modificar"
                                       href="${pageContext.request.contextPath}/EstudianteServlet?opcion=4&id=<%= e.getIdEstudiante()%>">
                                        M
                                    </a>
                                </td>

                                <td>
                                    <a class="btn-eliminar"
                                       href="${pageContext.request.contextPath}/EstudianteServlet?opcion=5&id=<%= e.getIdEstudiante()%>">
                                        E
                                    </a>
                                </td>
                            </tr>

                            <% }

                                    } %>

                            <% if (lista == null) { %>

                            <tr>
                                <td colspan="6" class="tabla-vacia">
                                    Realice una búsqueda para visualizar los estudiantes.
                                </td>
                            </tr>

                            <% } else if (lista.isEmpty()) { %>

                            <tr>
                                <td colspan="6" class="tabla-vacia">
                                    No se encontraron estudiantes.
                                </td>
                            </tr>

                            <% } %>

                        </tbody>

                    </table>

                </div>

                <% if (lista != null) {%>

                <p>Total de resultados: <%= lista.size()%></p>

                <% }%>

            </main>

        </div>

    </body>

</html>