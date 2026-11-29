package com.proyecto.Cliente;

import com.proyecto.Cuenta.Cuenta;
import com.proyecto.Usuario.Usuario;

public class Cliente extends Usuario{

    Cuenta cuenta;
    
    Cliente(String nombre, String correo, String telefono, String contrasena, int codigo){
        super(nombre, correo, telefono, contrasena, codigo);
    }

    public Cuenta obtenerDetallesCuenta() {
        return cuenta;
    }
    
}
