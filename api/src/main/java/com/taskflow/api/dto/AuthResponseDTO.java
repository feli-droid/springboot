package com.taskflow.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Respuesta de autenticación con el token JWT")
public record AuthResponseDTO(

        @Schema(description = "Token JWT para enviar en la cabecera Authorization",
                example = "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJqdWFucCJ9.abc123")
        String token,

        @Schema(description = "Tipo de token", example = "Bearer")
        String type,

        @Schema(description = "Usuario autenticado", example = "juanp")
        String username,

        @Schema(description = "Correo del usuario", example = "juan@taskflow.com")   // ← NUEVO
        String email,

        @Schema(description = "Rol del usuario", example = "USER")
        String role
) {}