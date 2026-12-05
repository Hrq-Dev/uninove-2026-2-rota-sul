package br.uni9.rotasul.pedido.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import br.uni9.rotasul.pedido.domain.CalculadoraDeFrete;
import br.uni9.rotasul.pedido.domain.FreteRotaPropria;
import br.uni9.rotasul.pedido.domain.FreteTransportadoraParceira;
import br.uni9.rotasul.pedido.domain.Pedido;

@Service
public class CalculoDeFreteService {

    private final CalculadoraDeFrete rotaPropria;
    private final CalculadoraDeFrete transportadoraParceira;

    public CalculoDeFreteService(FreteRotaPropria rotaPropria, FreteTransportadoraParceira transportadoraParceira) {
        this.rotaPropria = rotaPropria;
        this.transportadoraParceira = transportadoraParceira;
    }

    public BigDecimal calcular(Pedido pedido) {
        if ("ULTIMA_MILHA".equals(pedido.getRegiao())) {
            return transportadoraParceira.calcular(pedido);
        }
        return rotaPropria.calcular(pedido);
    }
}