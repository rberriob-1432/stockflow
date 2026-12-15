package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.BloquearUsuarioCommand;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.event.usuario.UsuarioBloqueadoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BloquearUsuarioServiceTest {

    private BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private GuardarUsuarioPort guardarUsuarioPort;
    private PublicarEventoDominioPort publicarEventoDominioPort;
    private BloquearUsuarioService service;
    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        buscarUsuarioPorIdPort = mock(BuscarUsuarioPorIdPort.class);
        guardarUsuarioPort = mock(GuardarUsuarioPort.class);
        publicarEventoDominioPort = mock(PublicarEventoDominioPort.class);

        service = new BloquearUsuarioService(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);

        usuario = UsuarioServiceTestFactory.crearUsuario(
                EstadoUsuario.ACTIVO, RolUsuario.EMPLOYEE);
    }

    @Test
    void debeBloquearUsuarioActivo() {

        final var command = new BloquearUsuarioCommand(usuario.getId());

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(() -> service.bloquear(command));

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getEstado() == EstadoUsuario.BLOQUEADO));

        verify(publicarEventoDominioPort).publicar(
                any(UsuarioBloqueadoDomainEvent.class));
    }

    @Test
    void debeLanzarExcepcionCuandoUsuarioNoExiste() {

        final var command = new BloquearUsuarioCommand(usuario.getId());

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNoEncontradoException.class,
                () -> service.bloquear(command));

        verify(guardarUsuarioPort, never()).guardar(any());
        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void noDebeGuardarCuandoUsuarioYaEstaBloqueado() {

        final UsuarioModel bloqueado =
                UsuarioServiceTestFactory.crearUsuario(
                        EstadoUsuario.BLOQUEADO, RolUsuario.EMPLOYEE);

        final var command = new BloquearUsuarioCommand(bloqueado.getId());

        when(buscarUsuarioPorIdPort.buscarPorId(bloqueado.getId()))
                .thenReturn(Optional.of(bloqueado));

        assertDoesNotThrow(() -> service.bloquear(command));

        verify(guardarUsuarioPort, never()).guardar(any());
        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void debeRechazarComandoNulo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.bloquear(null));

        verifyNoInteractions(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);
    }
}