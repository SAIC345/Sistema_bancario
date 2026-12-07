package com.proyecto.InicioSesion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.proyecto.Admin.Admin;
import com.proyecto.BaseDatos.BaseDatosConexion;
import com.proyecto.Cliente.Cliente;
import com.proyecto.Usuario.Usuario;

public class RepositorioInicioSesion implements IRepositorioInicioSesion{
    
    public boolean consultarExistencia(InicioSesion inicioSesion){
        String query = "SELECT 1 FROM USUARIOS WHERE Correo=?";
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setString(1, inicioSesion.getCorreo());
            try(ResultSet rSet = pStatement.executeQuery()){
                return rSet.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Usuario obtenerUsuario(InicioSesion inicioSesion){
        String query = "SELECT ID_USUARIO, Nombre, Numero_telefonico, Correo, Rol FROM USUARIOS WHERE Correo=?";
        Usuario cliente = new Cliente();
        Usuario admin = new Admin();
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setString(1, inicioSesion.getCorreo());
            ResultSet rSet = pStatement.executeQuery();
            if(rSet.next()){
                boolean rol;
                rol = rSet.getBoolean("Rol");
                if(!rol){
                    cliente = new Cliente(rSet.getInt("ID_USUARIO"), rSet.getString("Nombre"), rSet.getString("Correo"), rSet.getString("Numero_telefonico"), rol);
                    return cliente;
                }
                admin = new Admin(rSet.getInt("ID_USUARIO"), rSet.getString("Nombre"), rSet.getString("Correo"), rSet.getString("Numero_telefonico"), rol);
            }
            return admin;
        } catch (SQLException e) {
            e.printStackTrace();
            return cliente;
        }
    }

}
