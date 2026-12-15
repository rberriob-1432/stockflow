package com.rabb.stockflow.application.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class RecursoNoDisponibleExceptionTest {

    @Test
    void shouldCreateExceptionWhenResourceIsUnavailable() {
        // Arrange
        final String resource = "Servicio de correo";
        final Throwable cause = new RuntimeException("Connection timeout");

        // Act
        final RecursoNoDisponibleException exception =
                RecursoNoDisponibleException.becauseResourceIsUnavailable(
                        resource,
                        cause
                );

        // Assert
        assertNotNull(exception);
        assertEquals(
                "El recurso no está disponible: Servicio de correo",
                exception.getMessage()
        );
        assertSame(cause, exception.getCause());
    }
}