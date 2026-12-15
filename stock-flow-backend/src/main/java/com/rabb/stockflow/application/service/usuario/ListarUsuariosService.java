package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.application.port.in.usuario.listar.ListarUsuariosUseCase;
import com.rabb.stockflow.application.port.out.usuario.persistence.ListarUsuariosPort;
import com.rabb.stockflow.domain.model.UsuarioModel;
import java.util.List;

public class ListarUsuariosService
        implements ListarUsuariosUseCase {

    private final ListarUsuariosPort listarUsuariosPort;

    public ListarUsuariosService(
            ListarUsuariosPort listarUsuariosPort) {
        this.listarUsuariosPort = listarUsuariosPort;
    }

    @Override
    public List<UsuarioModel> listarTodos() {
        return List.copyOf(listarUsuariosPort.listarTodos());
    }
}