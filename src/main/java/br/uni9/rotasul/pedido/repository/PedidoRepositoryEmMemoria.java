package br.uni9.rotasul.pedido.repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import br.uni9.rotasul.pedido.domain.Pedido;

@Repository
public class PedidoRepositoryEmMemoria implements PedidoRepository {

    private final List<Pedido> pedidos = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(0);

    @Override
    public Pedido salvar(Pedido pedido) {
        pedido.setId(contador.incrementAndGet());
        pedidos.add(pedido);
        return pedido;
    }

    @Override
    public List<Pedido> listarTodos() {
        return Collections.unmodifiableList(pedidos);
    }
}