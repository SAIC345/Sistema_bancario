package com.proyecto.InicioSesion;

import com.proyecto.EncriptadorContrasena.EncriptadorContrasena;
import com.proyecto.Sesion.SesionUsuario;

public class ServicioInicioSesion {
    private final IRepositorioInicioSesion repositorioInicioSesion;
    private final EncriptadorContrasena encriptadorContrasena;
    private final SesionUsuario sesion;

    public ServicioInicioSesion(IRepositorioInicioSesion repositorioInicioSesion, EncriptadorContrasena encriptadorContrasena, SesionUsuario sesion){
        this.repositorioInicioSesion = repositorioInicioSesion;
        this.encriptadorContrasena = encriptadorContrasena;
        this.sesion = sesion;
    }

    public void iniciarSesion(InicioSesion inicioSesion){
        boolean existeUsuario = repositorioInicioSesion.consultarExistencia(inicioSesion);
        if(!existeUsuario){
            throw new RuntimeException("El usuario no existe");
        }
        boolean contrasena = encriptadorContrasena.verificarContrasena(inicioSesion.getContrasena());
        if(!contrasena){
            throw new RuntimeException("La contraseña es incorrecta");
        }

        sesion.iniciarSesion(repositorioInicioSesion.obtenerUsuario(inicioSesion));

    }
}
