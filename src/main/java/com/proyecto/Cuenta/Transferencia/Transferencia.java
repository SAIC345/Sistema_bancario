package com.proyecto.Cuenta.Transferencia;

import java.math.BigDecimal;

public class Transferencia {
    private int idTranferencia;
    private int idCuentaOrigen;
    private int idCuentaDestino;
    private BigDecimal monto;
    private String fecha;

    public Transferencia(int idTranferencia, int idCuentaOrigen, int idCuentaDestino, BigDecimal monto, String fecha) {
        this.idTranferencia = idTranferencia;
        this.idCuentaOrigen = idCuentaOrigen;
        this.idCuentaDestino = idCuentaDestino;
        this.monto = monto;
        this.fecha = fecha;
    }

    public int getIdTranferencia() {
        return idTranferencia;
    }

    public int getIdCuentaOrigen() {
        return idCuentaOrigen;
    }

    public int getIdCuentaDestino() {
        return idCuentaDestino;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public String getFecha() {
        return fecha;
    }

}
