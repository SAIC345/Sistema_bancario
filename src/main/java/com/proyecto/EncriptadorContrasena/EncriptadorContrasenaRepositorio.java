package com.proyecto.EncriptadorContrasena;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.proyecto.BaseDatos.BaseDatosConexion;
import com.proyecto.InicioSesion.InicioSesion;

public class EncriptadorContrasenaRepositorio implements IEncriptadorContrasenaRepositorio {

    public String obtenerContrasena(InicioSesion inicioSesion) {
        String query = "SELECT Contraseña FROM USUARIOS WHERE Correo=?";
        String contrasena = "";
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setString(1, inicioSesion.getCorreo());
            ResultSet rSet = pStatement.executeQuery();
            if (rSet.next()) {
                contrasena = rSet.getString("Contraseña");
            }
            return contrasena;
        } catch (SQLException e) {
            e.printStackTrace();
            return contrasena;
        }
    }
}