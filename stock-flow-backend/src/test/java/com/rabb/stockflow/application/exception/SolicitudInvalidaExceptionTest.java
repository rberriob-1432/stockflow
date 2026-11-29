package com.rabb.stockflow.application.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class SolicitudInvalidaExceptionTest {

    @Test
    void shouldCreateExceptionWhenRequestIsInvalid() {
        // Arrange
        final String reason = "El identificador del usuario es obligatorio";

        // Act
        final SolicitudInvalidaException exception =
                SolicitudInvalidaException.becauseRequestIsInvalid(reason);

        // Assert
        assertNotNull(exception);
        assertEquals(
                "La solicitud no es válida: El identificador del usuario es obligatorio",
                exception.getMessage()
        );
    }
}