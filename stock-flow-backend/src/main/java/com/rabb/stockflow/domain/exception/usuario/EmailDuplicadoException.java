package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class EmailDuplicadoException extends DomainException {

    private static final String MESSAGE =
            "El correo electrónico ya se encuentra registrado.";

    private EmailDuplicadoException(final String message) {
        super(message);
    }

    public static EmailDuplicadoException becauseEmailAlreadyExists() {
        return new EmailDuplicadoException(MESSAGE);
    }
}
