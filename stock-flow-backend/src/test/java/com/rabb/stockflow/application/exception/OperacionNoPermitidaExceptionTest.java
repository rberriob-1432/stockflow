package com.rabb.stockflow.application.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class OperacionNoPermitidaExceptionTest {

    @Test
    void shouldCreateExceptionWhenOperationIsNotAllowed() {
        // Arrange
        final String operation = "ELIMINAR_USUARIO";

        // Act
        final OperacionNoPermitidaException exception =
                OperacionNoPermitidaException.becauseOperationIsNotAllowed(operation);

        // Assert
        assertNotNull(exception);
        assertEquals(
                "La operación no está permitida: ELIMINAR_USUARIO",
                exception.getMessage()
        );
    }
}