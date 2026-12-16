package com.rabb.stockflow.infrastructure.adapter.input.apirest.mapper.user;

import com.rabb.stockflow.application.service.dto.command.usuario.*;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.*;
import com.rabb.stockflow.infrastructure.adapter.input.dto.request.user.*;
import com.rabb.stockflow.infrastructure.adapter.input.dto.response.user.UsuarioIdResponse;
import com.rabb.stockflow.infrastructure.adapter.input.dto.response.user.UsuarioResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioRestMapperTest {

    private UUID usuarioId;
    private Instant fecha;
    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        usuarioId = UUID.randomUUID();
        fecha = Instant.parse("2026-12-16T10:00:00Z");

        usuario = UsuarioModel.create(
                usuarioId,
                new Cedula("123456789"),
                new NombreCompleto("Usuario de Prueba"),
                new Email("usuario@test.com"),
                Contrasena.fromPlainText("Password123"),
                new Telefono("3001234567"),
                RolUsuario.EMPLOYEE,
                EstadoUsuario.ACTIVO,
                fecha,
                fecha
        );
    }

    @Test
    void shouldMapRegistrarRequestToCommand() {
        RegistrarUsuarioRequest request = new RegistrarUsuarioRequest(
                "123456789",
                "Usuario de Prueba",
                "usuario@test.com",
                "Password123",
                "3001234567",
                "EMPLOYEE"
        );

        RegistrarUsuarioCommand command =
                UsuarioRestMapper.toRegistrarCommand(request);

        assertNotNull(command);
        assertEquals(request.cedula(), command.cedula());
        assertEquals(request.nombreCompleto(), command.nombreCompleto());
        assertEquals(request.email(), command.email());
        assertEquals(request.contrasena(), command.contrasena());
        assertEquals(request.telefono(), command.telefono());
        assertEquals(request.rol(), command.rol());
    }

    @Test
    void shouldMapActualizarNombreRequestToCommand() {
        ActualizarNombreUsuarioRequest request =
                new ActualizarNombreUsuarioRequest("Nuevo Nombre");

        ActualizarNombreUsuarioCommand command =
                UsuarioRestMapper.toActualizarNombreCommand(usuarioId, request);

        assertEquals(usuarioId, command.usuarioId());
        assertEquals(request.nombreCompleto(), command.nombreCompleto());
    }

    @Test
    void shouldMapActualizarEmailRequestToCommand() {
        ActualizarEmailUsuarioRequest request =
                new ActualizarEmailUsuarioRequest("nuevo@test.com");

        ActualizarEmailUsuarioCommand command =
                UsuarioRestMapper.toActualizarEmailCommand(usuarioId, request);

        assertEquals(usuarioId, command.usuarioId());
        assertEquals(request.nuevoEmail(), command.nuevoEmail());
    }

    @Test
    void shouldMapActualizarTelefonoRequestToCommand() {
        ActualizarTelefonoUsuarioRequest request =
                new ActualizarTelefonoUsuarioRequest("3011234567");

        ActualizarTelefonoUsuarioCommand command =
                UsuarioRestMapper.toActualizarTelefonoCommand(usuarioId, request);

        assertEquals(usuarioId, command.usuarioId());
        assertEquals(request.nuevoTelefono(), command.nuevoTelefono());
    }

    @Test
    void shouldMapActualizarContrasenaRequestToCommand() {
        ActualizarContrasenaUsuarioRequest request =
                new ActualizarContrasenaUsuarioRequest(
                        "Password123",
                        "NewPassword123"
                );

        ActualizarContrasenaUsuarioCommand command =
                UsuarioRestMapper.toActualizarContrasenaCommand(usuarioId, request);

        assertEquals(usuarioId, command.usuarioId());
        assertEquals(request.contrasenaActual(), command.contrasenaActual());
        assertEquals(request.nuevaContrasena(), command.nuevaContrasena());
    }

    @Test
    void shouldMapCambiarRolRequestToCommand() {
        CambiarRolUsuarioRequest request =
                new CambiarRolUsuarioRequest("ADMIN");

        CambiarRolUsuarioCommand command =
                UsuarioRestMapper.toCambiarRolCommand(usuarioId, request);

        assertEquals(usuarioId, command.usuarioId());
        assertEquals(request.nuevoRol(), command.nuevoRol());
    }

    @Test
    void shouldMapActivarCommand() {
        ActivarUsuarioCommand command =
                UsuarioRestMapper.toActivarCommand(usuarioId);

        assertEquals(usuarioId, command.usuarioId());
    }

    @Test
    void shouldMapDesactivarCommand() {
        DesactivarUsuarioCommand command =
                UsuarioRestMapper.toDesactivarCommand(usuarioId);

        assertEquals(usuarioId, command.usuarioId());
    }

    @Test
    void shouldMapBloquearCommand() {
        BloquearUsuarioCommand command =
                UsuarioRestMapper.toBloquearCommand(usuarioId);

        assertEquals(usuarioId, command.usuarioId());
    }

    @Test
    void shouldMapUsuarioModelToResponse() {
        UsuarioResponse response =
                UsuarioRestMapper.toUsuarioResponse(usuario);

        assertNotNull(response);
        assertEquals(usuarioId, response.id());
        assertEquals("123456789", response.cedula());
        assertEquals("Usuario de Prueba", response.nombreCompleto());
        assertEquals("usuario@test.com", response.email());
        assertEquals("3001234567", response.telefono());
        assertEquals("EMPLOYEE", response.rol());
        assertEquals("ACTIVO", response.estado());
        assertEquals(fecha, response.createdAt());
        assertEquals(fecha, response.updatedAt());
    }

    @Test
    void shouldMapUsuarioModelListToResponseList() {
        List<UsuarioResponse> responses =
                UsuarioRestMapper.toUsuarioResponseList(List.of(usuario));

        assertNotNull(responses);
        assertEquals(1, responses.size());
        assertEquals(usuarioId, responses.get(0).id());
    }

    @Test
    void shouldMapEmptyUsuarioListToEmptyResponseList() {
        List<UsuarioResponse> responses =
                UsuarioRestMapper.toUsuarioResponseList(List.of());

        assertNotNull(responses);
        assertTrue(responses.isEmpty());
    }

    @Test
    void shouldMapUUIDToUsuarioIdResponse() {
        UsuarioIdResponse response =
                UsuarioRestMapper.toUsuarioIdResponse(usuarioId);

        assertNotNull(response);
        assertEquals(usuarioId, response.id());
    }
}
