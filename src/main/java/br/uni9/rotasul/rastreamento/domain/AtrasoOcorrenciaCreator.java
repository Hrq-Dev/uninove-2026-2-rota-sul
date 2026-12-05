package br.uni9.rotasul.rastreamento.domain;

import java.time.LocalDateTime;

public class AtrasoOcorrenciaCreator extends OcorrenciaCreator {

    private final int horasDeAtraso;

    public AtrasoOcorrenciaCreator(int horasDeAtraso) {
        this.horasDeAtraso = horasDeAtraso;
    }

    @Override
    protected Ocorrencia criarOcorrencia(String codigoRastreio, LocalDateTime registradaEm) {
        return new OcorrenciaAtraso(codigoRastreio, registradaEm, horasDeAtraso);
    }
}