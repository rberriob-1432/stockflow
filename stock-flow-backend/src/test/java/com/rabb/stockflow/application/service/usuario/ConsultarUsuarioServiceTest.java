package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.domain.model.UsuarioModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ConsultarUsuarioServiceTest {

    private BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private ConsultarUsuarioService service;
    private UsuarioModel usuario;

    @BeforeEach
    void setUp() {
        buscarUsuarioPorIdPort = mock(BuscarUsuarioPorIdPort.class);
        service = new ConsultarUsuarioService(buscarUsuarioPorIdPort);
        usuario = UsuarioServiceTestFactory.crearUsuario();
    }

    @Test
    void debeConsultarUsuarioCuandoExiste() {

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.of(usuario));

        final var resultado = service.consultarPorId(usuario.getId());

        assertTrue(resultado.isPresent());
        assertEquals(usuario.getId(), resultado.get().getId());

        verify(buscarUsuarioPorIdPort).buscarPorId(usuario.getId());
    }

    @Test
    void debeRetornarOptionalVacioCuandoUsuarioNoExiste() {

        when(buscarUsuarioPorIdPort.buscarPorId(usuario.getId()))
                .thenReturn(Optional.empty());

        final var resultado = service.consultarPorId(usuario.getId());

        assertTrue(resultado.isEmpty());

        verify(buscarUsuarioPorIdPort).buscarPorId(usuario.getId());
    }

    @Test
    void debeRechazarIdNulo() {

        assertThrows(
                IllegalArgumentException.class,
                () -> service.consultarPorId(null));

        verifyNoInteractions(buscarUsuarioPorIdPort);
    }
}