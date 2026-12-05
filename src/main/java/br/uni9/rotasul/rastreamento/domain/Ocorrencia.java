package br.uni9.rotasul.rastreamento.domain;

import java.time.LocalDateTime;

public abstract class Ocorrencia {

    private final String codigoRastreio;
    private final LocalDateTime registradaEm;

    protected Ocorrencia(String codigoRastreio, LocalDateTime registradaEm) {
        this.codigoRastreio = codigoRastreio;
        this.registradaEm = registradaEm;
    }

    public String getCodigoRastreio() { return codigoRastreio; }
    public LocalDateTime getRegistradaEm() { return registradaEm; }
    public abstract String getTipo();
}