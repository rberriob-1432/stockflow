package com.rabb.stockflow.infrastructure.adapter.input.apirest.advice.user;
import com.rabb.stockflow.application.exception.OperacionNoPermitidaException;
import com.rabb.stockflow.application.exception.RecursoNoDisponibleException;
import com.rabb.stockflow.application.exception.SolicitudInvalidaException;
import com.rabb.stockflow.domain.exception.usuario.*;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.bind.annotation.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class UsuarioControllerAdviceTest {

    private MockMvc mockMvc;
    private LocalValidatorFactoryBean validator;

    @BeforeEach
    void setUp() {
        validator = new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders
                .standaloneSetup(new TestController())
                .setControllerAdvice(new UsuarioControllerAdvice())
                .setValidator(validator)
                .build();
    }

    @Test
    void shouldReturn404WhenUserDoesNotExist() throws Exception {
        mockMvc.perform(get("/test/not-found"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Not Found"))
                .andExpect(jsonPath("$.detail")
                        .value("El usuario solicitado no existe."))
                .andExpect(jsonPath("$.path").value("/test/not-found"))
                .andExpect(jsonPath("$.timestamp").exists());
    }

    @Test
    void shouldReturn409WhenUserAlreadyExists() throws Exception {
        mockMvc.perform(get("/test/duplicate"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void shouldReturn409WhenOperationIsNotAllowed() throws Exception {
        mockMvc.perform(get("/test/operation-not-allowed"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status").value(409));
    }

    @Test
    void shouldReturn401WhenCredentialsAreInvalid() throws Exception {
        mockMvc.perform(get("/test/unauthorized"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401));
    }

    @Test
    void shouldReturn403WhenUserIsInactive() throws Exception {
        mockMvc.perform(get("/test/inactive"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.status").value(403));
    }

    @Test
    void shouldReturn403WhenRoleIsNotAllowed() throws Exception {
        mockMvc.perform(get("/test/forbidden-role"))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.status").value(403));
    }

    @Test
    void shouldReturn503WhenResourceIsUnavailable() throws Exception {
        mockMvc.perform(get("/test/unavailable"))
                .andExpect(status().isServiceUnavailable())
                .andExpect(jsonPath("$.status").value(503));
    }

    @Test
    void shouldReturn400WhenRequestIsInvalid() throws Exception {
        mockMvc.perform(get("/test/invalid-request"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void shouldReturn400WhenDomainExceptionOccurs() throws Exception {
        mockMvc.perform(get("/test/domain-error"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void shouldReturn400WhenValidationFails() throws Exception {
        mockMvc.perform(post("/test/validation")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "nombre": ""
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errors").isArray())
                .andExpect(jsonPath("$.errors[0]").exists());
    }

    @Test
    void shouldReturn400WhenConstraintViolationOccurs() throws Exception {
        mockMvc.perform(get("/test/constraint-violation"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    void shouldReturn400WhenJsonIsMalformed() throws Exception {
        mockMvc.perform(post("/test/json")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{invalid-json"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.detail")
                        .value("El cuerpo de la solicitud está vacío o tiene un formato incorrecto."));
    }

    @RestController
    @RequestMapping("/test")
    static class TestController {

        @GetMapping("/not-found")
        void notFound() {
            throw UsuarioNoEncontradoException.becauseUsuarioDoesNotExist();
        }

        @GetMapping("/duplicate")
        void duplicate() {
            throw UsuarioDuplicadoException.becauseUserAlreadyExists();
        }

        @GetMapping("/operation-not-allowed")
        void operationNotAllowed() {
            throw OperacionNoPermitidaException
                    .becauseOperationIsNotAllowed("desactivar usuario");
        }

        @GetMapping("/unauthorized")
        void unauthorized() {
            throw CredencialesInvalidasException
                    .becauseCredentialsAreInvalid();
        }

        @GetMapping("/inactive")
        void inactive() {
            throw UsuarioInactivoException.becauseUsuarioIsInactive();
        }

        @GetMapping("/forbidden-role")
        void forbiddenRole() {
            throw RolNoPermitidoException.becauseRoleIsNotAllowed();
        }

        @GetMapping("/unavailable")
        void unavailable() {
            throw RecursoNoDisponibleException
                    .becauseResourceIsUnavailable(
                            "correo electrónico",
                            new RuntimeException("Connection error")
                    );
        }

        @GetMapping("/invalid-request")
        void invalidRequest() {
            throw SolicitudInvalidaException
                    .becauseRequestIsInvalid("datos incompletos");
        }

        @GetMapping("/domain-error")
        void domainError() {
            throw EstadoUsuarioInvalidoException.becauseValueIsInvalid();
        }

        @PostMapping("/validation")
        void validation(@Valid @RequestBody TestRequest request) {
        }

        @GetMapping("/constraint-violation")
        void constraintViolation() {
            throw new ConstraintViolationException(
                    "Parámetro inválido",
                    java.util.Set.of()
            );
        }

        @PostMapping("/json")
        void json(@RequestBody TestRequest request) {
        }
    }

    record TestRequest(
            @NotBlank(message = "El nombre no puede estar vacío")
            String nombre
    ) {
    }
}
