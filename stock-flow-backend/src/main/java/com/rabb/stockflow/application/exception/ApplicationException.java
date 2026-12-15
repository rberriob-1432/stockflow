
package com.rabb.stockflow.application.exception;

public abstract class ApplicationException extends RuntimeException {

    protected ApplicationException(final String message) {
        super(message);
    }

    protected ApplicationException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
