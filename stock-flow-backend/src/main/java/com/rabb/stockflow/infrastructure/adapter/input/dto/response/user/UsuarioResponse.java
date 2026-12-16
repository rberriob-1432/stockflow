package com.rabb.stockflow.infrastructure.adapter.input.dto.response.user;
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
