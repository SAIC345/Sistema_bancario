package com.proyecto.Cuenta;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

public class Cuenta {

    private int numeroCuenta;
    private BigDecimal saldo = BigDecimal.ZERO;

    Cuenta(int numeroCuenta){
        this.numeroCuenta = generarNumeroCuenta();
    }
    
    public BigDecimal obtenerSaldo() {
        return saldo;
    }
    public int obtenerNumeroCuenta() {
        return numeroCuenta;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    private static int generarNumeroCuenta(){
        int number = ThreadLocalRandom.current().nextInt(10);
        int numberAccount = 0;
        for (int i = 0; i < 11; i++) {
            numberAccount += number;
            number = ThreadLocalRandom.current().nextInt(10);
        }
        return numberAccount;
    }
}
