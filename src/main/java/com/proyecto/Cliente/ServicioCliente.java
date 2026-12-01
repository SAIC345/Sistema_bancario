package com.proyecto.Cliente;

public class ServicioCliente {
    private final Cliente cliente;
    private final IRepositorioCliente repositorioCliente;

    public ServicioCliente(Cliente cliente, IRepositorioCliente repositorioCliente){
        this.cliente = cliente;
        this.repositorioCliente = repositorioCliente;
    }

    public void registrarCliente(){
        repositorioCliente.crear(cliente);
    }

    public String[] obtenerMovimientos(){
        String[] movimientos= {};
        return movimientos;
    }
    public void eliminarCuenta(){
        
    }
}
