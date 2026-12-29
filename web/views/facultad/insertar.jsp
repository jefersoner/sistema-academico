<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    boolean actualizar = false;
%>

<!DOCTYPE html>
<html lang="es">

    <head>
        <meta charset="UTF-8">
        <title>Registrar facultad</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">
    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Registrar facultad</h1>

                <%@ include file="/WEB-INF/fragmentos/formulario-facultad.jspf" %>

            </main>

        </div>

    </body>

</html>