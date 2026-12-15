package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActivarUsuarioCommand;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.event.usuario.UsuarioActivadoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ActivarUsuarioServiceTest {

    private BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private GuardarUsuarioPort guardarUsuarioPort;
    private PublicarEventoDominioPort publicarEventoDominioPort;
    private ActivarUsuarioService service;
    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        buscarUsuarioPorIdPort = mock(BuscarUsuarioPorIdPort.class);
        guardarUsuarioPort = mock(GuardarUsuarioPort.class);
        publicarEventoDominioPort = mock(PublicarEventoDominioPort.class);

        service = new ActivarUsuarioService(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);

        usuario = UsuarioServiceTestFactory.crearUsuario(
                EstadoUsuario.PENDIENTE,
                com.rabb.stockflow.domain.enums.usuario.RolUsuario.EMPLOYEE);
    }

    @Test
    void debeActivarUsuarioPendiente() {

        final var command = new ActivarUsuarioCommand(usuario.getId());

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(() -> service.activar(command));

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getEstado() == EstadoUsuario.ACTIVO));

        verify(publicarEventoDominioPort).publicar(
                any(UsuarioActivadoDomainEvent.class));
    }

    @Test
    void debeLanzarExcepcionCuandoUsuarioNoExiste() {

        final var command = new ActivarUsuarioCommand(usuario.getId());

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNoEncontradoException.class,
                () -> service.activar(command));

        verify(guardarUsuarioPort, never()).guardar(any());
        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void noDebeGuardarCuandoUsuarioYaEstaActivo() {

        final UsuarioModel activo =
                UsuarioServiceTestFactory.crearUsuario(EstadoUsuario.ACTIVO,
                        com.rabb.stockflow.domain.enums.usuario.RolUsuario.EMPLOYEE);

        final var command = new ActivarUsuarioCommand(activo.getId());

        when(buscarUsuarioPorIdPort.buscarPorId(activo.getId()))
                .thenReturn(Optional.of(activo));

        assertDoesNotThrow(() -> service.activar(command));

        verify(guardarUsuarioPort, never()).guardar(any());
        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void debeRechazarComandoNulo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.activar(null));

        verifyNoInteractions(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);
    }
}