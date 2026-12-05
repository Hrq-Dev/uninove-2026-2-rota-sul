package br.uni9.rotasul.pedido.domain;

public class Pedido {

    private Long id;
    private final String cliente;
    private final String descricao;
    private final String regiao;
    private String situacao;

    public Pedido(String cliente, String descricao, String regiao) {
        this.cliente = cliente;
        this.descricao = descricao;
        this.regiao = regiao;
        this.situacao = "RECEBIDO";
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCliente() { return cliente; }
    public String getDescricao() { return descricao; }
    public String getRegiao() { return regiao; }
    public String getSituacao() { return situacao; }
    public void setSituacao(String situacao) { this.situacao = situacao; }
}