package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarTelefonoUsuarioCommand;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ActualizarTelefonoUsuarioServiceTest {

    private BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private GuardarUsuarioPort guardarUsuarioPort;
    private ActualizarTelefonoUsuarioService service;
    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        buscarUsuarioPorIdPort = mock(BuscarUsuarioPorIdPort.class);
        guardarUsuarioPort = mock(GuardarUsuarioPort.class);

        service = new ActualizarTelefonoUsuarioService(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort);

        usuario = UsuarioServiceTestFactory.crearUsuario();
    }

    @Test
    void debeActualizarTelefonoCuandoUsuarioExiste() {

        final var command = new ActualizarTelefonoUsuarioCommand(
                usuario.getId(), "+573109876543");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(() -> service.actualizarTelefono(command));

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getTelefono().value().equals("+573109876543")));
    }

    @Test
    void debeConservarLosDatosNoModificados() {

        final var command = new ActualizarTelefonoUsuarioCommand(
                usuario.getId(), "+573109876543");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        service.actualizarTelefono(command);

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getEmail().equals(usuario.getEmail())
                        && actualizado.getRol() == usuario.getRol()
                        && actualizado.getEstado() == usuario.getEstado()
                        && actualizado.getNombreCompleto().equals(usuario.getNombreCompleto())));
    }

    @Test
    void debeLanzarExcepcionCuandoUsuarioNoExiste() {

        final var command = new ActualizarTelefonoUsuarioCommand(
                usuario.getId(), "+573109876543");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNoEncontradoException.class,
                () -> service.actualizarTelefono(command));

        verify(guardarUsuarioPort, never()).guardar(any());
    }

    @Test
    void debeRechazarComandoNulo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.actualizarTelefono(null));

        verifyNoInteractions(buscarUsuarioPorIdPort, guardarUsuarioPort);
    }
}