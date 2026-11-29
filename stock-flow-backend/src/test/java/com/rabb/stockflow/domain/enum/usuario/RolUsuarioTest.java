
package com.rabb.stockflow.domain.enums.usuario;

import com.rabb.stockflow.domain.exception.usuario.RolNoPermitidoException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RolUsuarioTest {

    @Test
    void shouldReturnRoleWhenValueIsValid() {
        assertEquals(RolUsuario.ADMIN, RolUsuario.fromString("ADMIN"));
    }

    @Test
    void shouldReturnRoleWhenValueContainsLowercaseLetters() {
        assertEquals(RolUsuario.EMPLOYEE, RolUsuario.fromString("employee"));
    }

    @Test
    void shouldReturnRoleWhenValueContainsWhitespace() {
        assertEquals(
                RolUsuario.INVENTORY_MANAGER,
                RolUsuario.fromString(" INVENTORY_MANAGER ")
        );
    }

    @Test
    void shouldReturnAllAvailableRoles() {
        assertArrayEquals(
                new RolUsuario[]{
                        RolUsuario.ADMIN,
                        RolUsuario.INVENTORY_MANAGER,
                        RolUsuario.EMPLOYEE,
                        RolUsuario.INVENTORY_AUDITOR,
                        RolUsuario.VIEWER
                },
                RolUsuario.values()
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsNull() {
        assertThrows(
                RolNoPermitidoException.class,
                () -> RolUsuario.fromString(null)
        );
    }

    @Test
    void shouldThrowExceptionWhenValueDoesNotExist() {
        assertThrows(
                RolNoPermitidoException.class,
                () -> RolUsuario.fromString("SUPER_ADMIN")
        );
    }

    @Test
    void shouldThrowExceptionWhenValueIsEmpty() {
        assertThrows(
                RolNoPermitidoException.class,
                () -> RolUsuario.fromString("")
        );
    }
}
