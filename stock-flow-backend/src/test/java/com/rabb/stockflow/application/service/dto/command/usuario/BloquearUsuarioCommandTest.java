package com.rabb.stockflow.application.service.dto.command.usuario;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BloquearUsuarioCommandTest extends CommandValidationTestSupport {

    @Test
    void shouldPassValidationWhenCommandIsValid() {
        final BloquearUsuarioCommand command =
                new BloquearUsuarioCommand(UUID.randomUUID());

        assertTrue(validate(command).isEmpty());
    }

    @Test
    void shouldFailValidationWhenUserIdIsNull() {
        final BloquearUsuarioCommand command =
                new BloquearUsuarioCommand(null);

        assertFalse(validate(command).isEmpty());
    }
}