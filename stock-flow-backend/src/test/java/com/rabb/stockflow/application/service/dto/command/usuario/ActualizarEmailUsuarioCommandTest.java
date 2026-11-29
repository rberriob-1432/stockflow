package com.rabb.stockflow.application.service.dto.command.usuario;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ActualizarEmailUsuarioCommandTest extends CommandValidationTestSupport {

    @Test
    void shouldPassValidationWhenCommandIsValid() {
        final ActualizarEmailUsuarioCommand command =
                new ActualizarEmailUsuarioCommand(
                        UUID.randomUUID(),
                        "nuevo@example.com"
                );

        assertTrue(validate(command).isEmpty());
    }

    @Test
    void shouldFailValidationWhenEmailIsInvalid() {
        final ActualizarEmailUsuarioCommand command =
                new ActualizarEmailUsuarioCommand(
                        UUID.randomUUID(),
                        "invalid-email"
                );

        assertFalse(validate(command).isEmpty());
    }
}