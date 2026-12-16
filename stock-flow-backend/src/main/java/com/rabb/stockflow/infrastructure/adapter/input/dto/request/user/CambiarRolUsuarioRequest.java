package com.rabb.stockflow.infrastructure.adapter.input.dto.request.user;
import jakarta.validation.constraints.NotBlank;

public record CambiarRolUsuarioRequest(

        @NotBlank(message = "El rol es obligatorio")
        String nuevoRol
) {
}
