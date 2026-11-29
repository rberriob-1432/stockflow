package com.rabb.stockflow.domain.enums.usuario;

import com.rabb.stockflow.domain.exception.usuario.EstadoUsuarioInvalidoException;

public enum EstadoUsuario {

    PENDIENTE,
    ACTIVO,
    INACTIVO,
    BLOQUEADO;

    public static EstadoUsuario fromString(final String value) {
        if (value == null) {
            throw EstadoUsuarioInvalidoException.becauseValueIsInvalid();
        }

        for (final EstadoUsuario estado : values()) {
            if (estado.name().equalsIgnoreCase(value.trim())) {
                return estado;
            }
        }

        throw EstadoUsuarioInvalidoException.becauseValueIsInvalid();
    }
}