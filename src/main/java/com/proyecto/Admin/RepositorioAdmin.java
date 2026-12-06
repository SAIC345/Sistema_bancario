package com.proyecto.Admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.proyecto.BaseDatos.BaseDatosConexion;
import com.proyecto.Cliente.Cliente;
import com.proyecto.RegistrarUsuarios.Registro;

public class RepositorioAdmin implements IRepositorioAdmin {
    Registro registro;

    public RepositorioAdmin(Registro registro) {
        this.registro = registro;
    }

    public boolean crear(Admin admin) {
        return registro.registrarCliente(admin);
    }

    public List<Cliente> verClientes() {
        String query = "SELECT * FROM Usuarios";
        List<Cliente> clientes = new ArrayList<Cliente>();
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            ResultSet rSet = pStatement.executeQuery();
            while (rSet.next()) {
                Cliente cliente = new Cliente(rSet.getInt("ID_USUARIO"), rSet.getString("Nombre"),
                        rSet.getString("Correo"), rSet.getString("Numero_telefonico"), rSet.getString("Contraseña"),
                        rSet.getBoolean("Rol"));
                clientes.add(cliente);
            }
            return clientes;
        } catch (SQLException e) {
            e.printStackTrace();
            return clientes = null;
        }
    }

    public Cliente verCliente(int id) {
        String query = "SELECT * FROM USUARIOS WHERE ID_USUARIO=?";
        Cliente cliente = new Cliente();
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setInt(1, id);
            ResultSet rSet = pStatement.executeQuery();
            while (rSet.next()) {
                cliente = new Cliente(rSet.getInt("ID_USUARIO"), rSet.getString("Nombre"),
                        rSet.getString("Correo"), rSet.getString("Numero_telefonico"), rSet.getString("Contraseña"),
                        rSet.getBoolean("Rol"));
            }
            return cliente;
        } catch (SQLException e) {
            e.printStackTrace();
            return cliente;
        }
    }

    public boolean eliminarCliente(int id) {
        String query = "DELETE FROM USUARIOS WHERE ID_USUARIO=?";
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setInt(1, id);

            return pStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
