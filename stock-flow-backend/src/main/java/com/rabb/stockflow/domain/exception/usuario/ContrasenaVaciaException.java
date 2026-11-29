
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class ContrasenaVaciaException extends DomainException {

    private static final String MESSAGE =
            "La contraseña no puede ser nula o estar vacía.";

    private ContrasenaVaciaException(final String message) {
        super(message);
    }

    public static ContrasenaVaciaException becausePasswordIsEmpty() {
        return new ContrasenaVaciaException(MESSAGE);
    }
}
