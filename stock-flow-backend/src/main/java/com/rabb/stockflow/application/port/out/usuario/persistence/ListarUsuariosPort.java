package com.rabb.stockflow.application.port.out.usuario.persistence;

import com.rabb.stockflow.domain.model.UsuarioModel;
import java.util.List;

public interface ListarUsuariosPort {

    List<UsuarioModel> listarTodos();
}