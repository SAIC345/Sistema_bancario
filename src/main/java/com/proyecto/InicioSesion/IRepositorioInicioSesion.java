package com.proyecto.InicioSesion;

import com.proyecto.Usuario.Usuario;

public interface IRepositorioInicioSesion {

    public boolean consultarExistencia(InicioSesion inicioSesion);
    public Usuario obtenerUsuario(InicioSesion inicioSesion);
}
