
package com.rabb.stockflow.domain.valueobject.usuario;

import com.rabb.stockflow.domain.exception.usuario.TelefonoInvalidoException;
import com.rabb.stockflow.domain.exception.usuario.TelefonoVacioException;
import java.util.Objects;
import java.util.regex.Pattern;

public final class Telefono {

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\+?[0-9]{7,15}$");

    private final String value;

    public Telefono(final String value) {
        if (value == null || value.isBlank()) {
            throw TelefonoVacioException.becausePhoneIsEmpty();
        }

        final String normalizedValue = value.trim();

        if (!PHONE_PATTERN.matcher(normalizedValue).matches()) {
            throw TelefonoInvalidoException.becausePhoneIsInvalid();
        }

        this.value = normalizedValue;
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Telefono that)) {
            return false;
        }

        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}
