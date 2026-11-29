package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.CambiarRolUsuarioCommand;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.event.usuario.UsuarioRolActualizadoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CambiarRolUsuarioServiceTest {

    private BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private GuardarUsuarioPort guardarUsuarioPort;
    private PublicarEventoDominioPort publicarEventoDominioPort;
    private CambiarRolUsuarioService service;
    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        buscarUsuarioPorIdPort = mock(BuscarUsuarioPorIdPort.class);
        guardarUsuarioPort = mock(GuardarUsuarioPort.class);
        publicarEventoDominioPort = mock(PublicarEventoDominioPort.class);

        service = new CambiarRolUsuarioService(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);

        usuario = UsuarioServiceTestFactory.crearUsuario();
    }

    @Test
    void debeCambiarRolYPublicarEvento() {

        final var command = new CambiarRolUsuarioCommand(
                usuario.getId(), "INVENTORY_MANAGER");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(() -> service.cambiarRol(command));

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getRol() == RolUsuario.INVENTORY_MANAGER));

        verify(publicarEventoDominioPort).publicar(
                any(UsuarioRolActualizadoDomainEvent.class));
    }

    @Test
    void debeLanzarExcepcionCuandoUsuarioNoExiste() {

        final var command = new CambiarRolUsuarioCommand(
                usuario.getId(), "INVENTORY_MANAGER");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNoEncontradoException.class,
                () -> service.cambiarRol(command));

        verify(guardarUsuarioPort, never()).guardar(any());
        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void noDebeCambiarRolCuandoElRolEsElMismo() {

        final var command = new CambiarRolUsuarioCommand(
                usuario.getId(), usuario.getRol().name());

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        assertDoesNotThrow(() -> service.cambiarRol(command));

        verify(guardarUsuarioPort, never()).guardar(any());
        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void debeRechazarComandoNulo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.cambiarRol(null));

        verifyNoInteractions(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                publicarEventoDominioPort);
    }
}