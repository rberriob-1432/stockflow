package com.rabb.stockflow.application.port.in.usuario.consultar;

import com.rabb.stockflow.domain.model.UsuarioModel;
import java.util.Optional;
import java.util.UUID;

public interface ConsultarUsuarioUseCase {

    Optional<UsuarioModel> consultarPorId(UUID usuarioId);
}