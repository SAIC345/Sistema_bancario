package com.proyecto.Cuenta;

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

}
