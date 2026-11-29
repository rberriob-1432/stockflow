
package com.rabb.stockflow.domain.valueobject.usuario;

import com.rabb.stockflow.domain.exception.usuario.CedulaVaciaException;
import com.rabb.stockflow.domain.exception.usuario.CedulaInvalidaException;

import java.util.regex.Pattern;

public record Cedula(String value) {

    private static final Pattern DIGITS_PATTERN =
            Pattern.compile("\\d+");

    public Cedula {
        if (value == null) {
            throw CedulaVaciaException.becauseCedulaIsEmpty();
        }

        final String normalizedValue = value.trim();

        validateNotEmpty(normalizedValue);
        validateFormat(normalizedValue);

        value = normalizedValue;
    }

    private static void validateNotEmpty(final String value) {
        if (value.isEmpty()) {
            throw CedulaVaciaException.becauseCedulaIsEmpty();
        }
    }

    private static void validateFormat(final String value) {
        if (!DIGITS_PATTERN.matcher(value).matches()) {
            throw CedulaInvalidaException.becauseValueIsInvalid();
        }
    }

    @Override
    public String toString() {
        return value;
    }
}
