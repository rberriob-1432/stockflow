package com.rabb.stockflow.infrastructure.adapter.input.apirest.mapper.user;
import com.rabb.stockflow.application.service.dto.command.usuario.*;
import com.rabb.stockflow.domain.model.UsuarioModel;
import java.util.List;
import java.util.UUID;
import com.rabb.stockflow.infrastructure.adapter.input.dto.request.user.*;
import com.rabb.stockflow.infrastructure.adapter.input.dto.response.user.UsuarioIdResponse;
import com.rabb.stockflow.infrastructure.adapter.input.dto.response.user.UsuarioResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class UsuarioRestMapper {



    public RegistrarUsuarioCommand toRegistrarCommand(
            final RegistrarUsuarioRequest request) {

        return new RegistrarUsuarioCommand(
                request.cedula(),
                request.nombreCompleto(),
                request.email(),
                request.contrasena(),
                request.telefono(),
                request.rol()
        );
    }



    public ActualizarNombreUsuarioCommand toActualizarNombreCommand(
            final UUID usuarioId,
            final ActualizarNombreUsuarioRequest request) {

        return new ActualizarNombreUsuarioCommand(
                usuarioId,
                request.nombreCompleto()
        );
    }

    public ActualizarEmailUsuarioCommand toActualizarEmailCommand(
            final UUID usuarioId,
            final ActualizarEmailUsuarioRequest request) {

        return new ActualizarEmailUsuarioCommand(
                usuarioId,
                request.nuevoEmail()
        );
    }

    public ActualizarTelefonoUsuarioCommand toActualizarTelefonoCommand(
            final UUID usuarioId,
            final ActualizarTelefonoUsuarioRequest request) {

        return new ActualizarTelefonoUsuarioCommand(
                usuarioId,
                request.nuevoTelefono()
        );
    }

    public ActualizarContrasenaUsuarioCommand toActualizarContrasenaCommand(
            final UUID usuarioId,
            final ActualizarContrasenaUsuarioRequest request) {

        return new ActualizarContrasenaUsuarioCommand(
                usuarioId,
                request.contrasenaActual(),
                request.nuevaContrasena()
        );
    }

    public CambiarRolUsuarioCommand toCambiarRolCommand(
            final UUID usuarioId,
            final CambiarRolUsuarioRequest request) {

        return new CambiarRolUsuarioCommand(
                usuarioId,
                request.nuevoRol()
        );
    }



    public ActivarUsuarioCommand toActivarCommand(
            final UUID usuarioId) {

        return new ActivarUsuarioCommand(usuarioId);
    }

    public DesactivarUsuarioCommand toDesactivarCommand(
            final UUID usuarioId) {

        return new DesactivarUsuarioCommand(usuarioId);
    }

    public BloquearUsuarioCommand toBloquearCommand(
            final UUID usuarioId) {

        return new BloquearUsuarioCommand(usuarioId);
    }

    // RESPUESTAS

    public UsuarioResponse toUsuarioResponse(
            final UsuarioModel usuario) {

        return new UsuarioResponse(
                usuario.getId(),
                usuario.getCedula().value(),
                usuario.getNombreCompleto().value(),
                usuario.getEmail().value(),
                usuario.getTelefono().value(),
                usuario.getRol().name(),
                usuario.getEstado().name(),
                usuario.getCreatedAt(),
                usuario.getUpdatedAt()
        );
    }

    public List<UsuarioResponse> toUsuarioResponseList(
            final List<UsuarioModel> usuarios) {

        return usuarios.stream()
                .map(UsuarioRestMapper::toUsuarioResponse)
                .toList();
    }

    public UsuarioIdResponse toUsuarioIdResponse(
            final UUID usuarioId) {

        return new UsuarioIdResponse(usuarioId);
    }
}
