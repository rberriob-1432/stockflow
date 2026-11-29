
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class ContrasenaInvalidaException extends DomainException {

    private static final String MESSAGE =
            "La contraseña no cumple los requisitos de seguridad.";

    private ContrasenaInvalidaException(final String message) {
        super(message);
    }

    public static ContrasenaInvalidaException becausePasswordIsInvalid() {
        return new ContrasenaInvalidaException(MESSAGE);
    }
}
