package com.ejemplo.registro_de_usuario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<com.ejemplo.registro_de_usuario.reposito.Usuario> findByEmail(String email);
    boolean existsByEmail(String email);

    boolean notifyAll(Object email);
}

