package br.uni9.rotasul.rastreamento.domain;

import java.time.LocalDateTime;

public class ExtravioOcorrenciaCreator extends OcorrenciaCreator {

    private final String ultimaLocalizacaoConhecida;

    public ExtravioOcorrenciaCreator(String ultimaLocalizacaoConhecida) {
        this.ultimaLocalizacaoConhecida = ultimaLocalizacaoConhecida;
    }

    @Override
    protected Ocorrencia criarOcorrencia(String codigoRastreio, LocalDateTime registradaEm) {
        return new OcorrenciaExtravio(codigoRastreio, registradaEm, ultimaLocalizacaoConhecida);
    }
}