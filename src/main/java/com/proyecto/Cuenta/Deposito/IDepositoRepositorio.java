package com.proyecto.Cuenta.Deposito;

import java.sql.Connection;

import com.proyecto.Cuenta.Cuenta;

public interface IDepositoRepositorio {
    public boolean crearDeposito(Cuenta cuenta, Deposito deposito, Connection conexion);
}