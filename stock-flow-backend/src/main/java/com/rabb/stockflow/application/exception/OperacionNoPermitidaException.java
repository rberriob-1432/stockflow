
package com.rabb.stockflow.application.exception;

public final class OperacionNoPermitidaException extends ApplicationException {

    private OperacionNoPermitidaException(final String message) {
        super(message);
    }

    public static OperacionNoPermitidaException becauseOperationIsNotAllowed(
            final String operation) {

        return new OperacionNoPermitidaException(
                "La operación no está permitida: " + operation
        );
    }
}
