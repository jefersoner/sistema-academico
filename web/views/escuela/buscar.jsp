<%@page import="util.HtmlUtil"%>
<%@page import="beans.Escuela"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    List<Escuela> lista
            = (List<Escuela>) request.getAttribute("escuelas");

    String mensaje = (String) request.getAttribute("mensaje");
    String busqueda = request.getParameter("busqueda");
%>

<!DOCTYPE html>
<html lang="es">

    <head>

        <meta charset="UTF-8">
        <title>Mantenimiento de escuelas</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">

    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Mantenimiento de escuelas</h1>

                <div class="panel">

                    <form class="formulario-busqueda"
                          action="${pageContext.request.contextPath}/EscuelaServlet"
                          method="GET">

                        <input type="hidden" name="opcion" value="2">

                        <div class="grupo-busqueda">

                            <input type="text" name="busqueda"
                                   value="<%= HtmlUtil.escapar(busqueda)%>"
                                   placeholder="Buscar por nombre, sigla o facultad"
                                   maxlength="100" required>

                            <button type="submit" class="btn">
                                Buscar
                            </button>

                        </div>

                    </form>

                    <div class="acciones">

                        <a class="btn-secundario"
                           href="${pageContext.request.contextPath}/EscuelaServlet?opcion=2&amp;criterio=todos">
                            Listar todos
                        </a>

                        <a class="btn-secundario"
                           href="${pageContext.request.contextPath}/EscuelaServlet?opcion=1">
                            Limpiar
                        </a>

                        <a class="btn"
                           href="${pageContext.request.contextPath}/EscuelaServlet?opcion=3">
                            Nueva escuela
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
                                <th>Código</th>
                                <th>Escuela</th>
                                <th>Sigla</th>
                                <th>Facultad</th>
                                <th>Modificar</th>
                                <th>Eliminar</th>
                            </tr>
                        </thead>

                        <tbody>

                            <% if (lista != null) {

                                    for (Escuela es : lista) {%>

                            <tr>

                                <td><%= es.getIdEscuela()%></td>

                                <td>
                                    <%= HtmlUtil.escapar(es.getNombreEscuela())%>
                                </td>

                                <td>
                                    <%= HtmlUtil.escapar(es.getSigla())%>
                                </td>

                                <td>
                                    <%= HtmlUtil.escapar(es.getFacultad().getNombreFacultad())%>
                                </td>

                                <td>
                                    <a class="btn-modificar"
                                       href="${pageContext.request.contextPath}/EscuelaServlet?opcion=4&amp;id=<%= es.getIdEscuela()%>">
                                        M
                                    </a>
                                </td>

                                <td>
                                    <a class="btn-eliminar"
                                       href="${pageContext.request.contextPath}/EscuelaServlet?opcion=5&amp;id=<%= es.getIdEscuela()%>">
                                        E
                                    </a>
                                </td>

                            </tr>

                            <% }

                                    } %>

                            <% if (lista == null) { %>

                            <tr>
                                <td colspan="6" class="tabla-vacia">
                                    Realice una búsqueda para visualizar las escuelas.
                                </td>
                            </tr>

                            <% } else if (lista.isEmpty()) { %>

                            <tr>
                                <td colspan="6" class="tabla-vacia">
                                    No se encontraron escuelas.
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