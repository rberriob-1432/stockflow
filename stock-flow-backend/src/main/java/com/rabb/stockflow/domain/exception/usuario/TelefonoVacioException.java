
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class TelefonoVacioException extends DomainException {

    private static final String MESSAGE =
            "El teléfono no puede estar vacío cuando se proporciona.";

    private TelefonoVacioException(final String message) {
        super(message);
    }

    public static TelefonoVacioException becausePhoneIsEmpty() {
        return new TelefonoVacioException(MESSAGE);
    }
}
