package com.rabb.stockflow.application.service.dto.command.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record ActualizarEmailUsuarioCommand(

        @NotNull(message = "user id must not be null")
        UUID usuarioId,

        @NotBlank(message = "email must not be blank")
        @Email(message = "email must be a valid email address")
        @Size(max = 254, message = "email must not exceed 254 characters")
        String nuevoEmail
) {
}