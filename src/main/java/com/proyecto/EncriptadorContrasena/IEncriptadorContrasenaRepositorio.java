package com.proyecto.EncriptadorContrasena;

import com.proyecto.InicioSesion.InicioSesion;

public interface IEncriptadorContrasenaRepositorio {
    public String obtenerContrasena(InicioSesion inicioSesion);
}