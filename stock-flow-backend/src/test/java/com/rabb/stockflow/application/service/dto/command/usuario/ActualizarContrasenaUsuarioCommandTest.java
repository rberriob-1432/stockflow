package com.rabb.stockflow.application.service.dto.command.usuario;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ActualizarContrasenaUsuarioCommandTest extends CommandValidationTestSupport {

    @Test
    void shouldPassValidationWhenCommandIsValid() {
        final ActualizarContrasenaUsuarioCommand command =
                new ActualizarContrasenaUsuarioCommand(
                        UUID.randomUUID(),
                        "OldPassword123",
                        "NewPassword123"
                );

        assertTrue(validate(command).isEmpty());
    }

    @Test
    void shouldFailValidationWhenNewPasswordIsTooShort() {
        final ActualizarContrasenaUsuarioCommand command =
                new ActualizarContrasenaUsuarioCommand(
                        UUID.randomUUID(),
                        "OldPassword123",
                        "123"
                );

        assertFalse(validate(command).isEmpty());
    }

}