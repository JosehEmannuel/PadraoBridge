package br.com.notificacoes.implementation;

public class SMS implements Canal {
    public void enviarMensagem(String mensagem) {
        System.out.println("SMS: " + mensagem);
    }
}
