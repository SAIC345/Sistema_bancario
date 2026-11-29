package com.proyecto.Cuenta;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

public class Cuenta {

    int numeroCuenta;
    BigDecimal saldo = BigDecimal.ZERO;

    Cuenta(int numeroCuenta){
        this.numeroCuenta = numeroCuenta;
    }
    
    public BigDecimal obtenerSaldo() {
        return saldo;
    }
    public int obtenerNumeroCuenta() {
        return numeroCuenta;
    }

    private int generarNumeroCuenta(){
        int number = ThreadLocalRandom.current().nextInt(10);
        int numberAccount = 0;
        for (int i = 0; i < 11; i++) {
            numberAccount += number;
            number = ThreadLocalRandom.current().nextInt(10);
        }
        return numberAccount;
    }
}
