package com.rabb.stockflow.application.service.dto.command.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistrarUsuarioCommand(

        @NotBlank(message = "cedula must not be blank")
        @Size(min = 5, max = 20, message = "cedula must have between 5 and 20 characters")
        String cedula,

        @NotBlank(message = "full name must not be blank")
        @Size(min = 3, max = 100, message = "full name must have between 3 and 100 characters")
        String nombreCompleto,

        @NotBlank(message = "email must not be blank")
        @Email(message = "email must be a valid email address")
        @Size(max = 254, message = "email must not exceed 254 characters")
        String email,

        @NotBlank(message = "password must not be blank")
        @Size(min = 8, max = 72, message = "password must have between 8 and 72 characters")
        String contrasena,

        @NotBlank(message = "phone must not be blank")
        String telefono,

        @NotBlank(message = "role must not be blank")
        String rol
) {
}