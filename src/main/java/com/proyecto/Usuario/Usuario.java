package com.proyecto.Usuario;

abstract public class Usuario {

    protected int id;
    protected String nombre;
    protected String correo;
    protected String telefono;
    protected String contrasena;
    protected boolean rol;
    protected int codigo;

    protected Usuario(String nombre, String correo, String telefono, String contrasena, boolean rol,int codigo) {
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.contrasena = contrasena;
        this.rol = rol;
        this.codigo = codigo;
    }

    protected Usuario(int id, String nombre, String correo, String telefono, String contrasena, boolean rol,int codigo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.contrasena = contrasena;
        this.rol = rol;
        this.codigo = codigo;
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

    public boolean getRol(){
        return this.rol;
    }

    public int obtenerCodigo() {
        return codigo;
    }

    public boolean validarNombre() {
        boolean esValido = false;
        String exRegValidarNombre = "^[\\p{L}]+(?:[ '\\-\\.][\\p{L}]+)*$";
        if (!(this.nombre.matches(exRegValidarNombre))) {
            // Alert
        }
        esValido = true;
        return esValido;
    }

    public boolean validarCorreo() {
        boolean esValido = false;
        String exRegValiarCorreo = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (!(this.correo.matches(exRegValiarCorreo))) {
            // Alert
        }
        esValido = true;
        return esValido;
    }

    public boolean validarTelefono() {
        boolean esValido = false;
        String exRegValidarTelefono = "^\\d{3}[\\s-]?\\d{3}[\\s-]?\\d{4}$";
        if (!(this.telefono.matches(exRegValidarTelefono))) {
            // Alert
        }
        esValido = true;
        return esValido;
    }

    public boolean validarContrasena() {
        boolean esValido = false;
        String exRegValidarContrasena = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[\\W_]).{8,64}$";
        if (!(this.contrasena.matches(exRegValidarContrasena))) {
            // Alert
        }
        esValido = true;
        return esValido;
    }

}