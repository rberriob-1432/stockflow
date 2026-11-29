
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class CedulaVaciaException extends DomainException {

    private static final String MESSAGE =
            "La cédula no puede ser nula o estar vacía.";

    private CedulaVaciaException(final String message) {
        super(message);
    }

    public static CedulaVaciaException becauseCedulaIsEmpty() {
        return new CedulaVaciaException(MESSAGE);
    }
}
