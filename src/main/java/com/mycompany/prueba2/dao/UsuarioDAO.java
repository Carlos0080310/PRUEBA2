package com.mycompany.prueba2.dao;

// Importa la clase encargada de generar las conexiones JDBC.
import com.mycompany.prueba2.conexion.ConexionBD;
// Importa la clase Usuario, que representa los datos de la tabla usuarios.
import com.mycompany.prueba2.modelo.Usuario;
// Importaciones necesarias para trabajar con JDBC.
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// Importaciones para trabajar con listas de usuarios.
import java.util.ArrayList;
import java.util.List;

// Clase DAO (Data Access Object).
// Centraliza todas las consultas SQL relacionadas con la tabla usuarios.
public class UsuarioDAO {

    // Método para insertar un nuevo usuario en la base de datos.
  
    public void insertar(Usuario usuario) {
    String sql = "INSERT INTO usuarios (nombre, clave) VALUES (?, ?)";
    try (Connection con = ConexionBD.obtenerConexion();
         PreparedStatement ps = con.prepareStatement(sql)) {
        
        ps.setString(1, usuario.getNombre());
        ps.setString(2, usuario.getClave());
        
        int filasAfectadas = ps.executeUpdate();
        System.out.println("DEBUG: Se insertaron " + filasAfectadas + " filas.");
        
    } catch (SQLException e) {
        System.err.println("¡ERROR CRÍTICO AL INSERTAR!");
        e.printStackTrace(); // Esto imprimirá el error real en la consola de NetBeans
    }
}

    // Método para consultar todos los usuarios registrados.
    public List<Usuario> listar() {
        // Lista donde se almacenarán los usuarios recuperados.
        List<Usuario> lista = new ArrayList<>();
        // Consulta SQL para obtener todos los registros.
        String sql = "SELECT * FROM usuarios";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            // Recorre cada fila obtenida de la consulta.
            while (rs.next()) {
                // Cree un objeto Usuario vacío.
                Usuario usuario = new Usuario();
                // Asigna los valores recuperados desde la BD.
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setClave(rs.getString("clave"));
                // Agrega el usuario a la lista.
                lista.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // Retorna la lista completa de usuarios.
        return lista;
    }

    // Método para buscar un usuario por su ID.
    public Usuario buscarPorId(int id) {
        // Inicialmente el objeto es nulo.
        Usuario usuario = null;
        // Consulta SQL con condición WHERE.
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Asigna el ID recibido al parámetro de la consulta.
            ps.setInt(1, id);
            // Ejecuta la consulta.
            ResultSet rs = ps.executeQuery();
            // Si encuentra un registro.
            if (rs.next()) {
                // Crea un objeto Usuario.
                usuario = new Usuario();
                // Asigna los datos recuperados.
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setClave(rs.getString("clave"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        // Retorna el usuario encontrado.
        return usuario;
    }

    // Método para actualizar un usuario existente.
    public void actualizar(Usuario usuario) {
        // Consulta SQL de actualización.
        String sql = "UPDATE usuarios SET nombre = ?, clave = ? WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Nuevo nombre.
            ps.setString(1, usuario.getNombre());
            // Nueva clave.
            ps.setString(2, usuario.getClave());
            // ID del registro a modificar.
            ps.setInt(3, usuario.getId());
            // Ejecuta la actualización.
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Método para eliminar un usuario por ID.
    public void eliminar(int id) {
        // Consulta SQL de eliminación.
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Asigna el ID que será eliminado.
            ps.setInt(1, id);
            // Ejecuta la eliminación.
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}