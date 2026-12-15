package com.rabb.stockflow.application.service.dto.command.usuario;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DesactivarUsuarioCommandTest extends CommandValidationTestSupport {

    @Test
    void shouldPassValidationWhenCommandIsValid() {
        final DesactivarUsuarioCommand command =
                new DesactivarUsuarioCommand(UUID.randomUUID());

        assertTrue(validate(command).isEmpty());
    }

    @Test
    void shouldFailValidationWhenUserIdIsNull() {
        final DesactivarUsuarioCommand command =
                new DesactivarUsuarioCommand(null);

        assertFalse(validate(command).isEmpty());
    }
}