package com.rabb.stockflow.infrastructure.adapter.output.persistence.user.adapter;
import com.rabb.stockflow.application.port.out.usuario.persistence.*;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.Cedula;
import com.rabb.stockflow.domain.valueobject.usuario.Email;
import com.rabb.stockflow.infrastructure.adapter.output.persistence.user.mapper.UsuarioPersistenceMapper;
import com.rabb.stockflow.infrastructure.adapter.output.persistence.user.repository.UsuarioJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UsuarioPersistenceAdapter implements
        GuardarUsuarioPort,
        BuscarUsuarioPorIdPort,
        BuscarUsuarioPorCedulaPort,
        BuscarUsuarioPorEmailPort,
        ListarUsuariosPort,
        VerificarCedulaExistentePort,
        VerificarEmailExistentePort {

    private final UsuarioJpaRepository repository;

    @Override
    public UsuarioModel guardar(final UsuarioModel usuario) {
        var entity = UsuarioPersistenceMapper.toEntity(usuario);
        var savedEntity = repository.save(entity);

        return UsuarioPersistenceMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<UsuarioModel> buscarPorId(final UUID id) {
        return repository.findById(id)
                .map(UsuarioPersistenceMapper::toDomain);
    }

    @Override
    public Optional<UsuarioModel> buscarPorCedula(final Cedula cedula) {
        return repository.findByCedula(cedula.value())
                .map(UsuarioPersistenceMapper::toDomain);
    }

    @Override
    public Optional<UsuarioModel> buscarPorEmail(final Email email) {
        return repository.findByEmail(email.value())
                .map(UsuarioPersistenceMapper::toDomain);
    }

    @Override
    public List<UsuarioModel> listarTodos() {
        return repository.findAll()
                .stream()
                .map(UsuarioPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public boolean existePorCedula(final Cedula cedula) {
        return repository.existsByCedula(cedula.value());
    }

    @Override
    public boolean existePorEmail(final Email email) {
        return repository.existsByEmail(email.value());
    }
}
