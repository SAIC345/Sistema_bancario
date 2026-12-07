package com.proyecto.Sesion;

import com.proyecto.Usuario.Usuario;

public class SesionUsuario {
    private static Usuario usuarioActual;
    private SesionUsuario(){}
    public static void iniciarSesion(Usuario usuario){
        usuarioActual = usuario;
    }
    public static Usuario obtenerUsuario(){
        return usuarioActual;
    }
    public static boolean haySesionActiva(){
        return usuarioActual != null;
    }
    public static void cerrarSesion(){
        usuarioActual = null;
    }
}
