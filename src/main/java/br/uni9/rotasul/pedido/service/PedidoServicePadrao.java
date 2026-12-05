package br.uni9.rotasul.pedido.service;

import java.util.List;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import br.uni9.rotasul.pedido.domain.Pedido;
import br.uni9.rotasul.pedido.repository.PedidoRepository;

@Service
@Profile({"padrao", "dev", "prod"})
public class PedidoServicePadrao implements PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoServicePadrao(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public Pedido registrar(Pedido pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().isBlank()) {
            throw new IllegalArgumentException("Pedido sem cliente informado é recusado.");
        }
        return pedidoRepository.salvar(pedido);
    }

    @Override
    public List<Pedido> listar() {
        return pedidoRepository.listarTodos();
    }
}