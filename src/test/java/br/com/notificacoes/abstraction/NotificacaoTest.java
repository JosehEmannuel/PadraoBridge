package br.com.notificacoes.abstraction;

import br.com.notificacoes.implementation.Email;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class NotificacaoTest {

    @Test
    void deveEnviarNotificacao() {
        Notificacao notificacao = new NotificacaoAlerta(new Email());

        assertDoesNotThrow(() -> notificacao.enviar("Teste"));
    }
}
