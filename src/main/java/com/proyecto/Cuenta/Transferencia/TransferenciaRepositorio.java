package com.proyecto.Cuenta.Transferencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.proyecto.BaseDatos.BaseDatosConexion;

public class TransferenciaRepositorio implements ITransferenciaREpositorio{
    
    public boolean crearTransferencia(Transferencia transferencia){
        String query = "INSERT INTO TRANSFERENCIAS(ID_CUENTA_ORIGEN, ID_CUENTA_DESTINO, Monto, Fecha_Transferencia) VALUES(?,?,?,?)";
        try (Connection conexion = BaseDatosConexion.conexion()) {
            PreparedStatement pStatement = conexion.prepareStatement(query);
            pStatement.setInt(1, transferencia.getIdCuentaOrigen());
            pStatement.setInt(2, transferencia.getIdCuentaDestino());
            pStatement.setBigDecimal(3, transferencia.getMonto());
            pStatement.setString(4, transferencia.getFecha());
            return pStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
