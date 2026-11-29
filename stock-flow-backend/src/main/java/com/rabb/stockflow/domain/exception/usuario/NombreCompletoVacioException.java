package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class NombreCompletoVacioException extends DomainException {

    private static final String MESSAGE =
            "El nombre completo no puede ser nulo o estar vacío.";

    private NombreCompletoVacioException(final String message) {
        super(message);
    }

    public static NombreCompletoVacioException becauseNameIsEmpty() {
        return new NombreCompletoVacioException(MESSAGE);
    }
}