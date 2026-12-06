package com.proyecto.Cuenta.Deposito;

import java.math.BigDecimal;

public class Deposito {
    private BigDecimal monto;
    private String fecha;

    public Deposito(BigDecimal monto, String fecha){
        this.monto = monto;
        this.fecha = fecha;
    }

    public String getFecha() {
        return fecha;
    }

    public BigDecimal getMonto() {
        return monto;
    }

}
