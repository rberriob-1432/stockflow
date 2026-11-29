
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstadoUsuarioInvalidoExceptionTest {

    @Test
    void shouldCreateExceptionWhenUserStateIsInvalid() {
        final var exception =
                EstadoUsuarioInvalidoException.becauseValueIsInvalid();

        assertNotNull(exception);
        assertEquals(
                "El estado del usuario proporcionado no es válido.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                EstadoUsuarioInvalidoException.becauseValueIsInvalid();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(EstadoUsuarioInvalidoException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
