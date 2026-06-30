package com.mycompany.prueba2.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // URL de conexión a MySQL.
    // localhost: servidor local.
    // 3306: puerto de MySQL.
    // sistema_prueba2: nombre de la base de datos.
    private static final String URL = "jdbc:mysql://localhost:3306/sistema_prueba2?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    
    // Usuario con el que se accederá a MySQL.
    private static final String USER = "root";
    
    // Contraseña del usuario de MySQL.
    private static final String PASSWORD = "Bogota2026*";

    // Bloque estático.
    // Se ejecuta una sola vez cuando la clase se carga en memoria.
    static {
        try {
            // Carga el controlador JDBC de MySQL.
            // Permite que Java reconozca cómo comunicarse con MySQL.
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Mensaje de confirmación en consola.
            System.out.println("Driver de MySQL cargado correctamente.");
            
        } catch (ClassNotFoundException e) {
            // Mensaje si el controlador no fue encontrado.
            System.out.println("Error: no se encontró el driver de MySQL.");
            
            // Muestra el detalle completo del error.
            e.printStackTrace();
        }
    }

    // Método público y estático para obtener una conexión.
    // Puede ser utilizado desde cualquier clase sin crear un objeto.
    public static Connection obtenerConexion() throws SQLException {
        // Retorna una conexión utilizando:
        // URL de la base de datos, Usuario y Contraseña.
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}


















































