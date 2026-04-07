package br.com.notificacoes.implementation;

public class Email implements Canal {
    public void enviarMensagem(String mensagem) {
        System.out.println("EMAIL: " + mensagem);
    }
}
