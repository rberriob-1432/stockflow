package com.rabb.stockflow.application.service.dto.command.usuario;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CambiarRolUsuarioCommandTest extends CommandValidationTestSupport {

    @Test
    void shouldPassValidationWhenCommandIsValid() {
        final CambiarRolUsuarioCommand command =
                new CambiarRolUsuarioCommand(
                        UUID.randomUUID(),
                        "INVENTORY_MANAGER"
                );

        assertTrue(validate(command).isEmpty());
    }

    @Test
    void shouldFailValidationWhenRoleIsBlank() {
        final CambiarRolUsuarioCommand command =
                new CambiarRolUsuarioCommand(
                        UUID.randomUUID(),
                        ""
                );

        assertFalse(validate(command).isEmpty());
    }
}