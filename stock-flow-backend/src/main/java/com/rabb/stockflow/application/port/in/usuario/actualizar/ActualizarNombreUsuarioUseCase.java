package com.rabb.stockflow.application.port.in.usuario.actualizar;

import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarNombreUsuarioCommand;

public interface ActualizarNombreUsuarioUseCase {

    void actualizarNombre(ActualizarNombreUsuarioCommand command);
}