package br.com.notificacoes.abstraction;

import br.com.notificacoes.implementation.Canal;

public abstract class Notificacao {
    protected Canal canal;

    public Notificacao(Canal canal) {
        this.canal = canal;
    }

    public abstract void enviar(String mensagem);
}
