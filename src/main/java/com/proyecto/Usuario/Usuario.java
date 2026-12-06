package com.proyecto.Usuario;

abstract public class Usuario {

    protected int id;
    protected String nombre;
    protected String correo;
    protected String telefono;
    protected String contrasena;
    protected boolean rol;

    protected Usuario() {

    }

    protected Usuario(String nombre, String correo, String telefono, String contrasena, boolean rol) {
        this.nombre = validarNombre(nombre);
        this.correo = validarCorreo(correo);
        this.telefono = validarTelefono(telefono);
        this.contrasena = validarContrasena(contrasena);
        this.rol = rol;
    }

    protected Usuario(int id, String nombre, String correo, String telefono, String contrasena, boolean rol) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.contrasena = contrasena;
        this.rol = rol;
    }

    public int getId() {
        return id;
    }

    public String obtenerNombre() {
        return this.nombre;
    }

    public String obtenerCorreo() {
        return this.correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public String obtenerContrasena() {
        return this.contrasena;
    }

    public boolean getRol() {
        return this.rol;
    }

    public String validarNombre(String nombre) {
        String exRegValidarNombre = "^[\\p{L}]+(?:[ '\\-\\.][\\p{L}]+)*$";
        if (!(nombre.matches(exRegValidarNombre))) {
            // Alert
        }
        return nombre;
    }

    public String validarCorreo(String correo) {
        String exRegValiarCorreo = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (!(correo.matches(exRegValiarCorreo))) {
            // Alert
        }
        return correo;
    }

    public String validarTelefono(String telefono) {
        String exRegValidarTelefono = "^\\d{3}[\\s-]?\\d{3}[\\s-]?\\d{4}$";
        if (!(this.telefono.matches(exRegValidarTelefono))) {
            // Alert
        }
        return telefono;
    }

    public String validarContrasena(String contrasena) {
        String exRegValidarContrasena = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[\\W_]).{8,64}$";
        if (!(this.contrasena.matches(exRegValidarContrasena))) {
            // Alert
        }
        return contrasena;
    }

}