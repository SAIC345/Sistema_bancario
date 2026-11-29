package com.proyecto.EncriptadorContrasena;

import org.mindrot.jbcrypt.BCrypt;

public class EncriptadorContrasena {
    public String hashContrasena(String contrasena) {
        String hashedContrasena = BCrypt.hashpw(contrasena, BCrypt.gensalt(10));
        return hashedContrasena;
    }

    public void verificarContrasena(String contrasena, String contrasenaGuardada) {
        String hashedContrasena = BCrypt.hashpw(contrasena, BCrypt.gensalt(10));
        //verify password with the password in the database
        
    }
}
