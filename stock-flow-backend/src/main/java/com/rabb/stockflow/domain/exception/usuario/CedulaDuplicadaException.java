
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class CedulaDuplicadaException extends DomainException {

    private static final String MESSAGE =
            "La cédula ya se encuentra registrada.";

    private CedulaDuplicadaException(final String message) {
        super(message);
    }

    public static CedulaDuplicadaException becauseCedulaAlreadyExists() {
        return new CedulaDuplicadaException(MESSAGE);
    }
}
