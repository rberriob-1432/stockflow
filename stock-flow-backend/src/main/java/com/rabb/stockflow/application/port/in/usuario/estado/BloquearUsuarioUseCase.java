package com.rabb.stockflow.application.port.in.usuario.estado;

import com.rabb.stockflow.application.service.dto.command.usuario.BloquearUsuarioCommand;

public interface BloquearUsuarioUseCase {

    void bloquear(BloquearUsuarioCommand command);
}