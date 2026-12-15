package com.rabb.stockflow.application.port.in.usuario.registrar;

import com.rabb.stockflow.application.service.dto.command.usuario.RegistrarUsuarioCommand;
import java.util.UUID;

public interface RegistrarUsuarioUseCase {

    UUID registrar(RegistrarUsuarioCommand command);
}