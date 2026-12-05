package br.uni9.rotasul.expedicao.domain;

import java.time.LocalDate;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

// Unica excecao no dominio: anotacao de serializacao, para a raiz do XML ser "remessa".
@JacksonXmlRootElement(localName = "remessa")
public class Remessa {

    private Long id;
    private final String codigoRastreio;
    private final LocalDate previsaoEntrega;
    private String situacao;

    public Remessa(Long id, String codigoRastreio, LocalDate previsaoEntrega, String situacao) {
        this.id = id;
        this.codigoRastreio = codigoRastreio;
        this.previsaoEntrega = previsaoEntrega;
        this.situacao = situacao;
    }

    public Long getId() { return id; }
    public String getCodigoRastreio() { return codigoRastreio; }
    public LocalDate getPrevisaoEntrega() { return previsaoEntrega; }
    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }
}