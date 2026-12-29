<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    boolean actualizar = true;
%>

<!DOCTYPE html>
<html lang="es">

    <head>
        <meta charset="UTF-8">
        <title>Actualizar facultad</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">
    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Actualizar facultad</h1>

                <% if (request.getAttribute("facultad") != null
                            || "POST".equals(request.getMethod())) { %>

                <%@ include file="/WEB-INF/fragmentos/formulario-facultad.jspf" %>

                <% } else { %>

                <p>No se ha seleccionado una facultad.</p>

                <a class="btn-secundario"
                   href="${pageContext.request.contextPath}/FacultadServlet?opcion=1">
                    Regresar
                </a>

                <% }%>

            </main>

        </div>

    </body>

</html>