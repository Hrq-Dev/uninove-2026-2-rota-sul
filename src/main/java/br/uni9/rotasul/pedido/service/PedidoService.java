package br.uni9.rotasul.pedido.service;

import java.util.List;

import br.uni9.rotasul.pedido.domain.Pedido;

public interface PedidoService {

    Pedido registrar(Pedido pedido);

    List<Pedido> listar();
}