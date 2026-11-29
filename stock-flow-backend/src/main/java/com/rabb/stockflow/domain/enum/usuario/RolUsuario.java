
package com.rabb.stockflow.domain.enums.usuario;

import com.rabb.stockflow.domain.exception.usuario.RolNoPermitidoException;

public enum RolUsuario {

    ADMIN,
    INVENTORY_MANAGER,
    EMPLOYEE,
    INVENTORY_AUDITOR,
    VIEWER;

    public static RolUsuario fromString(final String value) {
        if (value == null) {
            throw RolNoPermitidoException.becauseRoleIsNotAllowed();
        }

        for (final RolUsuario rol : values()) {
            if (rol.name().equalsIgnoreCase(value.trim())) {
                return rol;
            }
        }

        throw RolNoPermitidoException.becauseRoleIsNotAllowed();
    }
}
