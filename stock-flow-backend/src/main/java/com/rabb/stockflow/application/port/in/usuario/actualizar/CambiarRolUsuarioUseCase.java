package com.rabb.stockflow.application.port.in.usuario.actualizar;

import com.rabb.stockflow.application.service.dto.command.usuario.CambiarRolUsuarioCommand;

public interface CambiarRolUsuarioUseCase {

    void cambiarRol(CambiarRolUsuarioCommand command);
}