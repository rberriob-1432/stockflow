
package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UltimoAdministradorExceptionTest {

    @Test
    void shouldCreateExceptionWhenIsLastActiveAdministrator() {
        final var exception =
                UltimoAdministradorException.becauseIsLastActiveAdministrator();

        assertNotNull(exception);
        assertEquals(
                "No se puede desactivar o eliminar al último administrador activo.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                UltimoAdministradorException.becauseIsLastActiveAdministrator();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(UltimoAdministradorException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
