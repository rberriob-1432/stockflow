package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class CedulaInvalidaException extends DomainException {

    private static final String MESSAGE =
            "La cédula proporcionada no tiene un formato válido.";

    private CedulaInvalidaException(final String message) {
        super(message);
    }

    public static CedulaInvalidaException becauseValueIsInvalid() {
        return new CedulaInvalidaException(MESSAGE);
    }
}