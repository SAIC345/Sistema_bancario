package com.proyecto.Cliente;

public interface IRepositorioCliente {
    public void crear(Cliente nuevoCliente);
    public void actualizar();
    public void eleminar();
    public String[] movimientos();
} 
