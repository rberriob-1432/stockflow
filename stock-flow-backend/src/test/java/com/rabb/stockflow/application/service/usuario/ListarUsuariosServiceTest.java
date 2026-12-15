package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.out.usuario.persistence.ListarUsuariosPort;
import com.rabb.stockflow.domain.model.UsuarioModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ListarUsuariosServiceTest {

    private ListarUsuariosPort listarUsuariosPort;
    private ListarUsuariosService service;

    @BeforeEach
    void setUp() {
        listarUsuariosPort = mock(ListarUsuariosPort.class);
        service = new ListarUsuariosService(listarUsuariosPort);
    }

    @Test
    void debeListarTodosLosUsuarios() {

        final List<UsuarioModel> usuarios = List.of(
                UsuarioServiceTestFactory.crearUsuario(),
                UsuarioServiceTestFactory.crearUsuario());

        when(listarUsuariosPort.listarTodos())
                .thenReturn(usuarios);

        final List<UsuarioModel> resultado = service.listarTodos();

        assertEquals(2, resultado.size());
        assertEquals(usuarios, resultado);

        verify(listarUsuariosPort).listarTodos();
    }

    @Test
    void debeRetornarListaVaciaCuandoNoHayUsuarios() {

        when(listarUsuariosPort.listarTodos())
                .thenReturn(List.of());

        final List<UsuarioModel> resultado = service.listarTodos();

        assertTrue(resultado.isEmpty());

        verify(listarUsuariosPort).listarTodos();
    }

    @Test
    void debeRetornarListaInmutable() {

        when(listarUsuariosPort.listarTodos())
                .thenReturn(List.of(UsuarioServiceTestFactory.crearUsuario()));

        final List<UsuarioModel> resultado = service.listarTodos();

        assertThrows(
                UnsupportedOperationException.class,
                () -> resultado.add(UsuarioServiceTestFactory.crearUsuario()));
    }
}