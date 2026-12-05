package br.uni9.rotasul.pedido.domain;

import java.math.BigDecimal;

public class FreteRotaPropria implements CalculadoraDeFrete {

    @Override
    public BigDecimal calcular(Pedido pedido) {
        return new BigDecimal("15.00");
    }
}