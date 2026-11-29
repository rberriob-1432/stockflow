package com.rabb.stockflow.application.port.out.usuario.event;

import com.rabb.stockflow.domain.event.DomainEvent;

public interface PublicarEventoDominioPort {

    void publicar(DomainEvent evento);
}