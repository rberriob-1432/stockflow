package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.actualizar.ActualizarNombreUsuarioUseCase;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarNombreUsuarioCommand;
import com.rabb.stockflow.application.service.mapper.UsuarioApplicationMapper;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import java.time.Instant;

public class ActualizarNombreUsuarioService
        implements ActualizarNombreUsuarioUseCase {

    private final BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private final GuardarUsuarioPort guardarUsuarioPort;

    public ActualizarNombreUsuarioService(
            BuscarUsuarioPorIdPort buscarUsuarioPorIdPort,
            GuardarUsuarioPort guardarUsuarioPort) {
        this.buscarUsuarioPorIdPort = buscarUsuarioPorIdPort;
        this.guardarUsuarioPort = guardarUsuarioPort;
    }

    @Override
    public void actualizarNombre(
            final ActualizarNombreUsuarioCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo.");
        }

        final UsuarioModel usuario = buscarUsuarioPorIdPort
                .buscarPorId(UsuarioApplicationMapper
                        .fromActualizarNombreCommandToUsuarioId(command))
                .orElseThrow(UsuarioNoEncontradoException
                        ::becauseUsuarioDoesNotExist);

        final UsuarioModel actualizado = UsuarioModel.create(
                usuario.getId(),
                usuario.getCedula(),
                UsuarioApplicationMapper
                        .fromActualizarNombreCommandToNombreCompleto(command),
                usuario.getEmail(),
                usuario.getContrasena(),
                usuario.getTelefono(),
                usuario.getRol(),
                usuario.getEstado(),
                usuario.getCreatedAt(),
                Instant.now());

        guardarUsuarioPort.guardar(actualizado);
    }
}