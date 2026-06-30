<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.prueba2.modelo.Usuario"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Editar Usuario</title>
    </head>
    <body>
        <h2>Editar Usuario</h2>

        <%
            // 1. Recuperar el objeto Usuario enviado desde el Servlet
            Usuario usuario = (Usuario) request.getAttribute("usuario");

            // 2. Verificar que el usuario exista
            if (usuario != null) {
        %>

        <form action="UsuarioServlet" method="post">
            
            <input type="hidden" name="accion" value="actualizar">
            
            <input type="hidden" name="id" value="<%= usuario.getId() %>">

            <label>Nombre:</label>
            <input type="text" name="nombre" value="<%= usuario.getNombre() %>" required>
            <br><br>

            <label>Clave:</label>
            <input type="text" name="clave" value="<%= usuario.getClave() %>" required>
            <br><br>

            <button type="submit">Actualizar</button>
        </form>

        <%
            } else {
        %>
            <p>No se encontró el usuario.</p>
        <%
            }
        %>

        <br>
        <a href="UsuarioServlet?accion=listar">Volver al listado</a>
    </body>
</html>