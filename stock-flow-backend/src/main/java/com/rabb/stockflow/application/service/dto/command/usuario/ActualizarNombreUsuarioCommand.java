package com.rabb.stockflow.application.service.dto.command.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record ActualizarNombreUsuarioCommand(

        @NotNull(message = "user id must not be null")
        UUID usuarioId,

        @NotBlank(message = "full name must not be blank")
        @Size(min = 3, max = 100, message = "full name must have between 3 and 100 characters")
        String nombreCompleto
) {
}