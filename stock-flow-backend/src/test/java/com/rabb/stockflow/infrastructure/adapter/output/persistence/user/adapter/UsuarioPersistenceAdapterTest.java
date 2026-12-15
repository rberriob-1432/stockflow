package com.rabb.stockflow.infrastructure.adapter.output.persistence.user.adapter;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.*;
import com.rabb.stockflow.infrastructure.adapter.output.persistence.user.entity.UsuarioJpaEntity;
import com.rabb.stockflow.infrastructure.adapter.output.persistence.user.repository.UsuarioJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioPersistenceAdapterTest {

    @Mock
    private UsuarioJpaRepository repository;

    @InjectMocks
    private UsuarioPersistenceAdapter adapter;

    private static final UUID USER_ID =
            UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

    private static final Instant CREATED_AT =
            Instant.parse("2026-01-01T10:00:00Z");

    private static final Instant UPDATED_AT =
            Instant.parse("2026-01-02T10:00:00Z");

    private static final String PASSWORD_HASH =
            "$2a$12$12345678901234567890123456789012345678901234567890123";

    private UsuarioModel usuarioModel() {
        return UsuarioModel.create(
                USER_ID,
                new Cedula("123456789"),
                new NombreCompleto("Juan Perez"),
                new Email("juan@example.com"),
                Contrasena.fromHash(PASSWORD_HASH),
                new Telefono("+573001234567"),
                RolUsuario.ADMIN,
                EstadoUsuario.ACTIVO,
                CREATED_AT,
                UPDATED_AT
        );
    }

    private UsuarioJpaEntity usuarioEntity() {
        return new UsuarioJpaEntity(
                USER_ID,
                "123456789",
                "Juan Perez",
                "juan@example.com",
                PASSWORD_HASH,
                "+573001234567",
                RolUsuario.ADMIN,
                EstadoUsuario.ACTIVO,
                CREATED_AT,
                UPDATED_AT
        );
    }


    @Test
    void guardar_deberiaGuardarYDevolverUsuario() {
        UsuarioModel usuario = usuarioModel();
        UsuarioJpaEntity entity = usuarioEntity();

        when(repository.save(any(UsuarioJpaEntity.class)))
                .thenReturn(entity);

        UsuarioModel resultado = adapter.guardar(usuario);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(USER_ID);
        assertThat(resultado.getCedula().value()).isEqualTo("123456789");
        assertThat(resultado.getEmail().value())
                .isEqualTo("juan@example.com");

        verify(repository).save(any(UsuarioJpaEntity.class));
    }


    @Test
    void buscarPorId_deberiaDevolverUsuarioCuandoExiste() {
        when(repository.findById(USER_ID))
                .thenReturn(Optional.of(usuarioEntity()));

        Optional<UsuarioModel> resultado = adapter.buscarPorId(USER_ID);

        assertThat(resultado).isPresent();
        assertThat(resultado.get().getId()).isEqualTo(USER_ID);
    }

    @Test
    void buscarPorId_deberiaDevolverVacioCuandoNoExiste() {
        when(repository.findById(USER_ID))
                .thenReturn(Optional.empty());

        Optional<UsuarioModel> resultado = adapter.buscarPorId(USER_ID);

        assertThat(resultado).isEmpty();
    }



    @Test
    void buscarPorCedula_deberiaDevolverUsuarioCuandoExiste() {
        Cedula cedula = new Cedula("123456789");

        when(repository.findByCedula(cedula.value()))
                .thenReturn(Optional.of(usuarioEntity()));

        Optional<UsuarioModel> resultado =
                adapter.buscarPorCedula(cedula);

        assertThat(resultado).isPresent();
        assertThat(resultado.get().getCedula()).isEqualTo(cedula);
    }

    @Test
    void buscarPorCedula_deberiaDevolverVacioCuandoNoExiste() {
        Cedula cedula = new Cedula("123456789");

        when(repository.findByCedula(cedula.value()))
                .thenReturn(Optional.empty());

        Optional<UsuarioModel> resultado =
                adapter.buscarPorCedula(cedula);

        assertThat(resultado).isEmpty();
    }



    @Test
    void buscarPorEmail_deberiaDevolverUsuarioCuandoExiste() {
        Email email = new Email("juan@example.com");

        when(repository.findByEmail(email.value()))
                .thenReturn(Optional.of(usuarioEntity()));

        Optional<UsuarioModel> resultado =
                adapter.buscarPorEmail(email);

        assertThat(resultado).isPresent();
        assertThat(resultado.get().getEmail()).isEqualTo(email);
    }

    @Test
    void buscarPorEmail_deberiaDevolverVacioCuandoNoExiste() {
        Email email = new Email("juan@example.com");

        when(repository.findByEmail(email.value()))
                .thenReturn(Optional.empty());

        Optional<UsuarioModel> resultado =
                adapter.buscarPorEmail(email);

        assertThat(resultado).isEmpty();
    }



    @Test
    void listarTodos_deberiaDevolverUsuarios() {
        when(repository.findAll())
                .thenReturn(List.of(usuarioEntity()));

        List<UsuarioModel> resultado = adapter.listarTodos();

        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getId()).isEqualTo(USER_ID);
    }

    @Test
    void listarTodos_deberiaDevolverListaVaciaCuandoNoHayUsuarios() {
        when(repository.findAll())
                .thenReturn(List.of());

        List<UsuarioModel> resultado = adapter.listarTodos();

        assertThat(resultado).isEmpty();
    }

    @Test
    void existePorCedula_deberiaDevolverTrueCuandoExiste() {
        Cedula cedula = new Cedula("123456789");

        when(repository.existsByCedula(cedula.value()))
                .thenReturn(true);

        boolean resultado = adapter.existePorCedula(cedula);

        assertThat(resultado).isTrue();
    }

    @Test
    void existePorCedula_deberiaDevolverFalseCuandoNoExiste() {
        Cedula cedula = new Cedula("123456789");

        when(repository.existsByCedula(cedula.value()))
                .thenReturn(false);

        boolean resultado = adapter.existePorCedula(cedula);

        assertThat(resultado).isFalse();
    }



    @Test
    void existePorEmail_deberiaDevolverTrueCuandoExiste() {
        Email email = new Email("juan@example.com");

        when(repository.existsByEmail(email.value()))
                .thenReturn(true);

        boolean resultado = adapter.existePorEmail(email);

        assertThat(resultado).isTrue();
    }

    @Test
    void existePorEmail_deberiaDevolverFalseCuandoNoExiste() {
        Email email = new Email("juan@example.com");

        when(repository.existsByEmail(email.value()))
                .thenReturn(false);

        boolean resultado = adapter.existePorEmail(email);

        assertThat(resultado).isFalse();
    }
}
