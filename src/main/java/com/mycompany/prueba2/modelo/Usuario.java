package com.mycompany.prueba2.modelo;

/**
 * Clase Usuario.
 * Representa la entidad usuario dentro de la aplicación.
 * Cada objeto de esta clase corresponde a un registro de la tabla usuarios.
 */
public class Usuario {

    // Atributo que almacena el identificador único del usuario.
    private int id;

    // Atributo que almacena el nombre del usuario.
    private String nombre;

    // Atributo que almacena la clave del usuario.
    private String clave;

    // Constructor vacío.
    // Permite crear objetos sin enviar información inicial.
    public Usuario() {
    }

    // Constructor completo.
    // Permite crear un objeto con todos sus atributos.
    public Usuario(int id, String nombre, String clave) {
        this.id = id;
        this.nombre = nombre;
        this.clave = clave;
    }

    // Constructor sin id.
    // Se utiliza cuando se registra un nuevo usuario.
    public Usuario(String nombre, String clave) {
        this.nombre = nombre;
        this.clave = clave;
    }

    // Métodos Getter y Setter

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
}