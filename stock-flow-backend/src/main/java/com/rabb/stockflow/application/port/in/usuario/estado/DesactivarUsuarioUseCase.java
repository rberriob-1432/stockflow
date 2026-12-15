package com.rabb.stockflow.application.port.in.usuario.estado;

import com.rabb.stockflow.application.service.dto.command.usuario.DesactivarUsuarioCommand;

public interface DesactivarUsuarioUseCase {

    void desactivar(DesactivarUsuarioCommand command);
}