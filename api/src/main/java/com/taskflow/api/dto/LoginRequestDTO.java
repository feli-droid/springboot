package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Credenciales para iniciar sesión")
public record LoginRequestDTO(

        @NotBlank(message = "El usuario es obligatorio")
        @Schema(description = "Nombre de usuario", example = "juanp")
        String username,

        @NotBlank(message = "La contraseña es obligatoria")
        @Schema(description = "Contraseña del usuario", example = "secreta123")
        String password
) {}