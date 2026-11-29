package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;

public final class UltimoAdministradorException extends DomainException {

    private static final String MESSAGE =
            "No se puede desactivar o eliminar al último administrador activo.";

    private UltimoAdministradorException(final String message) {
        super(message);
    }

    public static UltimoAdministradorException becauseIsLastActiveAdministrator() {
        return new UltimoAdministradorException(MESSAGE);
    }
}
