package com.proyecto.Cuenta;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.proyecto.BaseDatos.BaseDatosConexion;

public class CuentaRepositorio implements ICuentaRepositorio{
    public boolean crearCuenta(Cuenta cuenta){
        String query = "INSERT INTO CUENTAS(ID_USUARIO, Numero_cuenta, Saldo, Estado) VALUES(?,?,?,?)";
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setInt(1, cuenta.getIdUsuario());
            pStatement.setString(2, cuenta.obtenerNumeroCuenta());
            pStatement.setBigDecimal(3, cuenta.obtenerSaldo());
            pStatement.setString(4, cuenta.getEstado());
            return pStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean existeNumeroCuenta(String numeroCuenta){
        String query = "SELECT 1 FROM CUENTAS WHERE Numero_cuenta=?";
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setString(1, numeroCuenta);

            try (ResultSet rSet = pStatement.executeQuery()) {
                return rSet.next();
            } 
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean actualizarSaldo(int idCuenta, BigDecimal nuevoSaldo, Connection conexion){
        String query= "UPDATE FROM CUENTAS SET Saldo=? WHERE ID_CUENTA=?";
        try (conexion) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setInt(1, idCuenta);
            pStatement.setBigDecimal(2, nuevoSaldo);

            return pStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean consultarCuenta(int idCuenta){
        String query = "SELECT 1 FROM CUENTAS WHERE ID_CUENTA=?";
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setInt(1, idCuenta);
            try (ResultSet rSet = pStatement.executeQuery()) {
                return rSet.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public BigDecimal consultarSaldo(int idCuenta){
        String query = "SELECT Saldo FROM CUENTAS WHERE ID_CUENTA=?";
        BigDecimal saldo = BigDecimal.ZERO;
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setInt(1, idCuenta);
            ResultSet rSet = pStatement.executeQuery();
            if (rSet.next()) {
                saldo = rSet.getBigDecimal("Saldo");
            }
            return saldo;
        } catch (SQLException e) {
            e.printStackTrace();
            return saldo;
        }
    }

}
