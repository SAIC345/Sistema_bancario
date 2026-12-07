package com.proyecto.Cuenta;

import java.util.List;

public class ServicioCuenta {
    private final ICuentaRepositorio cuentaRepositorio;

    public ServicioCuenta(ICuentaRepositorio cuentaRepositorio) {
        this.cuentaRepositorio = cuentaRepositorio;
    }

    public boolean crearCuenta(Cuenta cuenta) {
        return cuentaRepositorio.crearCuenta(cuenta);
    }

    public void existeNumeroCuenta(Cuenta cuenta){
        String numeroCuenta = "";
        do{
            numeroCuenta = cuenta.generarNumeroCuenta();
        }while(cuentaRepositorio.existeNumeroCuenta(numeroCuenta));
        cuenta.setNumeroCuenta(numeroCuenta);
    }

    public List<Movimientos> movimientos(int idCuenta){
        return cuentaRepositorio.movimientos(idCuenta);
    }

}
