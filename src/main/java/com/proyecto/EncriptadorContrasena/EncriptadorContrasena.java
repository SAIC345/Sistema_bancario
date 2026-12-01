package com.proyecto.EncriptadorContrasena;

import org.mindrot.jbcrypt.BCrypt;

public class EncriptadorContrasena {
    private final IEncriptadorContrasenaRepositorio repositorioEncriptadorContrasena;

    public EncriptadorContrasena(IEncriptadorContrasenaRepositorio repositorio){
        this.repositorioEncriptadorContrasena = repositorio;
    }

    public String hashContrasena(String contrasena) {
        String hashedContrasena = BCrypt.hashpw(contrasena, BCrypt.gensalt(10));
        return hashedContrasena;
    }

    public void verificarContrasena(String contrasena) {
        String hashedContrasena = BCrypt.hashpw(contrasena, BCrypt.gensalt(10));
        String contrasenaGuardada = repositorioEncriptadorContrasena.leerContrasena();

        if(hashedContrasena != contrasenaGuardada){
            //Alert contraseña equivocada
        }
        //Alert Inicio sesion exitoso
    }
}
