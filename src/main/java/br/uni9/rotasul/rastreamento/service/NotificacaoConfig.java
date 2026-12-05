package br.uni9.rotasul.rastreamento.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class NotificacaoConfig {

    private static final Logger log = LoggerFactory.getLogger(NotificacaoConfig.class);

    @Bean
    @Profile("dev")
    public NotificadorDeOcorrencia notificadorDeOcorrenciaDev() {
        return new NotificadorDeOcorrenciaConsole();
    }

    @Bean
    @Profile("prod")
    public NotificadorDeOcorrencia notificadorDeOcorrenciaProd(
            @Value("${rotasul.webhook.parceiro-notificacao}") String urlWebhook) {
        return new NotificadorDeOcorrenciaWebhookSimulado(urlWebhook);
    }

    @Bean
    @Profile({"dev", "prod"})
    public CommandLineRunner logarNotificadorAtivo(NotificadorDeOcorrencia notificador) {
        return args -> log.info("Notificador ativo: {}", notificador.getClass().getSimpleName());
    }
}