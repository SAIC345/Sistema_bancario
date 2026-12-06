package com.proyecto.Cuenta.Deposito;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.proyecto.Cuenta.Cuenta;

public class DepositoRepositorio implements IDepositoRepositorio{
    public boolean crearDeposito(Cuenta cuenta, Deposito deposito, Connection conexion){
        String query = "INSERT INTO DEPOSITOS(ID_CUENTA, Monto, Fecha_deposito) VALUES(?,?,?)";
        try (conexion) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setInt(1, cuenta.getIdCuenta());
            pStatement.setBigDecimal(2, deposito.getMonto());
            pStatement.setString(3, deposito.getFecha());
            return pStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
