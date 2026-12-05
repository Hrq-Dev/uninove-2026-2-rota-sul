package br.uni9.rotasul.pedido.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FreteTransportadoraParceira implements CalculadoraDeFrete {

    @Override
    public BigDecimal calcular(Pedido pedido) {
        return new BigDecimal("15.00").multiply(new BigDecimal("1.30")).setScale(2, RoundingMode.HALF_UP);
    }
}