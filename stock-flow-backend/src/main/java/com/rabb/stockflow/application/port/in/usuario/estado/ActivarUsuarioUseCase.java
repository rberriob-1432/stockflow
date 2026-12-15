package com.rabb.stockflow.application.port.in.usuario.estado;

import com.rabb.stockflow.application.service.dto.command.usuario.ActivarUsuarioCommand;

public interface ActivarUsuarioUseCase {

    void activar(ActivarUsuarioCommand command);
}