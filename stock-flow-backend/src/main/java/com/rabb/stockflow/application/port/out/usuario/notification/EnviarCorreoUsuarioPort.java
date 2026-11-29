package com.rabb.stockflow.application.port.out.usuario.notification;

public interface EnviarCorreoUsuarioPort {

    void enviar(String destinatario, String asunto, String contenido);
}