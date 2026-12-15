package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.consultar.ConsultarUsuarioUseCase;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.domain.model.UsuarioModel;
import java.util.Optional;
import java.util.UUID;

public class ConsultarUsuarioService
        implements ConsultarUsuarioUseCase {

    private final BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;

    public ConsultarUsuarioService(
            BuscarUsuarioPorIdPort buscarUsuarioPorIdPort) {
        this.buscarUsuarioPorIdPort = buscarUsuarioPorIdPort;
    }

    @Override
    public Optional<UsuarioModel> consultarPorId(final UUID usuarioId) {

        if (usuarioId == null) {
            throw new IllegalArgumentException(
                    "El identificador no puede ser nulo.");
        }

        return buscarUsuarioPorIdPort.buscarPorId(usuarioId);
    }
}