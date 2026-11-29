package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class EmailInvalidoException extends DomainException {

    private static final String MESSAGE =
            "El correo electrónico no tiene un formato válido.";

    private EmailInvalidoException(final String message) {
        super(message);
    }

    public static EmailInvalidoException becauseEmailIsInvalid() {
        return new EmailInvalidoException(MESSAGE);
    }
}
