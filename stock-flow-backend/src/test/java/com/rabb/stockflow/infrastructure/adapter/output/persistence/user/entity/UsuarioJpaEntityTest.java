package com.rabb.stockflow.infrastructure.adapter.output.persistence.user.entity;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class UsuarioJpaEntityTest {

    private static final UUID USER_ID =
            UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

    private static final Instant CREATED_AT =
            Instant.parse("2026-01-01T10:00:00Z");

    private static final Instant UPDATED_AT =
            Instant.parse("2026-01-02T10:00:00Z");

    private static final String PASSWORD_HASH =
            "$2a$12$12345678901234567890123456789012345678901234567890123";

    @Test
    void constructor_deberiaAsignarTodosLosAtributos() {

        UsuarioJpaEntity entity = new UsuarioJpaEntity(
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

        assertThat(entity.getId()).isEqualTo(USER_ID);
        assertThat(entity.getCedula()).isEqualTo("123456789");
        assertThat(entity.getNombreCompleto()).isEqualTo("Juan Perez");
        assertThat(entity.getEmail()).isEqualTo("juan@example.com");
        assertThat(entity.getContrasena()).isEqualTo(PASSWORD_HASH);
        assertThat(entity.getTelefono()).isEqualTo("+573001234567");
        assertThat(entity.getRol()).isEqualTo(RolUsuario.ADMIN);
        assertThat(entity.getEstado()).isEqualTo(EstadoUsuario.ACTIVO);
        assertThat(entity.getCreatedAt()).isEqualTo(CREATED_AT);
        assertThat(entity.getUpdatedAt()).isEqualTo(UPDATED_AT);
    }

    @Test
    void constructor_deberiaMantenerLosValoresDeFecha() {

        UsuarioJpaEntity entity = new UsuarioJpaEntity(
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

        assertThat(entity.getCreatedAt()).isEqualTo(CREATED_AT);
        assertThat(entity.getUpdatedAt()).isEqualTo(UPDATED_AT);
    }
}
