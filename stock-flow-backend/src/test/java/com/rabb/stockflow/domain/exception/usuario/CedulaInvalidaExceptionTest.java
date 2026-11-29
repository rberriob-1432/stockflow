
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CedulaInvalidaExceptionTest {

    @Test
    void shouldCreateExceptionWhenCedulaIsInvalid() {
        final var exception =
                CedulaInvalidaException.becauseValueIsInvalid();

        assertNotNull(exception);
        assertEquals(
                "La cédula proporcionada no tiene un formato válido.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                CedulaInvalidaException.becauseValueIsInvalid();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(CedulaInvalidaException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
