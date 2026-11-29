package com.proyecto.Cliente;

import com.proyecto.Cuenta.Cuenta;
import com.proyecto.Usuario.Usuario;

public class Cliente extends Usuario {

    Cuenta cuenta;

    Cliente(String nombre, String correo, String telefono, String contrasena, boolean rol, int codigo) {
        super(nombre, correo, telefono, contrasena, rol, codigo);
    }

    public Cuenta obtenerDetallesCuenta() {
        return cuenta;
    }

}
