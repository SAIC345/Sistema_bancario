package com.proyecto.Admin;

import java.math.BigDecimal;
import java.util.List;

import com.proyecto.Cliente.Cliente;
import com.proyecto.Cuenta.Cuenta;

public class ServicioAdmin {
    private final IRepositorioAdmin repositorioAdmin;

    public ServicioAdmin(IRepositorioAdmin repositorioAdmin) {
        this.repositorioAdmin = repositorioAdmin;
    }

    public void crear(Admin admin){
        repositorioAdmin.crear(admin);
    }

    public List<Cliente> verClientes(){
        return repositorioAdmin.verClientes();
    }

    public Cliente verCliente(int id){
        return repositorioAdmin.verCliente(id);
    }

    public boolean eliminarCliente(int id){
        Cuenta cuenta = verCliente(id).obtenerDetallesCuenta();
        if(cuenta.obtenerSaldo() != BigDecimal.ZERO){
            //Alert: no se puede eliminar esta cuenta
            return false;
        }
        return repositorioAdmin.eliminarCliente(id);
    }

}
