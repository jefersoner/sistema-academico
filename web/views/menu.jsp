<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="es">

    <head>

        <meta charset="UTF-8">

        <meta name="viewport"
              content="width=device-width, initial-scale=1.0">

        <title>Sistema Académico</title>

        <link rel="stylesheet"
              href="${pageContext.request.contextPath}/css/estilos.css">

    </head>

    <body>

        <div class="layout">

            <%@ include file="/WEB-INF/fragmentos/cabecera.jspf"%>

            <%@ include file="/WEB-INF/fragmentos/menu-lateral.jspf"%>

            <<main class="contenido-principal">

                <%
                    String usuarioInicio
                            = (String) session.getAttribute("nombreUsuario");

                    String rolInicio
                            = (String) session.getAttribute("nombreRol");
                %>

                <h1>Sistema de Gestión Académica</h1>

                <h2>
                    Bienvenido, <%= util.HtmlUtil.escapar(usuarioInicio)%>
                </h2>

                <p>
                    <strong>Rol:</strong>
                    <%= util.HtmlUtil.escapar(rolInicio)%>
                </p>

            </main>

        </div>

    </body>

</html>