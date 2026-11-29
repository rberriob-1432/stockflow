
package com.rabb.stockflow.application.exception;

public final class SolicitudInvalidaException extends ApplicationException {

    private SolicitudInvalidaException(final String message) {
        super(message);
    }

    public static SolicitudInvalidaException becauseRequestIsInvalid(
            final String reason) {

        return new SolicitudInvalidaException(
                "La solicitud no es válida: " + reason
        );
    }
}
