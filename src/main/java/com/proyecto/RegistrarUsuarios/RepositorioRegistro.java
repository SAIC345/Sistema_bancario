package com.proyecto.RegistrarUsuarios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.proyecto.BaseDatos.BaseDatosConexion;
import com.proyecto.Usuario.Usuario;

public class RepositorioRegistro implements IRepositorioRegistro {
    
    public boolean insertarUsuario(Usuario nuevoUsuario) {
        String query = "INSERT INTO USUARIOS(Nombre, Contraseña, Numero_telefonico, Correo, Rol) VALUES(?,?,?,?,?)";
        try (Connection conexion = BaseDatosConexion.conexion();) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setString(1, nuevoUsuario.obtenerNombre());
            pStatement.setString(2, nuevoUsuario.obtenerContrasena());
            pStatement.setString(3, nuevoUsuario.getTelefono());
            pStatement.setString(4, nuevoUsuario.obtenerCorreo());
            pStatement.setBoolean(5, nuevoUsuario.getRol());

            return pStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar usuario");
            e.printStackTrace();
            return false;
        }

    }

    public List<String> leerUsuarios() {
        List<String> usuarios = new ArrayList<String>();
        String query = "SELECT Correo FROM USUARIOS";
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            ResultSet rSet = pStatement.executeQuery();
            while (rSet.next()) {
                usuarios.add(rSet.getString("Correo"));
            }
            return usuarios;
        } catch (SQLException e) {
            System.out.println("Fallo la carga de usuarios");
            e.printStackTrace();
            return usuarios = null;
        }
    }
}
