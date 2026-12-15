package com.rabb.stockflow.application.port.out.usuario.persistence;

import com.rabb.stockflow.domain.model.UsuarioModel;

public interface GuardarUsuarioPort {

    UsuarioModel guardar(UsuarioModel usuario);
}