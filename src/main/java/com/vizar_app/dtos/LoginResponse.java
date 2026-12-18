package com.vizar_app.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private Long id;
    private String username;
    private String nombreCompleto;
    private String rol;
    private String mensaje;
}
