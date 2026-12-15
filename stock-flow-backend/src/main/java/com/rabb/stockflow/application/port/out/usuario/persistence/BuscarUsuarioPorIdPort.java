package com.rabb.stockflow.application.port.out.usuario.persistence;

import com.rabb.stockflow.domain.model.UsuarioModel;
import java.util.Optional;
import java.util.UUID;

public interface BuscarUsuarioPorIdPort {

    Optional<UsuarioModel> buscarPorId(UUID id);
}