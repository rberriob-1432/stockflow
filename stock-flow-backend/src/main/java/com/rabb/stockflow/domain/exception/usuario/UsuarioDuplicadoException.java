package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class UsuarioDuplicadoException extends DomainException {

    private static final String MESSAGE =
            "El usuario ya se encuentra registrado.";

    private UsuarioDuplicadoException(final String message) {
        super(message);
    }

    public static UsuarioDuplicadoException becauseUserAlreadyExists() {
        return new UsuarioDuplicadoException(MESSAGE);
    }
}