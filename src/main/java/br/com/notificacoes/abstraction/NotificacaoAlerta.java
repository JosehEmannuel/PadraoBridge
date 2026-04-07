package br.com.notificacoes.abstraction;

import br.com.notificacoes.implementation.Canal;

public class NotificacaoAlerta extends Notificacao {

    public NotificacaoAlerta(Canal canal) {
        super(canal);
    }

    public void enviar(String mensagem) {
        canal.enviarMensagem("[ALERTA] " + mensagem);
    }
}
