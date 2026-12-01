package com.proyecto.EncriptadorContrasena;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.proyecto.BaseDatos.BaseDatosConexion;

public class EncriptadorContrasenaRepositorio implements IEncriptadorContrasenaRepositorio {

    public String leerContrasena(){
        String query = "SELECT Contraseña FROM Usuarios WHERE Correo = ?";
        String contrasena = ""; 
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            ResultSet rSet = pStatement.executeQuery();
            while (rSet.next()) {
                contrasena = rSet.getString("Contraseña");
            }
            return contrasena;
        } catch (SQLException e) {
            e.printStackTrace();
            return contrasena = null;
        }
    }
}