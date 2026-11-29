package com.rabb.stockflow.application.service.dto.command.usuario;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ActualizarNombreUsuarioCommandTest extends CommandValidationTestSupport {

    @Test
    void shouldPassValidationWhenCommandIsValid() {
        final ActualizarNombreUsuarioCommand command =
                new ActualizarNombreUsuarioCommand(
                        UUID.randomUUID(),
                        "Juan Carlos Perez"
                );

        assertTrue(validate(command).isEmpty());
    }

    @Test
    void shouldFailValidationWhenNameIsBlank() {
        final ActualizarNombreUsuarioCommand command =
                new ActualizarNombreUsuarioCommand(
                        UUID.randomUUID(),
                        ""
                );

        assertFalse(validate(command).isEmpty());
    }
}