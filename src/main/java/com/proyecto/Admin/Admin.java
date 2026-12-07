package com.proyecto.Admin;

import com.proyecto.Usuario.Usuario;

public class Admin extends Usuario {

    public Admin(){}
    public Admin(String nombre, String correo, String telefono, String contrasena, boolean rol) {
        super(nombre, correo, telefono, contrasena, rol);
    }
    public Admin(int id, String nombre, String correo, String telefono, boolean rol) {
        super(id, nombre, correo, telefono, rol);
    }

}
