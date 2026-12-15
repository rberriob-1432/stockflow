package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.registrar.RegistrarUsuarioUseCase;
import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.VerificarCedulaExistentePort;
import com.rabb.stockflow.application.port.out.usuario.persistence.VerificarEmailExistentePort;
import com.rabb.stockflow.application.service.dto.command.usuario.RegistrarUsuarioCommand;
import com.rabb.stockflow.application.service.mapper.UsuarioApplicationMapper;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.event.usuario.UsuarioRegistradoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.CedulaDuplicadaException;
import com.rabb.stockflow.domain.exception.usuario.EmailDuplicadoException;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.Cedula;
import com.rabb.stockflow.domain.valueobject.usuario.Email;

import java.time.Instant;
import java.util.UUID;

public class RegistrarUsuarioService implements RegistrarUsuarioUseCase {

    private final GuardarUsuarioPort guardarUsuarioPort;
    private final VerificarEmailExistentePort verificarEmailExistentePort;
    private final VerificarCedulaExistentePort verificarCedulaExistentePort;
    private final PublicarEventoDominioPort publicarEventoDominioPort;

    public RegistrarUsuarioService(
            final GuardarUsuarioPort guardarUsuarioPort,
            final VerificarEmailExistentePort verificarEmailExistentePort,
            final VerificarCedulaExistentePort verificarCedulaExistentePort,
            final PublicarEventoDominioPort publicarEventoDominioPort) {

        this.guardarUsuarioPort = guardarUsuarioPort;
        this.verificarEmailExistentePort = verificarEmailExistentePort;
        this.verificarCedulaExistentePort = verificarCedulaExistentePort;
        this.publicarEventoDominioPort = publicarEventoDominioPort;
    }

    @Override
    public UUID registrar(final RegistrarUsuarioCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo.");
        }

        final Cedula cedula = new Cedula(command.cedula());
        final Email email = new Email(command.email());

        if (verificarCedulaExistentePort.existePorCedula(cedula)) {
            throw CedulaDuplicadaException.becauseCedulaAlreadyExists();
        }

        if (verificarEmailExistentePort.existePorEmail(email)) {
            throw EmailDuplicadoException.becauseEmailAlreadyExists();
        }

        final UUID usuarioId = UUID.randomUUID();
        final Instant createdAt = Instant.now();

        final UsuarioModel usuario = UsuarioApplicationMapper
                .fromRegistrarCommandToModel(
                        command,
                        usuarioId,
                        EstadoUsuario.PENDIENTE,
                        createdAt
                );

        final UsuarioModel usuarioGuardado = guardarUsuarioPort.guardar(usuario);

        publicarEventoDominioPort.publicar(
                new UsuarioRegistradoDomainEvent(usuarioGuardado)
        );

        return usuarioGuardado.getId();
    }
}