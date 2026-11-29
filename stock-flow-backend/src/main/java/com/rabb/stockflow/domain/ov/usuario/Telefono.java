
package com.rabb.stockflow.domain.valueobject.usuario;

import com.rabb.stockflow.domain.exception.usuario.TelefonoVacioException;
import com.rabb.stockflow.domain.exception.usuario.TelefonoInvalidoException;

import java.util.regex.Pattern;

public record Telefono(String value) {

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\+?[1-9]\\d{6,14}$");

    public Telefono {
        if (value == null) {
            throw TelefonoVacioException.becausePhoneIsEmpty();
        }

        final String normalizedValue = value.trim();

        validateNotEmpty(normalizedValue);
        validateFormat(normalizedValue);

        value = normalizedValue;
    }

    private static void validateNotEmpty(final String value) {
        if (value.isEmpty()) {
            throw TelefonoVacioException.becausePhoneIsEmpty();
        }
    }

    private static void validateFormat(final String value) {
        if (!PHONE_PATTERN.matcher(value).matches()) {
            throw TelefonoInvalidoException.becauseValueIsInvalid();
        }
    }

    @Override
    public String toString() {
        return value;
    }
}
