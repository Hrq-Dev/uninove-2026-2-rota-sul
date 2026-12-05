package br.uni9.rotasul.pedido.service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.uni9.rotasul.pedido.domain.FreteRotaPropria;
import br.uni9.rotasul.pedido.domain.FreteTransportadoraParceira;

@Configuration
public class CalculoDeFreteConfig {

    @Bean
    public FreteRotaPropria freteRotaPropria() {
        return new FreteRotaPropria();
    }

    @Bean
    public FreteTransportadoraParceira freteTransportadoraParceira() {
        return new FreteTransportadoraParceira();
    }
}