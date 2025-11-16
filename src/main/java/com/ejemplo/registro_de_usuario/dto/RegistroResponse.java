package com.ejemplo.registro_de_usuario.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegistroResponse {
    private String mensaje;
    private String email;
    private Long userId;
}
