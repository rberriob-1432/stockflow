
package com.rabb.stockflow.domain.model;

import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.valueobject.usuario.*;
import lombok.Value;

import java.time.Instant;
import java.util.UUID;

@Value
public class UsuarioModel {

    UUID id;
    Cedula cedula;
    NombreCompleto nombreCompleto;
    Email email;
    Contrasena contrasena;
    Telefono telefono;
    RolUsuario rol;
    EstadoUsuario estado;
    Instant createdAt;
    Instant updatedAt;

    public static UsuarioModel create(
            final UUID id,
            final Cedula cedula,
            final NombreCompleto nombreCompleto,
            final Email email,
            final Contrasena contrasena,
            final Telefono telefono,
            final RolUsuario rol,
            final EstadoUsuario estado,
            final Instant createdAt,
            final Instant updatedAt
    ) {
        return new UsuarioModel(
                id,
                cedula,
                nombreCompleto,
                email,
                contrasena,
                telefono,
                rol,
                estado,
                createdAt,
                updatedAt
        );
    }
}
