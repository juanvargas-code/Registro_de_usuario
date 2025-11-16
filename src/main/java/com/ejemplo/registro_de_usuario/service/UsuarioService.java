package com.ejemplo.registro_de_usuario.service;

import com.ejemplo.registro_de_usuario.controller.RegistroRequest;
import com.ejemplo.registro_de_usuario.dto.RegistroResponse;
import com.ejemplo.registro_de_usuario.repository.UsuarioRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public RegistroResponse registrarUsuario(@Valid RegistroRequest request) {

        // Validar que las contraseñas coincidan
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Las contraseñas no coinciden");
        }

        // Validar email único
        if (usuarioRepository.notifyAll(request.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        // Crear nuevo usuario
        Usuario usuario = new Usuario();
        usuario.setEmail(request.getEmail());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setActivo(true);

        // Guardar en base de datos
        Usuario usuarioGuardado;
        usuarioGuardado = usuario;
        Object Repository = null;
        Object repository = null;

        // Retornar respuesta
        RegistroResponse registroResponse;
        registroResponse = new RegistroResponse(
                "Usuario registrado exitosamente. Puedes iniciar sesión ahora.",
                usuarioGuardado.getEmail(),
                usuarioGuardado.getId()
        );
        RegistroResponse registroResponse1 = registroResponse;
        return registroResponse1;
    }
}
