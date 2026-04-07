package br.com.notificacoes.abstraction;

import br.com.notificacoes.implementation.Canal;

public class NotificacaoMarketing extends Notificacao {

    public NotificacaoMarketing(Canal canal) {
        super(canal);
    }

    public void enviar(String mensagem) {
        canal.enviarMensagem("[MARKETING] " + mensagem);
    }
}
