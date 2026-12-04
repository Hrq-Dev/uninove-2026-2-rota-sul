package br.uni9.rotasul.pedido.repository;

import java.util.List;

import br.uni9.rotasul.pedido.domain.Pedido;

public interface PedidoRepository {

    Pedido salvar(Pedido pedido);

    List<Pedido> listarTodos();
}