package com.proyecto.RegistrarUsuarios;

import java.util.ArrayList;
import java.util.List;

import com.proyecto.Usuario.Usuario;

public class Registro {
    private final IRepositorioRegistro repositorioRegistro;
    private List<String> usuarios = new ArrayList<String>();

    Registro(IRepositorioRegistro repositorioRegistro) {
        this.repositorioRegistro = repositorioRegistro;
    }

    public void registrarCliente(Usuario nuevoUsuario) {
        usuarios = repositorioRegistro.leerUsuarios();
        for (String usuario : usuarios) {
            for (int i = 0; i < usuarios.size(); i++) {
                if (usuario != usuarios.get(i)) {
                    repositorioRegistro.insertarUsuario(nuevoUsuario);
                    return;
                }
            }
        }
    }
}
