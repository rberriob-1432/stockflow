package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class UsuarioInactivoException extends DomainException {

    private static final String MESSAGE =
            "El usuario se encuentra inactivo y no puede realizar esta operación.";

    private UsuarioInactivoException(final String message) {
        super(message);
    }

    public static UsuarioInactivoException becauseUsuarioIsInactive() {
        return new UsuarioInactivoException(MESSAGE);
    }
}
