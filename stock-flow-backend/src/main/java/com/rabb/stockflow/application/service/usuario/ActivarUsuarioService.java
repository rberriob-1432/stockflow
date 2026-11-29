package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.estado.ActivarUsuarioUseCase;
import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActivarUsuarioCommand;
import com.rabb.stockflow.application.service.mapper.UsuarioApplicationMapper;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.event.usuario.UsuarioActivadoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;
import java.time.Instant;

public class ActivarUsuarioService implements ActivarUsuarioUseCase {

    private final BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private final GuardarUsuarioPort guardarUsuarioPort;
    private final PublicarEventoDominioPort publicarEventoDominioPort;

    public ActivarUsuarioService(
            BuscarUsuarioPorIdPort buscarUsuarioPorIdPort,
            GuardarUsuarioPort guardarUsuarioPort,
            PublicarEventoDominioPort publicarEventoDominioPort) {

        this.buscarUsuarioPorIdPort = buscarUsuarioPorIdPort;
        this.guardarUsuarioPort = guardarUsuarioPort;
        this.publicarEventoDominioPort = publicarEventoDominioPort;
    }

    @Override
    public void activar(final ActivarUsuarioCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo.");
        }

        final UsuarioModel usuario = buscarUsuarioPorIdPort
                .buscarPorId(UsuarioApplicationMapper
                        .fromActivarCommandToUsuarioId(command))
                .orElseThrow(UsuarioNoEncontradoException
                        ::becauseUsuarioDoesNotExist);

        if (usuario.getEstado() == EstadoUsuario.ACTIVO) {
            return;
        }

        if (usuario.getEstado() != EstadoUsuario.PENDIENTE
                && usuario.getEstado() != EstadoUsuario.INACTIVO) {
            throw new IllegalStateException(
                    "El estado actual del usuario no permite su activación.");
        }

        final UsuarioModel actualizado = UsuarioModel.create(
                usuario.getId(),
                usuario.getCedula(),
                usuario.getNombreCompleto(),
                usuario.getEmail(),
                usuario.getContrasena(),
                usuario.getTelefono(),
                usuario.getRol(),
                EstadoUsuario.ACTIVO,
                usuario.getCreatedAt(),
                Instant.now());

        final UsuarioModel guardado = guardarUsuarioPort.guardar(actualizado);

        publicarEventoDominioPort.publicar(
                new UsuarioActivadoDomainEvent(guardado));
    }
}