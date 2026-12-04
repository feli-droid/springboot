package com.taskflow.api.dto;

import com.taskflow.api.model.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para registrar un nuevo usuario")
public record RegisterRequestDTO(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        @Schema(description = "Nombre completo del usuario", example = "Juan Pérez")
        String name,

        @NotBlank(message = "El usuario es obligatorio")
        @Size(min = 3, max = 50, message = "El usuario debe tener entre 3 y 50 caracteres")
        @Schema(description = "Nombre de usuario para iniciar sesión", example = "juanp")
        String username,

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "El correo no tiene un formato válido")
        @Size(max = 100, message = "El correo no puede superar los 100 caracteres")
        @Schema(description = "Correo electrónico del usuario", example = "juan@taskflow.com")
        String email,

        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
        @Schema(description = "Contraseña", example = "secreta123")
        String password,

        @NotNull(message = "El rol es obligatorio (USER, ADMIN o DEV)")
        @Schema(description = "Rol del usuario", example = "USER", allowableValues = {"USER", "ADMIN", "DEV"})
        Role role
) {}