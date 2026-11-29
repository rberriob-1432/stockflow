
package com.rabb.stockflow.domain.event.usuario;

import com.rabb.stockflow.domain.event.DomainEvent;
import com.rabb.stockflow.domain.model.UsuarioModel;

import java.util.Map;
import lombok.Getter;

@Getter
public final class UsuarioDesactivadoDomainEvent extends DomainEvent {

    private static final String EVENT_NAME = "usuario.desactivado";

    private final UsuarioModel usuario;

    public UsuarioDesactivadoDomainEvent(final UsuarioModel usuario) {
        super(EVENT_NAME);
        this.usuario = usuario;
    }

    @Override
    public Map<String, String> payload() {
        return Map.of(
                "id", usuario.getId().toString(),
                "email", usuario.getEmail().value(),
                "estado", usuario.getEstado().name(),
                "updatedAt", usuario.getUpdatedAt().toString()
        );
    }
}
