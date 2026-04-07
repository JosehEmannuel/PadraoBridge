package br.com.notificacoes.implementation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class CanalTest {

    @Test
    void deveEnviarMensagemSMS() {
        Canal canal = new SMS();

        assertDoesNotThrow(() -> canal.enviarMensagem("Teste"));
    }
}
