package com.rabb.stockflow.application.port.in.usuario.listar;

import com.rabb.stockflow.domain.model.UsuarioModel;
import java.util.List;

public interface ListarUsuariosUseCase {

    List<UsuarioModel> listarTodos();
}