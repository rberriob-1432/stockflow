
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContrasenaVaciaExceptionTest {

    @Test
    void shouldCreateExceptionWhenPasswordIsEmpty() {
        final var exception =
                ContrasenaVaciaException.becausePasswordIsEmpty();

        assertNotNull(exception);
        assertEquals(
                "La contraseña no puede ser nula o estar vacía.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                ContrasenaVaciaException.becausePasswordIsEmpty();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(ContrasenaVaciaException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
