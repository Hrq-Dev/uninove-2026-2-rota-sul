package br.uni9.rotasul.rastreamento.service;

import br.uni9.rotasul.rastreamento.domain.Ocorrencia;

public interface NotificadorDeOcorrencia {

    void notificar(Ocorrencia ocorrencia);
}