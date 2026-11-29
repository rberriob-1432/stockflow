package com.rabb.stockflow.application.service.dto.command.usuario;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ActualizarTelefonoUsuarioCommandTest extends CommandValidationTestSupport {

    @Test
    void shouldPassValidationWhenCommandIsValid() {
        final ActualizarTelefonoUsuarioCommand command =
                new ActualizarTelefonoUsuarioCommand(
                        UUID.randomUUID(),
                        "3001234567"
                );

        assertTrue(validate(command).isEmpty());
    }

    @Test
    void shouldFailValidationWhenPhoneIsBlank() {
        final ActualizarTelefonoUsuarioCommand command =
                new ActualizarTelefonoUsuarioCommand(
                        UUID.randomUUID(),
                        ""
                );

        assertFalse(validate(command).isEmpty());
    }
}