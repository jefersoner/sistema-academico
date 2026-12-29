<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    boolean actualizar = false;
%>

<!DOCTYPE html>
<html lang="es">

    <head>

        <meta charset="UTF-8">

        <title>Registrar estudiante</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">

    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf" %>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf" %>

            <main class="contenido-principal">

                <h1>Registrar estudiante</h1>

                <%@ include file="/WEB-INF/fragmentos/formulario-estudiante.jspf" %>

            </main>

        </div>

    </body>

</html>