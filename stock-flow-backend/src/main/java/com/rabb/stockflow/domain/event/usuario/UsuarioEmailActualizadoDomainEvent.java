
package com.rabb.stockflow.domain.event.usuario;

import com.rabb.stockflow.domain.event.DomainEvent;
import com.rabb.stockflow.domain.model.UsuarioModel;
import com.rabb.stockflow.domain.valueobject.usuario.Email;

import java.util.Map;
import lombok.Getter;

@Getter
public final class UsuarioEmailActualizadoDomainEvent extends DomainEvent {

    private static final String EVENT_NAME = "usuario.email.actualizado";

    private final UsuarioModel usuario;
    private final Email emailAnterior;

    public UsuarioEmailActualizadoDomainEvent(
            final UsuarioModel usuario,
            final Email emailAnterior
    ) {
        super(EVENT_NAME);
        this.usuario = usuario;
        this.emailAnterior = emailAnterior;
    }

    @Override
    public Map<String, String> payload() {
        return Map.of(
                "id", usuario.getId().toString(),
                "emailAnterior", emailAnterior.value(),
                "emailNuevo", usuario.getEmail().value(),
                "updatedAt", usuario.getUpdatedAt().toString()
        );
    }
}
