package com.rabb.stockflow.application.service.dto.command.usuario;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record BloquearUsuarioCommand(

        @NotNull(message = "user id must not be null")
        UUID usuarioId
) {
}