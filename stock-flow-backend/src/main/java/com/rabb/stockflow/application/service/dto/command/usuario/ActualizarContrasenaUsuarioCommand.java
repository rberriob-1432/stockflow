package com.rabb.stockflow.application.service.dto.command.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record ActualizarContrasenaUsuarioCommand(

        @NotNull(message = "user id must not be null")
        UUID usuarioId,

        @NotBlank(message = "current password must not be blank")
        String contrasenaActual,

        @NotBlank(message = "new password must not be blank")
        @Size(min = 8, max = 72, message = "new password must have between 8 and 72 characters")
        String nuevaContrasena
) {
}