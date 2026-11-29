
package com.rabb.stockflow.application.service.dto.response.usuario;

import java.time.Instant;
import java.util.UUID;

public record UsuarioResponse(
        UUID id,
        String cedula,
        String nombreCompleto,
        String email,
        String telefono,
        String rol,
        String estado,
        Instant createdAt,
        Instant updatedAt
) {
}
