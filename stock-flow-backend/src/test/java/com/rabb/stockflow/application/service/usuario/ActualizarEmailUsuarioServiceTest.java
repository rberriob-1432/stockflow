package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.VerificarEmailExistentePort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarEmailUsuarioCommand;
import com.rabb.stockflow.domain.event.usuario.UsuarioEmailActualizadoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.EmailDuplicadoException;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.Email;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ActualizarEmailUsuarioServiceTest {

    private BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private GuardarUsuarioPort guardarUsuarioPort;
    private VerificarEmailExistentePort verificarEmailExistentePort;
    private PublicarEventoDominioPort publicarEventoDominioPort;
    private ActualizarEmailUsuarioService service;

    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        buscarUsuarioPorIdPort = mock(BuscarUsuarioPorIdPort.class);
        guardarUsuarioPort = mock(GuardarUsuarioPort.class);
        verificarEmailExistentePort = mock(VerificarEmailExistentePort.class);
        publicarEventoDominioPort = mock(PublicarEventoDominioPort.class);

        service = new ActualizarEmailUsuarioService(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                verificarEmailExistentePort,
                publicarEventoDominioPort);

        usuario = UsuarioServiceTestFactory.crearUsuario();
    }

    @Test
    void debeActualizarEmailYPublicarEvento() {

        final var command = new ActualizarEmailUsuarioCommand(
                usuario.getId(), "nuevo@example.com");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(verificarEmailExistentePort.existePorEmail(
                new Email("nuevo@example.com")))
                .thenReturn(false);

        when(guardarUsuarioPort.guardar(any(UsuarioModel.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        assertDoesNotThrow(() -> service.actualizarEmail(command));

        verify(guardarUsuarioPort).guardar(argThat(actualizado ->
                actualizado.getEmail().value().equals("nuevo@example.com")));

        verify(publicarEventoDominioPort).publicar(
                any(UsuarioEmailActualizadoDomainEvent.class));
    }

    @Test
    void debeLanzarExcepcionCuandoEmailYaExiste() {

        final var command = new ActualizarEmailUsuarioCommand(
                usuario.getId(), "duplicado@example.com");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        when(verificarEmailExistentePort.existePorEmail(
                new Email("duplicado@example.com")))
                .thenReturn(true);

        assertThrows(
                EmailDuplicadoException.class,
                () -> service.actualizarEmail(command));

        verify(guardarUsuarioPort, never()).guardar(any());
        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void debeLanzarExcepcionCuandoUsuarioNoExiste() {

        final var command = new ActualizarEmailUsuarioCommand(
                usuario.getId(), "nuevo@example.com");

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.empty());

        assertThrows(
                UsuarioNoEncontradoException.class,
                () -> service.actualizarEmail(command));

        verifyNoInteractions(
                guardarUsuarioPort,
                verificarEmailExistentePort,
                publicarEventoDominioPort);
    }

    @Test
    void noDebeActualizarCuandoEmailEsElMismo() {

        final var command = new ActualizarEmailUsuarioCommand(
                usuario.getId(), usuario.getEmail().value());

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        assertDoesNotThrow(() -> service.actualizarEmail(command));

        verify(verificarEmailExistentePort, never())
                .existePorEmail(any(Email.class));

        verify(guardarUsuarioPort, never()).guardar(any());

        verifyNoInteractions(publicarEventoDominioPort);
    }

    @Test
    void debeRechazarComandoNulo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.actualizarEmail(null));

        verifyNoInteractions(
                buscarUsuarioPorIdPort,
                guardarUsuarioPort,
                verificarEmailExistentePort,
                publicarEventoDominioPort);
    }
}