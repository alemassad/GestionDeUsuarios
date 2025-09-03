package com.primeraApi.primeraApi.dao;

import java.util.List;

import com.primeraApi.primeraApi.models.Usuario;

public interface UsuarioDao {
    List<Usuario> getAllUsuarios();

    void deleteUsuario(Long id);

    void registrar(Usuario usuario);

    Usuario obtenerUsuarioPorCredenciales(Usuario usuario);
}
