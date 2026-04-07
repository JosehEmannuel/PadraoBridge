package br.com.notificacoes;

import br.com.notificacoes.abstraction.*;
import br.com.notificacoes.implementation.*;

public class Main {
    public static void main(String[] args) {
        Canal email = new Email();
        Notificacao alerta = new NotificacaoAlerta(email);
        alerta.enviar("Sistema fora do ar!");

        Canal sms = new SMS();
        Notificacao marketing = new NotificacaoMarketing(sms);
        marketing.enviar("Promoção disponível!");
    }
}
