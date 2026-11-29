package com.rabb.stockflow.domain.exception.usuario;

import com.rabb.stockflow.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CedulaDuplicadaExceptionTest {

    @Test
    void shouldCreateExceptionWhenCedulaAlreadyExists() {
        final var exception =
                CedulaDuplicadaException.becauseCedulaAlreadyExists();

        assertNotNull(exception);
        assertEquals(
                "La cédula ya se encuentra registrada.",
                exception.getMessage()
        );
    }

    @Test
    void shouldExtendDomainException() {
        final var exception =
                CedulaDuplicadaException.becauseCedulaAlreadyExists();

        assertInstanceOf(DomainException.class, exception);
        assertEquals(CedulaDuplicadaException.class, exception.getClass());
        assertFalse(exception.getMessage().isBlank());
    }
}
