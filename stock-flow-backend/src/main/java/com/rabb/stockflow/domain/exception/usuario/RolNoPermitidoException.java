
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class RolNoPermitidoException extends DomainException {

    private static final String MESSAGE =
            "El rol proporcionado no está permitido.";

    private RolNoPermitidoException(final String message) {
        super(message);
    }

    public static RolNoPermitidoException becauseRoleIsNotAllowed() {
        return new RolNoPermitidoException(MESSAGE);
    }
}
