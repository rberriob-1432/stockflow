package com.rabb.stockflow.infrastructure.adapter.input.apirest.controller.user;
import com.rabb.stockflow.application.port.in.usuario.actualizar.*;
import com.rabb.stockflow.application.port.in.usuario.consultar.ConsultarUsuarioUseCase;
import com.rabb.stockflow.application.port.in.usuario.estado.*;
import com.rabb.stockflow.application.port.in.usuario.listar.ListarUsuariosUseCase;
import com.rabb.stockflow.application.port.in.usuario.registrar.RegistrarUsuarioUseCase;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.valueobject.usuario.*;
import com.rabb.stockflow.infrastructure.adapter.input.dto.request.user.*;
import com.rabb.stockflow.infrastructure.adapter.input.dto.response.user.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioControllerTest {

    @Mock
    private RegistrarUsuarioUseCase registrarUsuarioUseCase;

    @Mock
    private ListarUsuariosUseCase listarUsuariosUseCase;

    @Mock
    private ConsultarUsuarioUseCase consultarUsuarioUseCase;

    @Mock
    private ActualizarNombreUsuarioUseCase actualizarNombreUsuarioUseCase;

    @Mock
    private ActualizarEmailUsuarioUseCase actualizarEmailUsuarioUseCase;

    @Mock
    private ActualizarTelefonoUsuarioUseCase actualizarTelefonoUsuarioUseCase;

    @Mock
    private ActualizarContrasenaUsuarioUseCase actualizarContrasenaUsuarioUseCase;

    @Mock
    private CambiarRolUsuarioUseCase cambiarRolUsuarioUseCase;

    @Mock
    private ActivarUsuarioUseCase activarUsuarioUseCase;

    @Mock
    private DesactivarUsuarioUseCase desactivarUsuarioUseCase;

    @Mock
    private BloquearUsuarioUseCase bloquearUsuarioUseCase;

    @InjectMocks
    private UsuarioController usuarioController;

    private UUID usuarioId;
    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        usuarioId = UUID.randomUUID();

        Instant now = Instant.now();

        usuario = UsuarioModel.create(
                usuarioId,
                new Cedula("123456789"),
                new NombreCompleto("Usuario de Prueba"),
                new Email("usuario@test.com"),
                Contrasena.fromPlainText("Password123"),
                new Telefono("3001234567"),
                RolUsuario.EMPLOYEE,
                EstadoUsuario.ACTIVO,
                now,
                now
        );
    }

    @Test
    void registrar_deberiaRetornarCreatedYLocation() {
        RegistrarUsuarioRequest request = new RegistrarUsuarioRequest(
                "123456789",
                "Usuario de Prueba",
                "usuario@test.com",
                "Password123",
                "3001234567",
                "EMPLOYEE"
        );

        when(registrarUsuarioUseCase.registrar(any())).thenReturn(usuarioId);

        ResponseEntity<UsuarioIdResponse> response =
                usuarioController.registrar(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(URI.create("/api/v1/usuarios/" + usuarioId),
                response.getHeaders().getLocation());
        assertNotNull(response.getBody());
        assertEquals(usuarioId, response.getBody().id());

        verify(registrarUsuarioUseCase).registrar(any());
    }

    @Test
    void listarTodos_deberiaRetornarUsuarios() {
        when(listarUsuariosUseCase.listarTodos()).thenReturn(List.of(usuario));

        ResponseEntity<List<UsuarioResponse>> response =
                usuarioController.listarTodos();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals(usuarioId, response.getBody().get(0).id());

        verify(listarUsuariosUseCase).listarTodos();
    }

    @Test
    void consultarPorId_deberiaRetornarUsuario() {
        when(consultarUsuarioUseCase.consultarPorId(usuarioId))
                .thenReturn(Optional.of(usuario));

        ResponseEntity<UsuarioResponse> response =
                usuarioController.consultarPorId(usuarioId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(usuarioId, response.getBody().id());
        assertEquals("usuario@test.com", response.getBody().email());

        verify(consultarUsuarioUseCase).consultarPorId(usuarioId);
    }

    @Test
    void consultarPorId_usuarioInexistente_deberiaLanzarExcepcion() {
        when(consultarUsuarioUseCase.consultarPorId(usuarioId))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNoEncontradoException.class,
                () -> usuarioController.consultarPorId(usuarioId)
        );

        verify(consultarUsuarioUseCase).consultarPorId(usuarioId);
    }

    @Test
    void actualizarNombre_deberiaRetornarNoContent() {
        ActualizarNombreUsuarioRequest request =
                new ActualizarNombreUsuarioRequest("Nuevo Nombre");

        ResponseEntity<Void> response =
                usuarioController.actualizarNombre(usuarioId, request);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());

        verify(actualizarNombreUsuarioUseCase).actualizarNombre(any());
    }

    @Test
    void actualizarEmail_deberiaRetornarNoContent() {
        ActualizarEmailUsuarioRequest request =
                new ActualizarEmailUsuarioRequest("nuevo@test.com");

        ResponseEntity<Void> response =
                usuarioController.actualizarEmail(usuarioId, request);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(actualizarEmailUsuarioUseCase).actualizarEmail(any());
    }

    @Test
    void actualizarTelefono_deberiaRetornarNoContent() {
        ActualizarTelefonoUsuarioRequest request =
                new ActualizarTelefonoUsuarioRequest("3011234567");

        ResponseEntity<Void> response =
                usuarioController.actualizarTelefono(usuarioId, request);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(actualizarTelefonoUsuarioUseCase).actualizarTelefono(any());
    }

    @Test
    void actualizarContrasena_deberiaRetornarNoContent() {
        ActualizarContrasenaUsuarioRequest request =
                new ActualizarContrasenaUsuarioRequest(
                        "Password123",
                        "NewPassword123"
                );

        ResponseEntity<Void> response =
                usuarioController.actualizarContrasena(usuarioId, request);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(actualizarContrasenaUsuarioUseCase).actualizarContrasena(any());
    }

    @Test
    void cambiarRol_deberiaRetornarNoContent() {
        CambiarRolUsuarioRequest request =
                new CambiarRolUsuarioRequest("ADMIN");

        ResponseEntity<Void> response =
                usuarioController.cambiarRol(usuarioId, request);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(cambiarRolUsuarioUseCase).cambiarRol(any());
    }

    @Test
    void activar_deberiaRetornarNoContent() {
        ResponseEntity<Void> response = usuarioController.activar(usuarioId);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(activarUsuarioUseCase).activar(any());
    }

    @Test
    void desactivar_deberiaRetornarNoContent() {
        ResponseEntity<Void> response = usuarioController.desactivar(usuarioId);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(desactivarUsuarioUseCase).desactivar(any());
    }

    @Test
    void bloquear_deberiaRetornarNoContent() {
        ResponseEntity<Void> response = usuarioController.bloquear(usuarioId);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(bloquearUsuarioUseCase).bloquear(any());
    }
}
