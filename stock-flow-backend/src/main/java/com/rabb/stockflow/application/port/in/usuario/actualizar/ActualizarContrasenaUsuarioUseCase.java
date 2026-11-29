package com.rabb.stockflow.application.port.in.usuario.actualizar;

import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarContrasenaUsuarioCommand;

public interface ActualizarContrasenaUsuarioUseCase {

    void actualizarContrasena(ActualizarContrasenaUsuarioCommand command);
}