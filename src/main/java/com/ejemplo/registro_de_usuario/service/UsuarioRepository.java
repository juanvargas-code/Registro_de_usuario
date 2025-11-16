package com.ejemplo.registro_de_usuario.Repository;

import com.ejemplo.registro_de_usuario.service.Usuario;

public class UsuarioRepository {
    public UsuarioRepository() {
    }

    public static UsuarioRepository createUsuarioRepository() {
        return new UsuarioRepository();
    }

    public Usuario save(Usuario usuario) {
        return null;
    }

    public boolean notifyAll(Object email) {
        return false;
    }
}
