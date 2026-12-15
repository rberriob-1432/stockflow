package com.rabb.stockflow.application.port.in.usuario.actualizar;

import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarTelefonoUsuarioCommand;

public interface ActualizarTelefonoUsuarioUseCase {

    void actualizarTelefono(ActualizarTelefonoUsuarioCommand command);
}