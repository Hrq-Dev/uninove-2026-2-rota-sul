package br.uni9.rotasul.pedido.service;

import br.uni9.rotasul.pedido.repository.PedidoRepositoryEmMemoria;

class PedidoServicePadraoContratoTest extends PedidoServiceContratoTest {

    @Override
    protected PedidoService criarServico() {
        return new PedidoServicePadrao(new PedidoRepositoryEmMemoria());
    }
}