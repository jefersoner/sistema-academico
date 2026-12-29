<%@page import="util.HtmlUtil"%>
<%@page import="beans.EstudianteVista"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    EstudianteVista e
            = (EstudianteVista) request.getAttribute("estudiante");
%>

<!DOCTYPE html>
<html lang="es">

    <head>

        <meta charset="UTF-8">

        <title>Eliminar estudiante</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">

    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Eliminar estudiante</h1>

                <div class="panel">

                    <% if (e != null) {%>

                    <h2>¿Está seguro de eliminar este estudiante?</h2>

                    <p>El estudiante quedará desactivado en el sistema.</p>

                    <div class="detalle-estudiante">

                        <p>
                            <strong>Código:</strong>
                            <%= HtmlUtil.escapar(e.getCodigo())%>
                        </p>

                        <p>
                            <strong>DNI:</strong>
                            <%= HtmlUtil.escapar(e.getDni())%>
                        </p>

                        <p>
                            <strong>Estudiante:</strong>
                            <%= HtmlUtil.escapar(e.getNombreCompleto())%>
                        </p>

                        <p>
                            <strong>Facultad:</strong>
                            <%= HtmlUtil.escapar(e.getNombreFacultad())%>
                        </p>

                        <p>
                            <strong>Escuela:</strong>
                            <%= HtmlUtil.escapar(e.getNombreEscuela())%>
                        </p>

                    </div>

                    <form action="${pageContext.request.contextPath}/EstudianteServlet"
                          method="POST">

                        <input type="hidden" name="opcion" value="8">

                        <input type="hidden" name="id"
                               value="<%= e.getIdEstudiante()%>">

                        <div class="acciones">

                            <button type="submit" class="btn-eliminar">
                                Confirmar eliminación
                            </button>

                            <a class="btn-secundario"
                               href="${pageContext.request.contextPath}/EstudianteServlet?opcion=1">
                                Cancelar
                            </a>

                        </div>

                    </form>

                    <% } else { %>

                    <p>No se ha seleccionado un estudiante.</p>

                    <a class="btn-secundario"
                       href="${pageContext.request.contextPath}/EstudianteServlet?opcion=1">
                        Regresar
                    </a>

                    <% }%>

                </div>

            </main>

        </div>

    </body>

</html>