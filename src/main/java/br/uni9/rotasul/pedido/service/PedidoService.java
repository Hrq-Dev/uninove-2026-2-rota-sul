package br.uni9.rotasul.pedido.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.uni9.rotasul.pedido.domain.Pedido;
import br.uni9.rotasul.pedido.repository.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public Pedido registrar(Pedido pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().isBlank()) {
            throw new IllegalArgumentException("Pedido sem cliente informado é recusado.");
        }
        return pedidoRepository.salvar(pedido);
    }

    public List<Pedido> listar() {
        return pedidoRepository.listarTodos();
    }
}