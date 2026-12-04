package br.uni9.rotasul.pedido.service;

import br.uni9.rotasul.pedido.repository.PedidoRepositoryEmMemoria;

class PedidoServiceComAnaliseDeRiscoContratoTest extends PedidoServiceContratoTest {

    @Override
    protected PedidoService criarServico() {
        return new PedidoServiceComAnaliseDeRisco(new PedidoRepositoryEmMemoria());
    }
}