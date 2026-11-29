package com.rabb.stockflow.application.service.dto.command.usuario;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import java.util.Set;

import jakarta.validation.ConstraintViolation;

abstract class CommandValidationTestSupport {

    private static final ValidatorFactory FACTORY =
            Validation.buildDefaultValidatorFactory();

    protected static final Validator VALIDATOR = FACTORY.getValidator();

    protected <T> Set<ConstraintViolation<T>> validate(final T command) {
        return VALIDATOR.validate(command);
    }
}