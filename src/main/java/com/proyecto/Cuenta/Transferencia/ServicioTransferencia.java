package com.proyecto.Cuenta.Transferencia;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;

import com.proyecto.BaseDatos.BaseDatosConexion;
import com.proyecto.Cuenta.ICuentaRepositorio;

public class ServicioTransferencia {
    private final ITransferenciaREpositorio transferenciaRepositorio;
    private final ICuentaRepositorio cuentaRepositorio;

    public ServicioTransferencia(ITransferenciaREpositorio transferenciaREpositorio, ICuentaRepositorio cuentaRepositorio){
        this.transferenciaRepositorio = transferenciaREpositorio;
        this.cuentaRepositorio = cuentaRepositorio;
    }

    public void crearTransferencia(Transferencia transferencia){
        BigDecimal saldoActualCuentaOrigen = cuentaRepositorio.consultarSaldo(transferencia.getIdCuentaOrigen());
        BigDecimal saldoActualCuentaDestino = cuentaRepositorio.consultarSaldo(transferencia.getIdCuentaDestino());
        BigDecimal monto = transferencia.getMonto();
        BigDecimal nuevoSaldoCuentaOrigen;
        BigDecimal nuevoSaldoCuentaDestino;
        if(!cuentaRepositorio.consultarCuenta(transferencia.getIdCuentaDestino())){
            throw new RuntimeException("La cuenta no existe");
        }
        if(monto.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Monto incorrecto");
        }
        if(saldoActualCuentaOrigen.compareTo(monto) < 0){
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        nuevoSaldoCuentaOrigen = saldoActualCuentaOrigen.subtract(monto);
        nuevoSaldoCuentaDestino = saldoActualCuentaDestino.add(monto);
        try (Connection conexion = BaseDatosConexion.conexion()) {
            conexion.setAutoCommit(false);
            try {
                boolean actualizarSaldoCuentaOrigen = cuentaRepositorio.actualizarSaldo(transferencia.getIdCuentaOrigen(), nuevoSaldoCuentaOrigen, conexion);
                if(!actualizarSaldoCuentaOrigen){
                    throw new SQLException("No se pudo actualizar el saldo de la cuenta remitente");
                }
                boolean actualizarSaldoCuentaDestino = cuentaRepositorio.actualizarSaldo(transferencia.getIdCuentaDestino(), nuevoSaldoCuentaDestino, conexion);
                if(!actualizarSaldoCuentaDestino){
                    throw new SQLException("No se pudo actualizar el saldo de la cuenta destinataria");
                }
                boolean tranferenciaExitosa = transferenciaRepositorio.crearTransferencia(transferencia);
                if(!tranferenciaExitosa){
                    throw new SQLException("No se pudo regitrar la transferencia");
                }
                conexion.commit();
            } catch (SQLException e) {
                conexion.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
