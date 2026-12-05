package br.uni9.rotasul.pedido.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import br.uni9.rotasul.pedido.domain.FreteRotaPropria;
import br.uni9.rotasul.pedido.domain.FreteTransportadoraParceira;
import br.uni9.rotasul.pedido.domain.Pedido;

class CalculoDeFreteServiceTest {

    private final CalculoDeFreteService service =
            new CalculoDeFreteService(new FreteRotaPropria(), new FreteTransportadoraParceira());

    @Test
    void calculaTarifaFixaParaPedidoDaRotaPrincipal() {
        Pedido pedido = new Pedido("Lojista Centro", "3 volumes", "PRINCIPAL");
        assertEquals(new BigDecimal("15.00"), service.calcular(pedido));
    }

    @Test
    void calculaTarifaComAdicionalParaPedidoDaUltimaMilha() {
        Pedido pedido = new Pedido("Lojista Bairro", "1 volume", "ULTIMA_MILHA");
        assertEquals(new BigDecimal("19.50"), service.calcular(pedido));
    }
}