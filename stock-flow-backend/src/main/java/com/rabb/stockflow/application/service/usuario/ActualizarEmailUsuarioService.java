package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.actualizar.ActualizarEmailUsuarioUseCase;
import com.rabb.stockflow.application.port.out.usuario.event.PublicarEventoDominioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.BuscarUsuarioPorIdPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.GuardarUsuarioPort;
import com.rabb.stockflow.application.port.out.usuario.persistence.VerificarEmailExistentePort;
import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarEmailUsuarioCommand;
import com.rabb.stockflow.application.service.mapper.UsuarioApplicationMapper;
import com.rabb.stockflow.domain.event.usuario.UsuarioEmailActualizadoDomainEvent;
import com.rabb.stockflow.domain.exception.usuario.EmailDuplicadoException;
import com.rabb.stockflow.domain.exception.usuario.UsuarioNoEncontradoException;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.Email;
import java.time.Instant;

public class ActualizarEmailUsuarioService
        implements ActualizarEmailUsuarioUseCase {

    private final BuscarUsuarioPorIdPort buscarUsuarioPorIdPort;
    private final GuardarUsuarioPort guardarUsuarioPort;
    private final VerificarEmailExistentePort verificarEmailExistentePort;
    private final PublicarEventoDominioPort publicarEventoDominioPort;

    public ActualizarEmailUsuarioService(
            BuscarUsuarioPorIdPort buscarUsuarioPorIdPort,
            GuardarUsuarioPort guardarUsuarioPort,
            VerificarEmailExistentePort verificarEmailExistentePort,
            PublicarEventoDominioPort publicarEventoDominioPort) {

        this.buscarUsuarioPorIdPort = buscarUsuarioPorIdPort;
        this.guardarUsuarioPort = guardarUsuarioPort;
        this.verificarEmailExistentePort = verificarEmailExistentePort;
        this.publicarEventoDominioPort = publicarEventoDominioPort;
    }

    @Override
    public void actualizarEmail(
            final ActualizarEmailUsuarioCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo.");
        }

        final UsuarioModel usuario = buscarUsuarioPorIdPort
                .buscarPorId(UsuarioApplicationMapper
                        .fromActualizarEmailCommandToUsuarioId(command))
                .orElseThrow(UsuarioNoEncontradoException
                        ::becauseUsuarioDoesNotExist);

        final Email nuevoEmail = UsuarioApplicationMapper
                .fromActualizarEmailCommandToEmail(command);

        if (usuario.getEmail().equals(nuevoEmail)) {
            return;
        }

        if (verificarEmailExistentePort.existePorEmail(nuevoEmail)) {
            throw EmailDuplicadoException.becauseEmailAlreadyExists();
        }

        final Email emailAnterior = usuario.getEmail();

        final UsuarioModel actualizado = UsuarioModel.create(
                usuario.getId(),
                usuario.getCedula(),
                usuario.getNombreCompleto(),
                nuevoEmail,
                usuario.getContrasena(),
                usuario.getTelefono(),
                usuario.getRol(),
                usuario.getEstado(),
                usuario.getCreatedAt(),
                Instant.now());

        final UsuarioModel guardado = guardarUsuarioPort.guardar(actualizado);

        publicarEventoDominioPort.publicar(
                new UsuarioEmailActualizadoDomainEvent(
                        guardado, emailAnterior));
    }
}