
package com.rabb.stockflow.application.service.mapper;

import com.rabb.stockflow.application.service.dto.command.usuario.*;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.*;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioApplicationMapperTest {

    @Test
    void shouldMapRegistrarCommandToUsuarioModel() {

        final Instant now = Instant.parse("2026-11-28T12:00:00Z");
        final UUID usuarioId = UUID.randomUUID();

        final RegistrarUsuarioCommand command =
                new RegistrarUsuarioCommand(
                        "123456789",
                        "Juan Carlos Perez",
                        "juan@example.com",
                        "Password123",
                        "3001234567",
                        "EMPLOYEE"
                );

        final UsuarioModel usuario =
                UsuarioApplicationMapper.fromRegistrarCommandToModel(
                        command,
                        usuarioId,
                        EstadoUsuario.PENDIENTE,
                        now
                );

        assertAll(
                () -> assertEquals(usuarioId, usuario.getId()),
                () -> assertEquals(new Cedula("123456789"), usuario.getCedula()),
                () -> assertEquals(
                        new NombreCompleto("Juan Carlos Perez"),
                        usuario.getNombreCompleto()
                ),
                () -> assertEquals(
                        new Email("juan@example.com"),
                        usuario.getEmail()
                ),
                () -> assertTrue(
                        usuario.getContrasena().verifyPlain("Password123")
                ),
                () -> assertEquals(
                        new Telefono("3001234567"),
                        usuario.getTelefono()
                ),
                () -> assertEquals(RolUsuario.EMPLOYEE, usuario.getRol()),
                () -> assertEquals(EstadoUsuario.PENDIENTE, usuario.getEstado()),
                () -> assertEquals(now, usuario.getCreatedAt()),
                () -> assertEquals(now, usuario.getUpdatedAt())
        );
    }

    @Test
    void shouldMapActualizarNombreCommandToNombreCompleto() {

        final ActualizarNombreUsuarioCommand command =
                new ActualizarNombreUsuarioCommand(
                        UUID.randomUUID(),
                        "Carlos Ramirez"
                );

        final NombreCompleto result =
                UsuarioApplicationMapper
                        .fromActualizarNombreCommandToNombreCompleto(command);

        assertEquals(new NombreCompleto("Carlos Ramirez"), result);
    }

    @Test
    void shouldMapActualizarEmailCommandToEmail() {

        final ActualizarEmailUsuarioCommand command =
                new ActualizarEmailUsuarioCommand(
                        UUID.randomUUID(),
                        "nuevo@example.com"
                );

        final Email result =
                UsuarioApplicationMapper.fromActualizarEmailCommandToEmail(command);

        assertEquals(new Email("nuevo@example.com"), result);
    }

    @Test
    void shouldMapActualizarTelefonoCommandToTelefono() {

        final ActualizarTelefonoUsuarioCommand command =
                new ActualizarTelefonoUsuarioCommand(
                        UUID.randomUUID(),
                        "3101234567"
                );

        final Telefono result =
                UsuarioApplicationMapper
                        .fromActualizarTelefonoCommandToTelefono(command);

        assertEquals(new Telefono("3101234567"), result);
    }

    @Test
    void shouldMapActualizarContrasenaCommandToContrasena() {

        final ActualizarContrasenaUsuarioCommand command =
                new ActualizarContrasenaUsuarioCommand(
                        UUID.randomUUID(),
                        "PasswordAnterior123",
                        "PasswordNueva123"
                );

        final Contrasena result =
                UsuarioApplicationMapper
                        .fromActualizarContrasenaCommandToContrasena(command);

        assertTrue(result.verifyPlain("PasswordNueva123"));
        assertFalse(result.verifyPlain("PasswordAnterior123"));
    }

    @Test
    void shouldMapCambiarRolCommandToRolUsuario() {

        final CambiarRolUsuarioCommand command =
                new CambiarRolUsuarioCommand(
                        UUID.randomUUID(),
                        "ADMIN"
                );

        final RolUsuario result =
                UsuarioApplicationMapper.fromCambiarRolCommandToRolUsuario(command);

        assertEquals(RolUsuario.ADMIN, result);
    }

    @Test
    void shouldMapActivarCommandToUsuarioId() {

        final UUID usuarioId = UUID.randomUUID();
        final ActivarUsuarioCommand command =
                new ActivarUsuarioCommand(usuarioId);

        assertEquals(
                usuarioId,
                UsuarioApplicationMapper.fromActivarCommandToUsuarioId(command)
        );
    }

    @Test
    void shouldMapBloquearCommandToUsuarioId() {

        final UUID usuarioId = UUID.randomUUID();
        final BloquearUsuarioCommand command =
                new BloquearUsuarioCommand(usuarioId);

        assertEquals(
                usuarioId,
                UsuarioApplicationMapper.fromBloquearCommandToUsuarioId(command)
        );
    }

    @Test
    void shouldMapDesactivarCommandToUsuarioId() {

        final UUID usuarioId = UUID.randomUUID();
        final DesactivarUsuarioCommand command =
                new DesactivarUsuarioCommand(usuarioId);

        assertEquals(
                usuarioId,
                UsuarioApplicationMapper.fromDesactivarCommandToUsuarioId(command)
        );
    }

    @Test
    void shouldMapActualizarNombreCommandToUsuarioId() {

        final UUID usuarioId = UUID.randomUUID();
        final ActualizarNombreUsuarioCommand command =
                new ActualizarNombreUsuarioCommand(usuarioId, "Carlos Ramirez");

        assertEquals(
                usuarioId,
                UsuarioApplicationMapper.fromActualizarNombreCommandToUsuarioId(command)
        );
    }

    @Test
    void shouldMapActualizarEmailCommandToUsuarioId() {

        final UUID usuarioId = UUID.randomUUID();
        final ActualizarEmailUsuarioCommand command =
                new ActualizarEmailUsuarioCommand(usuarioId, "nuevo@example.com");

        assertEquals(
                usuarioId,
                UsuarioApplicationMapper.fromActualizarEmailCommandToUsuarioId(command)
        );
    }

    @Test
    void shouldMapActualizarTelefonoCommandToUsuarioId() {

        final UUID usuarioId = UUID.randomUUID();
        final ActualizarTelefonoUsuarioCommand command =
                new ActualizarTelefonoUsuarioCommand(usuarioId, "3101234567");

        assertEquals(
                usuarioId,
                UsuarioApplicationMapper.fromActualizarTelefonoCommandToUsuarioId(command)
        );
    }

    @Test
    void shouldMapActualizarContrasenaCommandToUsuarioId() {

        final UUID usuarioId = UUID.randomUUID();
        final ActualizarContrasenaUsuarioCommand command =
                new ActualizarContrasenaUsuarioCommand(
                        usuarioId,
                        "PasswordAnterior123",
                        "PasswordNueva123"
                );

        assertEquals(
                usuarioId,
                UsuarioApplicationMapper
                        .fromActualizarContrasenaCommandToUsuarioId(command)
        );
    }

    @Test
    void shouldMapCambiarRolCommandToUsuarioId() {

        final UUID usuarioId = UUID.randomUUID();
        final CambiarRolUsuarioCommand command =
                new CambiarRolUsuarioCommand(usuarioId, "ADMIN");

        assertEquals(
                usuarioId,
                UsuarioApplicationMapper.fromCambiarRolCommandToUsuarioId(command)
        );
    }
}
