package com.proyecto.Cliente;

import com.proyecto.Cuenta.Cuenta;
import com.proyecto.Usuario.Usuario;

public class Cliente extends Usuario {

    Cuenta cuenta;

    public Cliente() {
        
    }

    public Cliente(String nombre, String correo, String telefono, String contrasena, boolean rol) {
        super(nombre, correo, telefono, contrasena, rol);
    }

    public Cliente(int id, String nombre, String correo, String telefono, String contrasena, boolean rol) {
        super(id, nombre, correo, telefono, contrasena, rol);
    }

    public Cuenta obtenerDetallesCuenta() {
        return cuenta;
    }

}
