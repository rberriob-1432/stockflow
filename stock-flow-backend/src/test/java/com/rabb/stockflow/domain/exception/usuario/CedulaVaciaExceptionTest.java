
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CedulaVaciaExceptionTest {

    @Test
    void shouldCreateExceptionWhenCedulaIsEmpty() {
        final var exception =
                CedulaVaciaException.becauseCedulaIsEmpty();

        assertNotNull(exception);
        assertEquals(
                "La cédula no puede ser nula o estar vacía.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                CedulaVaciaException.becauseCedulaIsEmpty();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(CedulaVaciaException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
