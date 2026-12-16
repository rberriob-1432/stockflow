package com.rabb.stockflow.infrastructure.adapter.output.persistence.user.mapper;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.*;
import com.rabb.stockflow.infrastructure.adapter.output.persistence.user.entity.UsuarioJpaEntity;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class UsuarioPersistenceMapperTest {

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

    // DOMINIO A JPA

    @Test
    void toEntity_deberiaConvertirUsuarioModelAUsuarioJpaEntity() {
        UsuarioModel usuario = usuarioModel();

        UsuarioJpaEntity resultado =
                UsuarioPersistenceMapper.toEntity(usuario);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(USER_ID);
        assertThat(resultado.getCedula()).isEqualTo("123456789");
        assertThat(resultado.getNombreCompleto()).isEqualTo("Juan Perez");
        assertThat(resultado.getEmail()).isEqualTo("juan@example.com");
        assertThat(resultado.getContrasena()).isEqualTo(PASSWORD_HASH);
        assertThat(resultado.getTelefono()).isEqualTo("+573001234567");
        assertThat(resultado.getRol()).isEqualTo(RolUsuario.ADMIN);
        assertThat(resultado.getEstado()).isEqualTo(EstadoUsuario.ACTIVO);
        assertThat(resultado.getCreatedAt()).isEqualTo(CREATED_AT);
        assertThat(resultado.getUpdatedAt()).isEqualTo(UPDATED_AT);
    }

    // JPA A DOMINIO

    @Test
    void toDomain_deberiaConvertirUsuarioJpaEntityAUsuarioModel() {
        UsuarioJpaEntity entity = usuarioEntity();

        UsuarioModel resultado =
                UsuarioPersistenceMapper.toDomain(entity);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getId()).isEqualTo(USER_ID);
        assertThat(resultado.getCedula().value()).isEqualTo("123456789");
        assertThat(resultado.getNombreCompleto().value()).isEqualTo("Juan Perez");
        assertThat(resultado.getEmail().value()).isEqualTo("juan@example.com");
        assertThat(resultado.getContrasena().value()).isEqualTo(PASSWORD_HASH);
        assertThat(resultado.getTelefono().value()).isEqualTo("+573001234567");
        assertThat(resultado.getRol()).isEqualTo(RolUsuario.ADMIN);
        assertThat(resultado.getEstado()).isEqualTo(EstadoUsuario.ACTIVO);
        assertThat(resultado.getCreatedAt()).isEqualTo(CREATED_AT);
        assertThat(resultado.getUpdatedAt()).isEqualTo(UPDATED_AT);
    }

    // CONSISTENCIA DE CONVERSION

    @Test
    void conversionCompleta_deberiaMantenerLosDatosDelUsuario() {
        UsuarioModel original = usuarioModel();

        UsuarioJpaEntity entity =
                UsuarioPersistenceMapper.toEntity(original);

        UsuarioModel resultado =
                UsuarioPersistenceMapper.toDomain(entity);

        assertThat(resultado).usingRecursiveComparison()
                .isEqualTo(original);
    }
}
