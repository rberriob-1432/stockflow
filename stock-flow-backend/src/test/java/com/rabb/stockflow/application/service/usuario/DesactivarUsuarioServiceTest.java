package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.DesactivarUsuarioCommand;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.event.usuario.UsuarioDesactivadoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DesactivarUsuarioServiceTest {

    private BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private GuardarUsuarioPort guardarUsuarioPort;
    private PublicarEventoDominioPort publicarEventoDominioPort;
    private DesactivarUsuarioService service;
    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        buscarUsuarioPorIdPort = mock(BuscarUsuarioPorIdPort.class);
        guardarUsuarioPort = mock(GuardarUsuarioPort.class);
        publicarEventoDominioPort = mock(PublicarEventoDominioPort.class);

        service = new DesactivarUsuarioService(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);

        usuario = UsuarioServiceTestFactory.crearUsuario(
                EstadoUsuario.ACTIVO, RolUsuario.EMPLOYEE);
    }

    @Test
    void debeDesactivarUsuarioActivo() {

        final var command = new DesactivarUsuarioCommand(usuario.getId());

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(() -> service.desactivar(command));

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getEstado() == EstadoUsuario.INACTIVO));

        verify(publicarEventoDominioPort).publicar(
                any(UsuarioDesactivadoDomainEvent.class));
    }

    @Test
    void debeLanzarExcepcionCuandoUsuarioNoExiste() {

        final var command = new DesactivarUsuarioCommand(usuario.getId());

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNoEncontradoException.class,
                () -> service.desactivar(command));

        verify(guardarUsuarioPort, never()).guardar(any());
        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void noDebeGuardarCuandoUsuarioYaEstaInactivo() {

        final UsuarioModel inactivo =
                UsuarioServiceTestFactory.crearUsuario(
                        EstadoUsuario.INACTIVO, RolUsuario.EMPLOYEE);

        final var command = new DesactivarUsuarioCommand(inactivo.getId());

        when(buscarUsuarioPorIdPort.buscarPorId(inactivo.getId()))
                .thenReturn(Optional.of(inactivo));

        assertDoesNotThrow(() -> service.desactivar(command));

        verify(guardarUsuarioPort, never()).guardar(any());
        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void debeRechazarComandoNulo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.desactivar(null));

        verifyNoInteractions(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);
    }
}