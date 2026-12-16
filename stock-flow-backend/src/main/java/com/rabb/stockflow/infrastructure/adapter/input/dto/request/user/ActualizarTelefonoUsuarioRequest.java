package com.rabb.stockflow.infrastructure.adapter.input.dto.request.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ActualizarTelefonoUsuarioRequest(

        @NotBlank(message = "El teléfono es obligatorio")
        @Pattern(regexp = "^\\+?[0-9]{7,15}$", message = "El teléfono no es válido")
        String nuevoTelefono
) {
}
