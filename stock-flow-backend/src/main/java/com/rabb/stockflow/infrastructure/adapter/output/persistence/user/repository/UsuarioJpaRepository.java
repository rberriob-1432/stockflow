package com.rabb.stockflow.infrastructure.adapter.output.persistence.user.repository;
import com.rabb.stockflow.infrastructure.adapter.output.persistence.user.entity.UsuarioJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UsuarioJpaRepository
        extends JpaRepository<UsuarioJpaEntity, UUID> {

    Optional<UsuarioJpaEntity> findByCedula(String cedula);

    Optional<UsuarioJpaEntity> findByEmail(String email);

    boolean existsByCedula(String cedula);

    boolean existsByEmail(String email);
}
