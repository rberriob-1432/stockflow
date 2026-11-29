
package com.rabb.stockflow.domain.valueobject.usuario;

import com.rabb.stockflow.domain.exception.usuario.NombreCompletoVacioException;

public record NombreCompleto(String value) {

    public NombreCompleto {
        if (value == null) {
            throw NombreCompletoVacioException.becauseNombreCompletoIsEmpty();
        }

        final String normalizedValue = value.trim();

        validateNotEmpty(normalizedValue);

        value = normalizedValue;
    }

    private static void validateNotEmpty(final String value) {
        if (value.isEmpty()) {
            throw NombreCompletoVacioException.becauseNombreCompletoIsEmpty();
        }
    }

    @Override
    public String toString() {
        return value;
    }
}
