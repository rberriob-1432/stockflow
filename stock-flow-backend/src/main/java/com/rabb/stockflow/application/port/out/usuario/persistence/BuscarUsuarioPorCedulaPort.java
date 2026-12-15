package com.rabb.stockflow.application.port.out.usuario.persistence;

import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.Cedula;
import java.util.Optional;

public interface BuscarUsuarioPorCedulaPort {

    Optional<UsuarioModel> buscarPorCedula(Cedula cedula);
}