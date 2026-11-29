
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailDuplicadoExceptionTest {

    @Test
    void shouldCreateExceptionWhenEmailAlreadyExists() {
        final var exception =
                EmailDuplicadoException.becauseEmailAlreadyExists();

        assertNotNull(exception);
        assertEquals(
                "El correo electrónico ya se encuentra registrado.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                EmailDuplicadoException.becauseEmailAlreadyExists();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(EmailDuplicadoException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
