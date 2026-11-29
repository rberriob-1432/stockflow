package com.rabb.stockflow.application.port.out.usuario.security;

import com.rabb.stockflow.domain.valueobject.usuario.Contrasena;

public interface VerificarContrasenaPort {

    boolean verificar(Contrasena contrasena, String hash);
}