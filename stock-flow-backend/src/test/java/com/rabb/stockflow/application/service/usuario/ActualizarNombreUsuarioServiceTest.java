package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarNombreUsuarioCommand;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ActualizarNombreUsuarioServiceTest {

    private BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private GuardarUsuarioPort guardarUsuarioPort;
    private ActualizarNombreUsuarioService service;

    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        buscarUsuarioPorIdPort = mock(BuscarUsuarioPorIdPort.class);
        guardarUsuarioPort = mock(GuardarUsuarioPort.class);

        service = new ActualizarNombreUsuarioService(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort);

        usuario = UsuarioServiceTestFactory.crearUsuario();
    }

    @Test
    void debeActualizarNombreCuandoUsuarioExiste() {

        final var command = new ActualizarNombreUsuarioCommand(
                usuario.getId(), "Carlos Ramirez");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(() -> service.actualizarNombre(command));

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getNombreCompleto().value()
                        .equals("Carlos Ramirez")));

        verify(buscarUsuarioPorIdPort).buscarPorId(usuario.getId());
    }

    @Test
    void debeConservarLosDatosNoModificados() {

        final var command = new ActualizarNombreUsuarioCommand(
                usuario.getId(), "Carlos Ramirez");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        service.actualizarNombre(command);

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getEmail().equals(usuario.getEmail())
                        && actualizado.getRol() == usuario.getRol()
                        && actualizado.getEstado() == usuario.getEstado()
                        && actualizado.getTelefono().equals(usuario.getTelefono())));
    }

    @Test
    void debeLanzarExcepcionCuandoUsuarioNoExiste() {

        final var command = new ActualizarNombreUsuarioCommand(
                usuario.getId(), "Carlos Ramirez");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNoEncontradoException.class,
                () -> service.actualizarNombre(command));

        verify(guardarUsuarioPort, never()).guardar(any());
    }

    @Test
    void debeRechazarComandoNulo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.actualizarNombre(null));

        verifyNoInteractions(buscarUsuarioPorIdPort, guardarUsuarioPort);
    }
}