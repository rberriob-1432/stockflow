
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class EstadoUsuarioInvalidoException extends DomainException {

    private static final String MESSAGE =
            "El estado del usuario proporcionado no es válido.";

    private EstadoUsuarioInvalidoException(final String message) {
        super(message);
    }

    public static EstadoUsuarioInvalidoException becauseValueIsInvalid() {
        return new EstadoUsuarioInvalidoException(MESSAGE);
    }
}
