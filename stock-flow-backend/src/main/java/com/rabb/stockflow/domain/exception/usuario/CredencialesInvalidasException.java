
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class CredencialesInvalidasException extends DomainException {

    private static final String MESSAGE =
            "Las credenciales proporcionadas son incorrectas.";

    private CredencialesInvalidasException(final String message) {
        super(message);
    }

    public static CredencialesInvalidasException becauseCredentialsAreInvalid() {
        return new CredencialesInvalidasException(MESSAGE);
    }
}
