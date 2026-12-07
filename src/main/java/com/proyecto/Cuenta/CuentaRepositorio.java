package com.proyecto.Cuenta;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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

    public List<Movimientos> movimientos(int idCuenta){
        List<Movimientos> movimientos = new ArrayList<Movimientos>();
        String query = "SELECT D.Fecha_deposito AS Fecha, \n" + //
                        "    D.Monto AS Monto, \n" + //
                        "    C.Numero_cuenta AS Destinatario, \n" + //
                        "\t'DEPOSITO' AS Tipo\n" + //
                        "FROM DEPOSITOS D \n" + //
                        "INNER JOIN CUENTAS C\n" + //
                        "ON D.ID_CUENTA=C.ID_CUENTA \n" + //
                        "WHERE D.ID_CUENTA=?;\n" + //
                        "\n" + //
                        "UNION ALL \n" + //
                        "\n" + //
                        "SELECT T.Fecha_Transferencia,\n" + //
                        "\tT.Monto,\n" + //
                        "\tC.Numero_cuenta,\n" + //
                        "\t'TRANSFERENCIA'\n" + //
                        "FROM TRANSFERENCIAS T\n" + //
                        "INNER JOIN CUENTAS C\n" + //
                        "ON T.ID_CUENTA_DESTINO=C.ID_CUENTA\n" + //
                        "WHERE T.ID_CUENTA_ORIGEN=?";
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setInt(1, idCuenta);
            pStatement.setInt(2, idCuenta);
            ResultSet rSet = pStatement.executeQuery();
            while (rSet.next()) {
                Movimientos movimiento = new Movimientos(rSet.getString("Fecha"), rSet.getString("Tipo"), rSet.getBigDecimal("Monto"), rSet.getString("Destinatario"));
                movimientos.add(movimiento);
            }
            return movimientos;
        } catch (SQLException e) {
            e.printStackTrace();
            return movimientos;
        }
    }

}
