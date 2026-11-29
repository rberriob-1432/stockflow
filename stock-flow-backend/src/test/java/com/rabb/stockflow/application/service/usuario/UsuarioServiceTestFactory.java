package com.rabb.stockflow.application.service.usuario;

import com.rabb.stockflow.domain.enums.usuario.EstadoUsuario;
import com.rabb.stockflow.domain.enums.usuario.RolUsuario;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.Cedula;
import com.rabb.stockflow.domain.valueobject.usuario.Contrasena;
import com.rabb.stockflow.domain.valueobject.usuario.Email;
import com.rabb.stockflow.domain.valueobject.usuario.NombreCompleto;
import com.rabb.stockflow.domain.valueobject.usuario.Telefono;

import java.time.Instant;
import java.util.UUID;

final class UsuarioServiceTestFactory {

    private UsuarioServiceTestFactory() {
    }

    static UsuarioModel crearUsuario() {
        final Instant ahora = Instant.now();

        return UsuarioModel.create(
                UUID.randomUUID(),
                new Cedula("1234567890"),
                new NombreCompleto("Juan Perez"),
                new Email("juan@example.com"),
                Contrasena.fromHash("$2a$12$hashDePrueba"),
                new Telefono("+573001234567"),
                RolUsuario.EMPLOYEE,
                EstadoUsuario.ACTIVO,
                ahora,
                ahora);
    }

    static UsuarioModel crearUsuario(
            final EstadoUsuario estado,
            final RolUsuario rol) {

        final UsuarioModel usuario = crearUsuario();

        return UsuarioModel.create(
                usuario.getId(),
                usuario.getCedula(),
                usuario.getNombreCompleto(),
                usuario.getEmail(),
                usuario.getContrasena(),
                usuario.getTelefono(),
                rol,
                estado,
                usuario.getCreatedAt(),
                usuario.getUpdatedAt());
    }

    static UsuarioModel crearUsuarioConContrasena(
            final Contrasena contrasena) {

        final UsuarioModel usuario = crearUsuario();

        return UsuarioModel.create(
                usuario.getId(),
                usuario.getCedula(),
                usuario.getNombreCompleto(),
                usuario.getEmail(),
                contrasena,
                usuario.getTelefono(),
                usuario.getRol(),
                usuario.getEstado(),
                usuario.getCreatedAt(),
                usuario.getUpdatedAt());
    }
}