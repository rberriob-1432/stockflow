package com.rabb.stockflow.infrastructure.adapter.output.persistence.user.mapper;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.*;
import com.rabb.stockflow.infrastructure.adapter.output.persistence.user.entity.UsuarioJpaEntity;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UsuarioPersistenceMapper {

    public UsuarioJpaEntity toEntity(final UsuarioModel usuario) {
        return new UsuarioJpaEntity(
                usuario.getId(),
                usuario.getCedula().value(),
                usuario.getNombreCompleto().value(),
                usuario.getEmail().value(),
                usuario.getContrasena().value(),
                usuario.getTelefono().value(),
                usuario.getRol(),
                usuario.getEstado(),
                usuario.getCreatedAt(),
                usuario.getUpdatedAt()
        );
    }

    public UsuarioModel toDomain(final UsuarioJpaEntity entity) {
        return UsuarioModel.create(
                entity.getId(),
                new Cedula(entity.getCedula()),
                new NombreCompleto(entity.getNombreCompleto()),
                new Email(entity.getEmail()),
                Contrasena.fromHash(entity.getContrasena()),
                new Telefono(entity.getTelefono()),
                entity.getRol(),
                entity.getEstado(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
