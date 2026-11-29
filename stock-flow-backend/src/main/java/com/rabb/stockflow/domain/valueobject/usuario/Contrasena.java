
package com.rabb.stockflow.domain.valueobject.usuario;

import at.favre.lib.crypto.bcrypt.BCrypt;
import com.rabb.stockflow.domain.exception.usuario.ContrasenaVaciaException;
import com.rabb.stockflow.domain.exception.usuario.ContrasenaInvalidaException;

import java.util.Objects;

public final class Contrasena {

    private static final int MINIMUM_LENGTH = 8;
    private static final int BCRYPT_COST = 12;

    private final String value;

    private Contrasena(final String value) {
        this.value = value;
    }

    /**
     * Crea una Contrasena desde texto plano:
     * valida y aplica hash BCrypt.
     * Usar cuando el usuario crea o cambia su contraseña.
     */
    public static Contrasena fromPlainText(final String plainText) {

        final String normalizedValue =
                Objects.requireNonNull(plainText, "Password cannot be null").trim();

        validateNotEmpty(normalizedValue);
        validateMinimumLength(normalizedValue);

        final String hash = BCrypt.withDefaults()
                .hashToString(BCRYPT_COST, normalizedValue.toCharArray());

        return new Contrasena(hash);
    }

    /**
     * Crea una Contrasena desde un hash almacenado.
     * No vuelve a validar ni a generar el hash.
     */
    public static Contrasena fromHash(final String hash) {

        Objects.requireNonNull(hash, "Password hash cannot be null");

        return new Contrasena(hash);
    }

    /**
     * Verifica una contraseña en texto plano
     * contra el hash BCrypt almacenado.
     */
    public boolean verifyPlain(final String plainText) {

        final String normalizedPlain =
                Objects.requireNonNull(plainText, "Plain password cannot be null").trim();

        final BCrypt.Result result =
                BCrypt.verifyer().verify(normalizedPlain.toCharArray(), value);

        return result.verified;
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }

        if (!(other instanceof Contrasena contrasena)) {
            return false;
        }

        return Objects.equals(value, contrasena.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    private static void validateNotEmpty(final String normalizedValue) {
        if (normalizedValue.isEmpty()) {
            throw ContrasenaVaciaException.becausePasswordIsEmpty();
        }
    }

    private static void validateMinimumLength(final String normalizedValue) {
        if (normalizedValue.length() < MINIMUM_LENGTH) {
            throw ContrasenaInvalidaException.becausePasswordIsInvalid();
        }
    }
}
