package com.proyecto.Admin;

import java.util.List;

import com.proyecto.Cliente.Cliente;

public interface IRepositorioAdmin {

    public boolean crear(Admin admin);
    public List<Cliente> verClientes();
    public Cliente verCliente(int id);
    public boolean eliminarCliente(int id);
    
}