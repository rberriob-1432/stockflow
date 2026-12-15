package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.actualizar.ActualizarTelefonoUsuarioUseCase;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarTelefonoUsuarioCommand;
import com.rabb.stockflow.application.service.mapper.UsuarioApplicationMapper;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;
import java.time.Instant;

public class ActualizarTelefonoUsuarioService
        implements ActualizarTelefonoUsuarioUseCase {

    private final BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private final GuardarUsuarioPort guardarUsuarioPort;

    public ActualizarTelefonoUsuarioService(
            BuscarUsuarioPorIdPort buscarUsuarioPorIdPort,
            GuardarUsuarioPort guardarUsuarioPort) {
        this.buscarUsuarioPorIdPort = buscarUsuarioPorIdPort;
        this.guardarUsuarioPort = guardarUsuarioPort;
    }

    @Override
    public void actualizarTelefono(
            final ActualizarTelefonoUsuarioCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo.");
        }

        final UsuarioModel usuario = buscarUsuarioPorIdPort
                .buscarPorId(UsuarioApplicationMapper
                        .fromActualizarTelefonoCommandToUsuarioId(command))
                .orElseThrow(UsuarioNoEncontradoException
                        ::becauseUsuarioDoesNotExist);

        final UsuarioModel actualizado = UsuarioModel.create(
                usuario.getId(),
                usuario.getCedula(),
                usuario.getNombreCompleto(),
                usuario.getEmail(),
                usuario.getContrasena(),
                UsuarioApplicationMapper
                        .fromActualizarTelefonoCommandToTelefono(command),
                usuario.getRol(),
                usuario.getEstado(),
                usuario.getCreatedAt(),
                Instant.now());

        guardarUsuarioPort.guardar(actualizado);
    }
}