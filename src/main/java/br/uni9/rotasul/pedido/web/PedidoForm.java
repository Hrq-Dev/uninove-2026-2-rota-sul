package br.uni9.rotasul.pedido.web;

import jakarta.validation.constraints.NotBlank;

public class PedidoForm {

    @NotBlank(message = "Cliente e obrigatorio")
    private String cliente;

    private String descricao;

    private String regiao = "PRINCIPAL";

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getRegiao() {
        return regiao;
    }

    public void setRegiao(String regiao) {
        this.regiao = regiao;
    }
}