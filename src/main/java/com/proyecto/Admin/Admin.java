package com.proyecto.Admin;

import com.proyecto.Usuario.Usuario;

public class Admin extends Usuario {

    Admin(String nombre, String correo, String telefono, String contrasena, boolean rol, int codigo) {
        super(nombre, correo, telefono, contrasena, rol, codigo);
    }

}
