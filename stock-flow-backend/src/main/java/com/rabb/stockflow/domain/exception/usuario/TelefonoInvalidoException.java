package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class TelefonoInvalidoException extends DomainException {

    private static final String MESSAGE =
            "El número de teléfono proporcionado no tiene un formato válido.";

    private TelefonoInvalidoException(final String message) {
        super(message);
    }

    public static TelefonoInvalidoException becausePhoneIsInvalid() {
        return new TelefonoInvalidoException(MESSAGE);
    }
}