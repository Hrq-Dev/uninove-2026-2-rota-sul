package br.uni9.rotasul.rastreamento.domain;

import java.time.LocalDateTime;

public abstract class OcorrenciaCreator {

    public final Ocorrencia registrar(String codigoRastreio) {
        if (codigoRastreio == null || codigoRastreio.isBlank()) {
            throw new IllegalArgumentException("codigo de rastreio e obrigatorio");
        }
        return criarOcorrencia(codigoRastreio, LocalDateTime.now());
    }

    protected abstract Ocorrencia criarOcorrencia(String codigoRastreio, LocalDateTime registradaEm);
}