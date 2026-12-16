package com.rabb.stockflow.infrastructure.adapter.input.apirest.advice.user;
import com.rabb.stockflow.application.exception.OperacionNoPermitidaException;
import com.rabb.stockflow.application.exception.RecursoNoDisponibleException;
import com.rabb.stockflow.application.exception.SolicitudInvalidaException;
import com.rabb.stockflow.domain.exception.DomainException;
import com.rabb.stockflow.domain.exception.usuario.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class UsuarioControllerAdvice {

    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ProblemDetail handleNotFound(
            final UsuarioNoEncontradoException exception,
            final HttpServletRequest request) {

        return buildProblem(
                HttpStatus.NOT_FOUND,
                exception.getMessage(),
                request
        );
    }

    @ExceptionHandler({
            UsuarioDuplicadoException.class,
            EmailDuplicadoException.class,
            CedulaDuplicadaException.class,
            UltimoAdministradorException.class,
            OperacionNoPermitidaException.class
    })
    public ProblemDetail handleConflict(
            final RuntimeException exception,
            final HttpServletRequest request) {

        return buildProblem(
                HttpStatus.CONFLICT,
                exception.getMessage(),
                request
        );
    }

    @ExceptionHandler(CredencialesInvalidasException.class)
    public ProblemDetail handleUnauthorized(
            final CredencialesInvalidasException exception,
            final HttpServletRequest request) {

        return buildProblem(
                HttpStatus.UNAUTHORIZED,
                exception.getMessage(),
                request
        );
    }

    @ExceptionHandler({
            UsuarioInactivoException.class,
            RolNoPermitidoException.class
    })
    public ProblemDetail handleForbidden(
            final DomainException exception,
            final HttpServletRequest request) {

        return buildProblem(
                HttpStatus.FORBIDDEN,
                exception.getMessage(),
                request
        );
    }

    @ExceptionHandler(RecursoNoDisponibleException.class)
    public ProblemDetail handleUnavailable(
            final RecursoNoDisponibleException exception,
            final HttpServletRequest request) {

        return buildProblem(
                HttpStatus.SERVICE_UNAVAILABLE,
                exception.getMessage(),
                request
        );
    }

    @ExceptionHandler(SolicitudInvalidaException.class)
    public ProblemDetail handleInvalidRequest(
            final SolicitudInvalidaException exception,
            final HttpServletRequest request) {

        return buildProblem(
                HttpStatus.BAD_REQUEST,
                exception.getMessage(),
                request
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(
            final MethodArgumentNotValidException exception,
            final HttpServletRequest request) {

        ProblemDetail problem = buildProblem(
                HttpStatus.BAD_REQUEST,
                "La solicitud contiene campos inválidos.",
                request
        );

        List<String> errors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();

        problem.setProperty("errors", errors);

        return problem;
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ProblemDetail handleConstraintViolation(
            final ConstraintViolationException exception,
            final HttpServletRequest request) {

        List<String> errors = exception.getConstraintViolations()
                .stream()
                .map(error -> error.getPropertyPath() + ": " + error.getMessage())
                .toList();

        ProblemDetail problem = buildProblem(
                HttpStatus.BAD_REQUEST,
                "La solicitud contiene parámetros inválidos.",
                request
        );

        problem.setProperty("errors", errors);

        return problem;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail handleUnreadableMessage(
            final HttpMessageNotReadableException exception,
            final HttpServletRequest request) {

        return buildProblem(
                HttpStatus.BAD_REQUEST,
                "El cuerpo de la solicitud está vacío o tiene un formato incorrecto.",
                request
        );
    }

    @ExceptionHandler(DomainException.class)
    public ProblemDetail handleDomainException(
            final DomainException exception,
            final HttpServletRequest request) {

        return buildProblem(
                HttpStatus.BAD_REQUEST,
                exception.getMessage(),
                request
        );
    }

    private ProblemDetail buildProblem(
            final HttpStatus status,
            final String message,
            final HttpServletRequest request) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                status,
                message
        );

        problem.setTitle(status.getReasonPhrase());
        problem.setProperty("timestamp", Instant.now());
        problem.setProperty("path", request.getRequestURI());

        return problem;
    }
}
