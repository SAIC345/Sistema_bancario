package com.proyecto.Cuenta;

import java.math.BigDecimal;
import java.sql.Connection;

public interface ICuentaRepositorio {
    public boolean crearCuenta(Cuenta cuenta);
    public boolean existeNumeroCuenta(String numeroCuenta);
    public boolean actualizarSaldo(int idCuenta, BigDecimal nuevoSaldo, Connection conexion);
    public boolean consultarCuenta(int idCuenta);
    public BigDecimal consultarSaldo(int idCuenta);
}
