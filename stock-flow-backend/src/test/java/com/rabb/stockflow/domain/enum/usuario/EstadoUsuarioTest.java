
package com.rabb.stockflow.domain.enums.usuario;

import com.rabb.stockflow.domain.exception.usuario.EstadoUsuarioInvalidoException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EstadoUsuarioTest {

    @Test
    void shouldReturnEstadoWhenValueIsValid() {
        assertEquals(EstadoUsuario.ACTIVO, EstadoUsuario.fromString("ACTIVO"));
    }

    @Test
    void shouldReturnEstadoWhenValueContainsLowercaseLetters() {
        assertEquals(EstadoUsuario.ACTIVO, EstadoUsuario.fromString("activo"));
    }

    @Test
    void shouldReturnEstadoWhenValueContainsWhitespace() {
        assertEquals(EstadoUsuario.ACTIVO, EstadoUsuario.fromString(" ACTIVO "));
    }

    @Test
    void shouldReturnAllAvailableStates() {
        assertArrayEquals(
                new EstadoUsuario[]{
                        EstadoUsuario.PENDIENTE,
                        EstadoUsuario.ACTIVO,
                        EstadoUsuario.INACTIVO,
                        EstadoUsuario.BLOQUEADO
                },
                EstadoUsuario.values()
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsNull() {
        assertThrows(
                EstadoUsuarioInvalidoException.class,
                () -> EstadoUsuario.fromString(null)
        );
    }

    @Test
    void shouldThrowExceptionWhenValueDoesNotExist() {
        assertThrows(
                EstadoUsuarioInvalidoException.class,
                () -> EstadoUsuario.fromString("ELIMINADO")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsEmpty() {
        assertThrows(
                EstadoUsuarioInvalidoException.class,
                () -> EstadoUsuario.fromString("")
        );
    }
}
