package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.estado.DesactivarUsuarioUseCase;
import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.service.dto.command.usuario.DesactivarUsuarioCommand;
import com.rabb.stockflow.application.service.mapper.UsuarioApplicationMapper;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.event.usuario.UsuarioDesactivadoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;
import java.time.Instant;

public class DesactivarUsuarioService implements DesactivarUsuarioUseCase {

    private final BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private final GuardarUsuarioPort guardarUsuarioPort;
    private final PublicarEventoDominioPort publicarEventoDominioPort;

    public DesactivarUsuarioService(
            BuscarUsuarioPorIdPort buscarUsuarioPorIdPort,
            GuardarUsuarioPort guardarUsuarioPort,
            PublicarEventoDominioPort publicarEventoDominioPort) {

        this.buscarUsuarioPorIdPort = buscarUsuarioPorIdPort;
        this.guardarUsuarioPort = guardarUsuarioPort;
        this.publicarEventoDominioPort = publicarEventoDominioPort;
    }

    @Override
    public void desactivar(final DesactivarUsuarioCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo.");
        }

        final UsuarioModel usuario = buscarUsuarioPorIdPort
                .buscarPorId(UsuarioApplicationMapper
                        .fromDesactivarCommandToUsuarioId(command))
                .orElseThrow(UsuarioNoEncontradoException
                        ::becauseUsuarioDoesNotExist);

        if (usuario.getEstado() == EstadoUsuario.INACTIVO) {
            return;
        }

        if (usuario.getEstado() != EstadoUsuario.ACTIVO) {
            throw new IllegalStateException(
                    "Solo se pueden desactivar usuarios activos.");
        }

        final UsuarioModel actualizado = UsuarioModel.create(
                usuario.getId(),
                usuario.getCedula(),
                usuario.getNombreCompleto(),
                usuario.getEmail(),
                usuario.getContrasena(),
                usuario.getTelefono(),
                usuario.getRol(),
                EstadoUsuario.INACTIVO,
                usuario.getCreatedAt(),
                Instant.now());

        final UsuarioModel guardado = guardarUsuarioPort.guardar(actualizado);

        publicarEventoDominioPort.publicar(
                new UsuarioDesactivadoDomainEvent(guardado));
    }
}