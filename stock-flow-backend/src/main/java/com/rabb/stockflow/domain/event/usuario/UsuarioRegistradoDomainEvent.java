
package com.rabb.stockflow.domain.event.usuario;

import com.rabb.stockflow.domain.event.DomainEvent;
import com.rabb.stockflow.domain.model.UsuarioModel;

import java.util.Map;
import lombok.Getter;

@Getter
public final class UsuarioRegistradoDomainEvent extends DomainEvent {

    private static final String EVENT_NAME = "usuario.registrado";

    private final UsuarioModel usuario;

    public UsuarioRegistradoDomainEvent(final UsuarioModel usuario) {
        super(EVENT_NAME);
        this.usuario = usuario;
    }

    @Override
    public Map<String, String> payload() {
        return Map.of(
                "id", usuario.getId().toString(),
                "cedula", usuario.getCedula().value(),
                "nombreCompleto", usuario.getNombreCompleto().value(),
                "email", usuario.getEmail().value(),
                "rol", usuario.getRol().name(),
                "estado", usuario.getEstado().name(),
                "createdAt", usuario.getCreatedAt().toString()
        );
    }
}
