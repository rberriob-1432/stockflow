
package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarContrasenaUsuarioCommand;
import com.rabb.stockflow.domain.event.usuario.UsuarioContrasenaActualizadaDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.CredencialesInvalidasException;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.Contrasena;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ActualizarContrasenaUsuarioServiceTest {

    private BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private GuardarUsuarioPort guardarUsuarioPort;
    private PublicarEventoDominioPort publicarEventoDominioPort;
    private ActualizarContrasenaUsuarioService service;
    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        buscarUsuarioPorIdPort = mock(BuscarUsuarioPorIdPort.class);
        guardarUsuarioPort = mock(GuardarUsuarioPort.class);
        publicarEventoDominioPort = mock(PublicarEventoDominioPort.class);

        service = new ActualizarContrasenaUsuarioService(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);

        usuario = UsuarioServiceTestFactory.crearUsuarioConContrasena(
                Contrasena.fromPlainText("Actual123"));
    }

    @Test
    void debeActualizarContrasenaCuandoLaActualEsCorrecta() {

        final var command = new ActualizarContrasenaUsuarioCommand(
                usuario.getId(),
                "Actual123",
                "Nueva12345");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(
                () -> service.actualizarContrasena(command));

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getContrasena()
                        .verifyPlain("Nueva12345")));

        verify(publicarEventoDominioPort).publicar(
                any(UsuarioContrasenaActualizadaDomainEvent.class));
    }

    @Test
    void debeRechazarContrasenaActualIncorrecta() {

        final var command = new ActualizarContrasenaUsuarioCommand(
                usuario.getId(),
                "Incorrecta123",
                "Nueva12345");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        assertThrows(
                CredencialesInvalidasException.class,
                () -> service.actualizarContrasena(command));

        verify(guardarUsuarioPort, never()).guardar(any());

        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void debeLanzarExcepcionCuandoUsuarioNoExiste() {

        final var command = new ActualizarContrasenaUsuarioCommand(
                usuario.getId(),
                "Actual123",
                "Nueva12345");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNoEncontradoException.class,
                () -> service.actualizarContrasena(command));

        verifyNoInteractions(
                guardarUsuarioPort,
                publicarEventoDominioPort);
    }

    @Test
    void debeRechazarComandoNulo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.actualizarContrasena(null));

        verifyNoInteractions(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);
    }
}
