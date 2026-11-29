package com.rabb.stockflow.application.port.out.usuario.persistence;

import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.Email;
import java.util.Optional;

public interface BuscarUsuarioPorEmailPort {

    Optional<UsuarioModel> buscarPorEmail(Email email);
}