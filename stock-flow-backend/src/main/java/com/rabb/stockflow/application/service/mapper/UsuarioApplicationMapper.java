
package com.rabb.stockflow.application.service.mapper;

import com.rabb.stockflow.application.service.dto.command.usuario.*;
import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.*;
import java.time.Instant;
import java.util.UUID;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UsuarioApplicationMapper {

    // REGISTRO

    public UsuarioModel fromRegistrarCommandToModel(
            final RegistrarUsuarioCommand command,
            final UUID usuarioId,
            final EstadoUsuario estado,
            final Instant createdAt) {

        return UsuarioModel.create(
                usuarioId,
                new Cedula(command.cedula()),
                new NombreCompleto(command.nombreCompleto()),
                new Email(command.email()),
                Contrasena.fromPlainText(command.contrasena()),
                new Telefono(command.telefono()),
                RolUsuario.fromString(command.rol()),
                estado,
                createdAt,
                createdAt
        );
    }

    // ACTUALIZACIONES

    public NombreCompleto fromActualizarNombreCommandToNombreCompleto(
            final ActualizarNombreUsuarioCommand command) {

        return new NombreCompleto(command.nombreCompleto());
    }

    public Email fromActualizarEmailCommandToEmail(
            final ActualizarEmailUsuarioCommand command) {

        return new Email(command.nuevoEmail());
    }

    public Telefono fromActualizarTelefonoCommandToTelefono(
            final ActualizarTelefonoUsuarioCommand command) {

        return new Telefono(command.nuevoTelefono());
    }

    public Contrasena fromActualizarContrasenaCommandToContrasena(
            final ActualizarContrasenaUsuarioCommand command) {

        return Contrasena.fromPlainText(command.nuevaContrasena());
    }

    public RolUsuario fromCambiarRolCommandToRolUsuario(
            final CambiarRolUsuarioCommand command) {

        return RolUsuario.fromString(command.nuevoRol());
    }

    // IDENTIFICADORES

    public UUID fromActivarCommandToUsuarioId(
            final ActivarUsuarioCommand command) {

        return command.usuarioId();
    }

    public UUID fromBloquearCommandToUsuarioId(
            final BloquearUsuarioCommand command) {

        return command.usuarioId();
    }

    public UUID fromDesactivarCommandToUsuarioId(
            final DesactivarUsuarioCommand command) {

        return command.usuarioId();
    }

    public UUID fromActualizarNombreCommandToUsuarioId(
            final ActualizarNombreUsuarioCommand command) {

        return command.usuarioId();
    }

    public UUID fromActualizarEmailCommandToUsuarioId(
            final ActualizarEmailUsuarioCommand command) {

        return command.usuarioId();
    }

    public UUID fromActualizarTelefonoCommandToUsuarioId(
            final ActualizarTelefonoUsuarioCommand command) {

        return command.usuarioId();
    }

    public UUID fromActualizarContrasenaCommandToUsuarioId(
            final ActualizarContrasenaUsuarioCommand command) {

        return command.usuarioId();
    }

    public UUID fromCambiarRolCommandToUsuarioId(
            final CambiarRolUsuarioCommand command) {

        return command.usuarioId();
    }
}
