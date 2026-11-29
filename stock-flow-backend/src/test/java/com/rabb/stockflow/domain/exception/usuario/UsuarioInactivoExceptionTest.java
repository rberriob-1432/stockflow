
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioInactivoExceptionTest {

    @Test
    void shouldCreateExceptionWhenUserIsInactive() {
        final var exception =
                UsuarioInactivoException.becauseUsuarioIsInactive();

        assertNotNull(exception);
        assertEquals(
                "El usuario se encuentra inactivo y no puede realizar esta operación.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                UsuarioInactivoException.becauseUsuarioIsInactive();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(UsuarioInactivoException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
