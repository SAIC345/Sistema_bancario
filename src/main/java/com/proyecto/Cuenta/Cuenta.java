package com.proyecto.Cuenta;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

record Movimientos(String fecha, String tipo, BigDecimal monto, String destinatario) {}

public class Cuenta {

    private int idCuenta;
    private int idUsuario;
    private String numeroCuenta;
    private BigDecimal saldo = BigDecimal.ZERO;
    private String estado;

    public Cuenta(int idCuenta, int idUsuario, String numeroCuenta, String estado){
        this.idCuenta = idCuenta;
        this.idUsuario = idUsuario;
        this.numeroCuenta = numeroCuenta;
        this.estado = estado;
    }

    public int getIdCuenta() {
        return idCuenta;
    }

    public int getIdUsuario() {
        return idUsuario;
    }
    
    public BigDecimal obtenerSaldo() {
        return saldo;
    }
    public String obtenerNumeroCuenta() {
        return numeroCuenta;
    }

    public String getEstado() {
        return estado;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String generarNumeroCuenta() {
        int number = ThreadLocalRandom.current().nextInt(10);
        String numberAccount = "";
        for (int i = 0; i < 17; i++) {
            numberAccount += number;
            number = ThreadLocalRandom.current().nextInt(10);
        }
        return numberAccount;
    }
}
