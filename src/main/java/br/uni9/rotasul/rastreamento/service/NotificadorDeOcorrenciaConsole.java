package br.uni9.rotasul.rastreamento.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.uni9.rotasul.rastreamento.domain.Ocorrencia;

public class NotificadorDeOcorrenciaConsole implements NotificadorDeOcorrencia {

    private static final Logger log = LoggerFactory.getLogger(NotificadorDeOcorrenciaConsole.class);

    @Override
    public void notificar(Ocorrencia ocorrencia) {
        log.info("[DEV] ocorrencia {} do tipo {} registrada",
                ocorrencia.getCodigoRastreio(), ocorrencia.getTipo());
    }
}