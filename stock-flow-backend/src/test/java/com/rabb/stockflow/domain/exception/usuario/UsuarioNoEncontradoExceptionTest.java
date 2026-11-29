
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioNoEncontradoExceptionTest {

    @Test
    void shouldCreateExceptionWhenUserDoesNotExist() {
        final var exception =
                UsuarioNoEncontradoException.becauseUsuarioDoesNotExist();

        assertNotNull(exception);
        assertEquals(
                "El usuario solicitado no existe.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                UsuarioNoEncontradoException.becauseUsuarioDoesNotExist();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(UsuarioNoEncontradoException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
