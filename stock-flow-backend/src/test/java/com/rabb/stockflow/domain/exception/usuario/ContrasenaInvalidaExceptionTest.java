
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContrasenaInvalidaExceptionTest {

    @Test
    void shouldCreateExceptionWhenPasswordIsInvalid() {
        final var exception =
                ContrasenaInvalidaException.becausePasswordIsInvalid();

        assertNotNull(exception);
        assertEquals(
                "La contraseña no cumple los requisitos de seguridad.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                ContrasenaInvalidaException.becausePasswordIsInvalid();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(ContrasenaInvalidaException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
