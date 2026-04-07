package br.com.notificacoes.implementation;

public class Push implements Canal {
    public void enviarMensagem(String mensagem) {
        System.out.println("PUSH: " + mensagem);
    }
}
