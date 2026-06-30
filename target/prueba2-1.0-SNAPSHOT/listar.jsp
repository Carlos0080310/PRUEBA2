<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.mycompany.prueba2.modelo.Usuario" %>

<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Lista de Usuarios</title>
    </head>
    <body>
        <h2>Usuarios Registrados</h2>
        
        <a href="index.jsp">Nuevo usuario</a>
        <br><br>
        
        <%
            // Recupera el atributo enviado desde el Servlet.
            List<Usuario> lista = (List<Usuario>) request.getAttribute("listaUsuarios");
            
            // Verifica que la lista exista y tenga registros.
            if (lista != null && !lista.isEmpty()) {
        %>
        
        <table border="1" cellpadding="8">
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Clave</th>
                <th>Acciones</th>
            </tr>
            
            <%
                // Recorre cada usuario de la lista.
                for (Usuario u : lista) {
            %>
            <tr>
                <td><%= u.getId() %></td>
                <td><%= u.getNombre() %></td>
                <td><%= u.getClave() %></td>
                <td>
                    <%-- Enlace para editar --%>
                    <a href="UsuarioServlet?accion=editar&id=<%= u.getId() %>">
                        Editar
                    </a>
                    
                    <%-- Enlace para eliminar con confirmación --%>
                    <a href="UsuarioServlet?accion=eliminar&id=<%= u.getId() %>"
                       onclick="return confirm('¿Desea eliminar este usuario?');">
                        Eliminar
                    </a>
                </td>
            </tr>
            <%
                }
            %>
        </table>
        
        <%
            } else {
        %>
            <%-- Mensaje mostrado cuando no existen registros. --%>
            <p>No hay usuarios registrados.</p>
        <%
            }
        %>
    </body>
</html>