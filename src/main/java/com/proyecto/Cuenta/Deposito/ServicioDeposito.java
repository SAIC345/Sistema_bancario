package com.proyecto.Cuenta.Deposito;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;

import com.proyecto.BaseDatos.BaseDatosConexion;
import com.proyecto.Cuenta.Cuenta;
import com.proyecto.Cuenta.ICuentaRepositorio;

public class ServicioDeposito {
    private final IDepositoRepositorio depositoRepositorio;
    private final ICuentaRepositorio cuentaRepositorio;

    public ServicioDeposito(IDepositoRepositorio depositoRepositorio, ICuentaRepositorio cuentaRepositorio) {
        this.depositoRepositorio = depositoRepositorio;
        this.cuentaRepositorio = cuentaRepositorio;
    }

    public void crearDeposito(Cuenta cuenta, Deposito deposito){
        BigDecimal saldoActual = cuenta.obtenerSaldo();
        BigDecimal monto = deposito.getMonto();
        if(!cuentaRepositorio.consultarCuenta(cuenta.getIdCuenta())){
            throw new RuntimeException("La cuenta no existe");
        }
        if(deposito.getMonto().compareTo(BigDecimal.ZERO) <= 0){
            return;
        }
        BigDecimal nuevoSaldo = saldoActual.add(monto);

        try (Connection conexion = BaseDatosConexion.conexion()) {
            conexion.setAutoCommit(false);
            try{
                boolean saldoActualizado = cuentaRepositorio.actualizarSaldo(cuenta.getIdCuenta(), nuevoSaldo, conexion);
                if(!saldoActualizado){
                    throw new SQLException("No se pudo actualizar el saldo");
                }
                boolean registrarDeposito = depositoRepositorio.crearDeposito(cuenta, deposito, conexion);
                if(!registrarDeposito){
                    throw new SQLException("NO se pudo realizar el registro del deposito");
                }
                conexion.commit();
            }catch(SQLException e){
                conexion.rollback();
                throw e;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

}
