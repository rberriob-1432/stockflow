package com.rabb.stockflow.application.port.out.usuario.security;

import com.rabb.stockflow.domain.valueobject.usuario.Contrasena;

public interface CodificarContrasenaPort {

    Contrasena codificar(Contrasena contrasena);
}