<%@page import="util.HtmlUtil"%>
<%@page import="beans.Facultad"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Facultad f
            = (Facultad) request.getAttribute("facultad");
%>

<!DOCTYPE html>
<html lang="es">

    <head>
        <meta charset="UTF-8">
        <title>Eliminar facultad</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">
    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Eliminar facultad</h1>

                <div class="panel">

                    <% if (f != null) {%>

                    <h2>¿Está seguro de eliminar esta facultad?</h2>

                    <p>La facultad quedará desactivada en el sistema.</p>

                    <div class="detalle-estudiante">

                        <p>
                            <strong>Código:</strong>
                            <%= f.getIdFacultad()%>
                        </p>

                        <p>
                            <strong>Facultad:</strong>
                            <%= HtmlUtil.escapar(f.getNombreFacultad())%>
                        </p>

                        <p>
                            <strong>Sigla:</strong>
                            <%= HtmlUtil.escapar(f.getSigla())%>
                        </p>

                    </div>

                    <p>
                        No se podrá eliminar si tiene escuelas activas.
                    </p>

                    <form action="${pageContext.request.contextPath}/FacultadServlet"
                          method="POST">

                        <input type="hidden" name="opcion" value="8">

                        <input type="hidden" name="id"
                               value="<%= f.getIdFacultad()%>">

                        <div class="acciones">

                            <button type="submit" class="btn-eliminar">
                                Confirmar eliminación
                            </button>

                            <a class="btn-secundario"
                               href="${pageContext.request.contextPath}/FacultadServlet?opcion=1">
                                Cancelar
                            </a>

                        </div>

                    </form>

                    <% } else { %>

                    <p>No se ha seleccionado una facultad.</p>

                    <a class="btn-secundario"
                       href="${pageContext.request.contextPath}/FacultadServlet?opcion=1">
                        Regresar
                    </a>

                    <% }%>

                </div>

            </main>

        </div>

    </body>

</html>