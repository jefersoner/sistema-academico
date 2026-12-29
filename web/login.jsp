

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilos.css">
        <title>JSP Page</title>
    </head>
    <body class="pagina-login">
        
        <div class="login">
              <h1>Login</h1>

        <form action="${pageContext.request.contextPath}/UsuarioServlet" method="POST">
            <input type="hidden" name="opcion" value="1">
            <label for="nombreUsuario" class="campo-sesion">Usuario <input type="text" id="nombreUsuario"
                                                      name="nombreUsuario"
                                                      maxlength="50"
                                                      autocomplete="username"
                                                      required> </label>
        
            <label for="contrasenia" class="campo-sesion">Contraseña <input type="password" id="contrasenia"
                                                       name="contrasenia"
                                                       autocomplete="current-password"
                                                       required> </label>

            <button type="submit" class="btn-iniciar-sesion">Iniciar sesion</button>
            <p class="mensaje-error">
                ${requestScope.mensaje}
            </p>

        </form>

        </div>
      
    </body>
</html>
