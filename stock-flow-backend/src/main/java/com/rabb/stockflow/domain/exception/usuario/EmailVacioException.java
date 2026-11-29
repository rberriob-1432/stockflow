package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class EmailVacioException extends DomainException {

    private static final String MESSAGE =
            "El correo electrónico no puede ser nulo o estar vacío.";

    private EmailVacioException(final String message) {
        super(message);
    }

    public static EmailVacioException becauseEmailIsEmpty() {
        return new EmailVacioException(MESSAGE);
    }
}