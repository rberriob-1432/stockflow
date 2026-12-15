package com.rabb.stockflow.application.port.out.usuario.persistence;

import com.rabb.stockflow.domain.valueobject.usuario.Cedula;

public interface VerificarCedulaExistentePort {

    boolean existePorCedula(Cedula cedula);
}