package com.rabb.stockflow.application.service.dto.command.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ActualizarTelefonoUsuarioCommand(

        @NotNull(message = "user id must not be null")
        UUID usuarioId,

        @NotBlank(message = "phone must not be blank")
        String nuevoTelefono
) {
}