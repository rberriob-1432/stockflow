
package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.actualizar.ActualizarContrasenaUsuarioUseCase;
import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarContrasenaUsuarioCommand;
import com.rabb.stockflow.application.service.mapper.UsuarioApplicationMapper;
import com.rabb.stockflow.domain.event.usuario.UsuarioContrasenaActualizadaDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.CredencialesInvalidasException;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;

import java.time.Instant;

public class ActualizarContrasenaUsuarioService
        implements ActualizarContrasenaUsuarioUseCase {

    private final BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private final GuardarUsuarioPort guardarUsuarioPort;
    private final PublicarEventoDominioPort publicarEventoDominioPort;

    public ActualizarContrasenaUsuarioService(
            BuscarUsuarioPorIdPort buscarUsuarioPorIdPort,
            GuardarUsuarioPort guardarUsuarioPort,
            PublicarEventoDominioPort publicarEventoDominioPort) {

        this.buscarUsuarioPorIdPort = buscarUsuarioPorIdPort;
        this.guardarUsuarioPort = guardarUsuarioPort;
        this.publicarEventoDominioPort = publicarEventoDominioPort;
    }

    @Override
    public void actualizarContrasena(
            final ActualizarContrasenaUsuarioCommand command) {

        if (command == null) {
            throw new IllegalArgumentException(
                    "El comando no puede ser nulo.");
        }

        final UsuarioModel usuario = buscarUsuarioPorIdPort
                .buscarPorId(UsuarioApplicationMapper
                        .fromActualizarContrasenaCommandToUsuarioId(command))
                .orElseThrow(UsuarioNoEncontradoException
                        ::becauseUsuarioDoesNotExist);

        if (!usuario.getContrasena()
                .verifyPlain(command.contrasenaActual())) {
            throw CredencialesInvalidasException
                    .becauseCredentialsAreInvalid();
        }

        final UsuarioModel actualizado = UsuarioModel.create(
                usuario.getId(),
                usuario.getCedula(),
                usuario.getNombreCompleto(),
                usuario.getEmail(),
                UsuarioApplicationMapper
                        .fromActualizarContrasenaCommandToContrasena(command),
                usuario.getTelefono(),
                usuario.getRol(),
                usuario.getEstado(),
                usuario.getCreatedAt(),
                Instant.now());

        final UsuarioModel guardado =
                guardarUsuarioPort.guardar(actualizado);

        publicarEventoDominioPort.publicar(
                new UsuarioContrasenaActualizadaDomainEvent(guardado));
    }
}
