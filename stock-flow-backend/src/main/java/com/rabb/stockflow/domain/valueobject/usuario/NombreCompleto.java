
package com.rabb.stockflow.domain.valueobject.usuario;
import com.rabb.stockflow.domain.exception.usuario.NombreCompletoVacioException;
import java.util.Objects;

public final class NombreCompleto {

    private final String value;

    public NombreCompleto(final String value) {
        if (value == null || value.isBlank()) {
            throw NombreCompletoVacioException.becauseNameIsEmpty();
        }

        this.value = value.trim();
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof NombreCompleto that)) {
            return false;
        }

        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
