package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class UsuarioNoEncontradoException extends DomainException {

    private static final String MESSAGE =
            "El usuario solicitado no existe.";

    private UsuarioNoEncontradoException(final String message) {
        super(message);
    }

    public static UsuarioNoEncontradoException becauseUsuarioDoesNotExist() {
        return new UsuarioNoEncontradoException(MESSAGE);
    }
}
