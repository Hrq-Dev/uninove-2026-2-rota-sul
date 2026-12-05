package br.uni9.rotasul.rastreamento.domain;

import java.time.LocalDateTime;

public class OcorrenciaExtravio extends Ocorrencia {

    private final String ultimaLocalizacaoConhecida;

    public OcorrenciaExtravio(String codigoRastreio, LocalDateTime registradaEm, String ultimaLocalizacaoConhecida) {
        super(codigoRastreio, registradaEm);
        this.ultimaLocalizacaoConhecida = ultimaLocalizacaoConhecida;
    }

    public String getUltimaLocalizacaoConhecida() { return ultimaLocalizacaoConhecida; }

    @Override
    public String getTipo() { return "EXTRAVIO"; }
}