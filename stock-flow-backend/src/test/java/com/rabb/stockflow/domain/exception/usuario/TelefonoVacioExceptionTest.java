
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TelefonoVacioExceptionTest {

    @Test
    void shouldCreateExceptionWhenPhoneIsEmpty() {
        final var exception =
                TelefonoVacioException.becausePhoneIsEmpty();

        assertNotNull(exception);
        assertEquals(
                "El teléfono no puede estar vacío cuando se proporciona.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                TelefonoVacioException.becausePhoneIsEmpty();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(TelefonoVacioException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
