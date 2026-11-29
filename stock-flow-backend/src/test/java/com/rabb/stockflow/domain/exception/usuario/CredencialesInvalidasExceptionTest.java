
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CredencialesInvalidasExceptionTest {

    @Test
    void shouldCreateExceptionWhenCredentialsAreInvalid() {
        final var exception =
                CredencialesInvalidasException.becauseCredentialsAreInvalid();

        assertNotNull(exception);
        assertEquals(
                "Las credenciales proporcionadas son incorrectas.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                CredencialesInvalidasException.becauseCredentialsAreInvalid();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(CredencialesInvalidasException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
