<%@page import="util.HtmlUtil"%>
<%@page import="beans.Facultad"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    List<Facultad> lista
            = (List<Facultad>) request.getAttribute("facultades");

    String mensaje = (String) request.getAttribute("mensaje");
    String busqueda = request.getParameter("busqueda");
%>

<!DOCTYPE html>
<html lang="es">

    <head>
        <meta charset="UTF-8">
        <title>Mantenimiento de facultades</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">
    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Mantenimiento de facultades</h1>

                <div class="panel">

                    <form class="formulario-busqueda"
                          action="${pageContext.request.contextPath}/FacultadServlet"
                          method="GET">

                        <input type="hidden" name="opcion" value="2">

                        <div class="grupo-busqueda">

                            <input type="text" name="busqueda"
                                   value="<%= HtmlUtil.escapar(busqueda)%>"
                                   placeholder="Buscar por nombre o sigla"
                                   maxlength="100">

                            <button type="submit" class="btn">
                                Buscar
                            </button>

                        </div>

                    </form>

                    <div class="acciones">

                        <a class="btn-secundario"
                           href="${pageContext.request.contextPath}/FacultadServlet?opcion=2&amp;criterio=todos">
                            Listar todos
                        </a>

                        <a class="btn-secundario"
                           href="${pageContext.request.contextPath}/FacultadServlet?opcion=1">
                            Limpiar
                        </a>

                        <a class="btn"
                           href="${pageContext.request.contextPath}/FacultadServlet?opcion=3">
                            Nueva facultad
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
                                <th>Nombre de facultad</th>
                                <th>Sigla</th>
                                <th>Modificar</th>
                                <th>Eliminar</th>
                            </tr>
                        </thead>

                        <tbody>

                            <% if (lista != null) {

            for (Facultad f : lista) {%>

                            <tr>

                                <td><%= f.getIdFacultad()%></td>

                                <td>
                                    <%= HtmlUtil.escapar(f.getNombreFacultad())%>
                                </td>

                                <td>
                                    <%= HtmlUtil.escapar(f.getSigla())%>
                                </td>

                                <td>
                                    <a class="btn-modificar"
                                       href="${pageContext.request.contextPath}/FacultadServlet?opcion=4&amp;id=<%= f.getIdFacultad()%>">
                                        M
                                    </a>
                                </td>

                                <td>
                                    <a class="btn-eliminar"
                                       href="${pageContext.request.contextPath}/FacultadServlet?opcion=5&amp;id=<%= f.getIdFacultad()%>">
                                        E
                                    </a>
                                </td>

                            </tr>

                            <% }

            } %>

                            <% if (lista == null) { %>

                            <tr>
                                <td colspan="5" class="tabla-vacia">
                                    Realice una búsqueda para visualizar las facultades.
                                </td>
                            </tr>

                            <% } else if (lista.isEmpty()) { %>

                            <tr>
                                <td colspan="5" class="tabla-vacia">
                                    No se encontraron facultades.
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