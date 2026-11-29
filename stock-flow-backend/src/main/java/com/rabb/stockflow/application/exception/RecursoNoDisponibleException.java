
package com.rabb.stockflow.application.exception;

public final class RecursoNoDisponibleException extends ApplicationException {

    private RecursoNoDisponibleException(
            final String message,
            final Throwable cause) {

        super(message, cause);
    }

    public static RecursoNoDisponibleException becauseResourceIsUnavailable(
            final String resource,
            final Throwable cause) {

        return new RecursoNoDisponibleException(
                "El recurso no está disponible: " + resource,
                cause
        );
    }
}
