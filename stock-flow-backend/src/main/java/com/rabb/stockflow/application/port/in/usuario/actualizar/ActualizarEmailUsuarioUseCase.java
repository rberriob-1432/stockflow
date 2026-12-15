package com.rabb.stockflow.application.port.in.usuario.actualizar;

import com.rabb.stockflow.application.service.dto.command.usuario.ActualizarEmailUsuarioCommand;

public interface ActualizarEmailUsuarioUseCase {

    void actualizarEmail(ActualizarEmailUsuarioCommand command);
}