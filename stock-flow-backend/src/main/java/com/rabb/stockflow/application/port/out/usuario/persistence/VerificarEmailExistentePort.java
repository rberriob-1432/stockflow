package com.rabb.stockflow.application.port.out.usuario.persistence;

import com.rabb.stockflow.domain.valueobject.usuario.Email;

public interface VerificarEmailExistentePort {

    boolean existePorEmail(Email email);
}