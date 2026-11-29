package com.rabb.stockflow.application.service.dto.command.usuario;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegistrarUsuarioCommandTest extends CommandValidationTestSupport {

    @Test
    void shouldPassValidationWhenCommandIsValid() {
        final RegistrarUsuarioCommand command = new RegistrarUsuarioCommand(
                "123456789",
                "Juan Carlos Perez",
                "juan@example.com",
                "Password123",
                "3001234567",
                "ADMIN"
        );

        assertTrue(validate(command).isEmpty());
    }

    @Test
    void shouldFailValidationWhenEmailIsInvalid() {
        final RegistrarUsuarioCommand command = new RegistrarUsuarioCommand(
                "123456789",
                "Juan Carlos Perez",
                "invalid-email",
                "Password123",
                "3001234567",
                "ADMIN"
        );

        assertFalse(validate(command).isEmpty());
    }
}