
package com.rabb.stockflow.domain.event.usuario;

import com.rabb.stockflow.domain.event.DomainEvent;
import com.rabb.stockflow.domain.model.UsuarioModel;
import java.util.HashMap;
import java.util.Map;
import lombok.Getter;

@Getter
public final class UsuarioRolActualizadoDomainEvent extends DomainEvent {

    private static final String EVENT_NAME = "usuario.rol.actualizado";

    private final UsuarioModel usuario;

    public UsuarioRolActualizadoDomainEvent(final UsuarioModel usuario) {
        super(EVENT_NAME);
        this.usuario = usuario;
    }

    @Override
    public Map<String, String> payload() {
        final Map<String, String> payload = new HashMap<>();

        payload.put("id", usuario.getId().toString());
        payload.put("rol", usuario.getRol().name());
        payload.put("updatedAt", usuario.getUpdatedAt().toString());

        return Map.copyOf(payload);
    }
}
