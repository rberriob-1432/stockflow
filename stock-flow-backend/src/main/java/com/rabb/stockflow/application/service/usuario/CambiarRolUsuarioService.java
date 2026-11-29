package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.actualizar.CambiarRolUsuarioUseCase;
import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.CambiarRolUsuarioCommand;
import com.rabb.stockflow.application.service.mapper.UsuarioApplicationMapper;
import com.rabb.stockflow.domain.event.usuario.UsuarioRolActualizadoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;
import java.time.Instant;

public class CambiarRolUsuarioService
        implements CambiarRolUsuarioUseCase {

    private final BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private final GuardarUsuarioPort guardarUsuarioPort;
    private final PublicarEventoDominioPort publicarEventoDominioPort;

    public CambiarRolUsuarioService(
            BuscarUsuarioPorIdPort buscarUsuarioPorIdPort,
            GuardarUsuarioPort guardarUsuarioPort,
            PublicarEventoDominioPort publicarEventoDominioPort) {

        this.buscarUsuarioPorIdPort = buscarUsuarioPorIdPort;
        this.guardarUsuarioPort = guardarUsuarioPort;
        this.publicarEventoDominioPort = publicarEventoDominioPort;
    }

    @Override
    public void cambiarRol(final CambiarRolUsuarioCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo.");
        }

        final UsuarioModel usuario = buscarUsuarioPorIdPort
                .buscarPorId(UsuarioApplicationMapper
                        .fromCambiarRolCommandToUsuarioId(command))
                .orElseThrow(UsuarioNoEncontradoException
                        ::becauseUsuarioDoesNotExist);

        final var nuevoRol = UsuarioApplicationMapper
                .fromCambiarRolCommandToRolUsuario(command);

        if (usuario.getRol() == nuevoRol) {
            return;
        }

        final UsuarioModel actualizado = UsuarioModel.create(
                usuario.getId(),
                usuario.getCedula(),
                usuario.getNombreCompleto(),
                usuario.getEmail(),
                usuario.getContrasena(),
                usuario.getTelefono(),
                nuevoRol,
                usuario.getEstado(),
                usuario.getCreatedAt(),
                Instant.now());

        final UsuarioModel guardado = guardarUsuarioPort.guardar(actualizado);

        publicarEventoDominioPort.publicar(
                new UsuarioRolActualizadoDomainEvent(guardado));
    }
}