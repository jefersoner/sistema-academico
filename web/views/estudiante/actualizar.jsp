<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    boolean actualizar = true;
%>

<!DOCTYPE html>
<html lang="es">

    <head>

        <meta charset="UTF-8">

        <title>Actualizar estudiante</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">

    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Actualizar estudiante</h1>

                <% if (request.getAttribute("estudiante") != null
                            || "POST".equals(request.getMethod())) { %>

                <%@ include file="/WEB-INF/fragmentos/formulario-estudiante.jspf" %>

                <% } else { %>

                <p>No se ha seleccionado un estudiante.</p>

                <a class="btn-secundario"
                   href="${pageContext.request.contextPath}/EstudianteServlet?opcion=1">
                    Regresar
                </a>

                <% }%>

            </main>

        </div>

    </body>

</html>