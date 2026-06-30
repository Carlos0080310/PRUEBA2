package com.mycompany.prueba2.servlet;

import com.mycompany.prueba2.dao.UsuarioDAO;
import com.mycompany.prueba2.modelo.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/UsuarioServlet")
public class UsuarioServlet extends HttpServlet {

    private final UsuarioDAO dao = new UsuarioDAO();

    // --- MÉTODOS GET ---
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        if (accion == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        switch (accion) {
            case "listar":
                request.setAttribute("listaUsuarios", dao.listar());
                request.getRequestDispatcher("listar.jsp").forward(request, response);
                break;

            case "editar":
                int idEditar = Integer.parseInt(request.getParameter("id"));
                Usuario usuarioEditar = dao.buscarPorId(idEditar);
                request.setAttribute("usuario", usuarioEditar);
                request.getRequestDispatcher("editar.jsp").forward(request, response);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(idEliminar);
                response.sendRedirect("UsuarioServlet?accion=listar");
                break;

            default:
                response.sendRedirect("index.jsp");
                break;
        }
    }

    // --- MÉTODO POST ---
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Permite manejar caracteres especiales (tildes, ñ)
        request.setCharacterEncoding("UTF-8");
        
        String accion = request.getParameter("accion");

        if (accion == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        switch (accion) {
            case "guardar":
                String nombre = request.getParameter("nombre");
                String clave = request.getParameter("clave");
                Usuario nuevoUsuario = new Usuario(nombre, clave);
                dao.insertar(nuevoUsuario);
                response.sendRedirect("UsuarioServlet?accion=listar");
                break;

            case "actualizar":
                int id = Integer.parseInt(request.getParameter("id"));
                String nombreAct = request.getParameter("nombre");
                String claveAct = request.getParameter("clave");
                Usuario usuarioActualizado = new Usuario(id, nombreAct, claveAct);
                dao.actualizar(usuarioActualizado);
                response.sendRedirect("UsuarioServlet?accion=listar");
                break;

            default:
                response.sendRedirect("index.jsp");
                break;
                
        }
    }
}