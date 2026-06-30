<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <%-- Define la codificación de caracteres de la página --%>
        <meta charset="UTF-8">
        <%-- Titulo que aparecerá en la pestaña del navegador --%>
        <title>Registro de Usuarios</title>
    </head>
    <body>
        <%-- Encabezado principal visible para el usuario --%>
        <h2>Formulario de Registro</h2>

        <%--
        Formulario HTML.
        
        action="UsuarioServlet"
        Indica que los datos serán enviados al Servlet.
        
        method="post"
        Indica que la información viajará mediante POST.
        --%>
        <form action="UsuarioServlet" method="post">

            <%--
            Campo oculto.
            
            No es visible para el usuario.
            
            Envia la acción "guardar" al Servlet para que
            éste sepa que debe ejecutar el proceso de inserción.
            --%>
            <input type="hidden" name="accion" value="guardar">

            <%-- Etiqueta descriptiva para el campo nombre --%>
            <label>Nombre:</label>

            <%--
            Campo de texto para ingresar el nombre.
            
            name="nombre"
            Es el nombre que utilizará el Servlet para recuperar el dato.
            
            required
            Obliga al usuario a escribir información antes de enviar.
            --%>
            <input type="text" name="nombre" required>

            <%-- Salto de linea --%>
            <br><br>

            <%-- Etiqueta descriptiva para la clave --%>
            <label>Clave:</label>

            <%--
            Campo de texto para ingresar la clave.
            
            El valor será capturado por el Servlet.
            --%>
            <input type="text" name="clave" required>

            <%-- Separación visual --%>
            <br><br>

            <%--
            Botón que envia el formulario.
            
            Al hacer clic:
            1. Se envian los datos al Servlet.
            2. Se ejecuta el método doPost().
            3. El DAO guarda el usuario en MySQL.
            --%>
            <button type="submit">
                Guardar Usuario
            </button>
        </form>

        <%-- Espacio visual --%>
        <br>

        <%--
        Enlace para consultar los usuarios registrados.
        
        Envia una petición GET al Servlet.
        
        El parámetro accion=listar indica que debe ejecutarse
        el método que consulta todos los usuarios.
        --%>
        <a href="UsuarioServlet?accion=listar">
            Ver lista de usuarios
        </a>
    </body>
</html>