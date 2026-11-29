package com.rabb.stockflow.application.service.dto.command.usuario;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ActivarUsuarioCommandTest extends CommandValidationTestSupport {

    @Test
    void shouldPassValidationWhenCommandIsValid() {
        final ActivarUsuarioCommand command =
                new ActivarUsuarioCommand(UUID.randomUUID());

        assertTrue(validate(command).isEmpty());
    }

    @Test
    void shouldFailValidationWhenUserIdIsNull() {
        final ActivarUsuarioCommand command =
                new ActivarUsuarioCommand(null);

        assertFalse(validate(command).isEmpty());
    }
}