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

    public boolean verificarContrasena(String contrasena) {
        String contrasenaGuardada = repositorioEncriptadorContrasena.obtenerContrasena(null);
        boolean hashedContrasena = BCrypt.checkpw(contrasena, contrasenaGuardada);

        if(!hashedContrasena){
            //alerta contraseña incorrecta
        }

        return hashedContrasena;
    }
}
