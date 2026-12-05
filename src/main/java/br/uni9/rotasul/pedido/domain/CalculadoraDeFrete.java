package br.uni9.rotasul.pedido.domain;

import java.math.BigDecimal;

public interface CalculadoraDeFrete {
    BigDecimal calcular(Pedido pedido);
}