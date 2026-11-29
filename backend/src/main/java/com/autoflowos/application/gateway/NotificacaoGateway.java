package com.autoflowos.application.gateway;

import com.autoflowos.application.input.notificacao.MensagemNotificacao;

public interface NotificacaoGateway {
    void enviar(MensagemNotificacao mensagem);
}
