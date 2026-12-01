package com.proyecto.Cliente;

import com.proyecto.RegistrarUsuarios.Registro;

public class RepositorioCliente implements IRepositorioCliente {

    Registro registro;

    public RepositorioCliente(Registro registro){
        this.registro = registro;
    }

    public void crear(Cliente nuevoCliente) {
        registro.registrarCliente(nuevoCliente);
    }

    public void actualizar() {

    }

    public void eleminar() {

    }

    public String[] movimientos() {
        String[] movimientos = {};
        return movimientos;
    }
}
