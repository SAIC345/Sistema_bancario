package com.proyecto.RegistrarUsuarios;

import java.util.List;

import com.proyecto.Usuario.Usuario;

public interface IRepositorioRegistro {
    boolean insertarUsuario(Usuario nuevUsuario);
    List<String> leerUsuarios();
}
