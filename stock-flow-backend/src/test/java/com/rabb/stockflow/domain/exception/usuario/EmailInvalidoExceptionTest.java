
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailInvalidoExceptionTest {

    @Test
    void shouldCreateExceptionWhenEmailIsInvalid() {
        final var exception =
                EmailInvalidoException.becauseEmailIsInvalid();

        assertNotNull(exception);
        assertEquals(
                "El correo electrónico no tiene un formato válido.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                EmailInvalidoException.becauseEmailIsInvalid();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(EmailInvalidoException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
