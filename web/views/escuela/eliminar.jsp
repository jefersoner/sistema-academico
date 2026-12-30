<%@page import="util.HtmlUtil"%>
<%@page import="beans.Escuela"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Escuela es
            = (Escuela) request.getAttribute("escuela");
%>

<!DOCTYPE html>
<html lang="es">

    <head>

        <meta charset="UTF-8">
        <title>Eliminar escuela</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">

    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Eliminar escuela</h1>

                <div class="panel">

                    <% if (es != null) {%>

                    <h2>¿Está seguro de eliminar esta escuela?</h2>

                    <p>La escuela quedará desactivada en el sistema.</p>

                    <div class="detalle-estudiante">

                        <p>
                            <strong>Código:</strong>
                            <%= es.getIdEscuela()%>
                        </p>

                        <p>
                            <strong>Escuela:</strong>
                            <%= HtmlUtil.escapar(es.getNombreEscuela())%>
                        </p>

                        <p>
                            <strong>Sigla:</strong>
                            <%= HtmlUtil.escapar(es.getSigla())%>
                        </p>

                        <p>
                            <strong>Facultad:</strong>
                            <%= HtmlUtil.escapar(es.getFacultad().getNombreFacultad())%>
                        </p>

                    </div>

                    <p>
                        No se podrá eliminar si tiene estudiantes activos.
                    </p>

                    <form action="${pageContext.request.contextPath}/EscuelaServlet"
                          method="POST">

                        <input type="hidden" name="opcion" value="8">

                        <input type="hidden" name="id"
                               value="<%= es.getIdEscuela()%>">

                        <div class="acciones">

                            <button type="submit" class="btn-eliminar">
                                Confirmar eliminación
                            </button>

                            <a class="btn-secundario"
                               href="${pageContext.request.contextPath}/EscuelaServlet?opcion=1">
                                Cancelar
                            </a>

                        </div>

                    </form>

                    <% } else { %>

                    <p>No se ha seleccionado una escuela.</p>

                    <a class="btn-secundario"
                       href="${pageContext.request.contextPath}/EscuelaServlet?opcion=1">
                        Regresar
                    </a>

                    <% }%>

                </div>

            </main>

        </div>

    </body>

</html>