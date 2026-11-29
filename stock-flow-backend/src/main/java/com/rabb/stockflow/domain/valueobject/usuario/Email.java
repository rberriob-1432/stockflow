
package com.rabb.stockflow.domain.valueobject.usuario;

import com.rabb.stockflow.domain.exception.usuario.EmailVacioException;
import com.rabb.stockflow.domain.exception.usuario.EmailInvalidoException;

import java.util.regex.Pattern;

public record Email(String value) {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public Email {
        if (value == null) {
            throw EmailVacioException.becauseEmailIsEmpty();
        }

        final String normalizedValue = value.trim().toLowerCase();

        validateNotEmpty(normalizedValue);
        validateFormat(normalizedValue);

        value = normalizedValue;
    }

    private static void validateNotEmpty(final String value) {
        if (value.isEmpty()) {
            throw EmailVacioException.becauseEmailIsEmpty();
        }
    }

    private static void validateFormat(final String value) {
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw EmailInvalidoException.becauseEmailIsInvalid();
        }
    }

    @Override
    public String toString() {
        return value;
    }
}
