package br.uni9.rotasul.pedido.service;

import java.util.List;
import java.util.Set;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import br.uni9.rotasul.pedido.domain.Pedido;
import br.uni9.rotasul.pedido.repository.PedidoRepository;

@Service
@Profile("risco")
public class PedidoServiceComAnaliseDeRisco implements PedidoService {

    private static final Set<String> LOJISTAS_BLOQUEADOS = Set.of("LOJISTA-BLOQUEADO");

    private final PedidoRepository pedidoRepository;

    public PedidoServiceComAnaliseDeRisco(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public Pedido registrar(Pedido pedido) {
        if (pedido.getCliente() == null || pedido.getCliente().isBlank()) {
            throw new IllegalArgumentException("Pedido sem cliente informado é recusado.");
        }
        if (LOJISTAS_BLOQUEADOS.contains(pedido.getCliente())) {
            throw new IllegalArgumentException("Pedido de lojista bloqueado por análise de risco é recusado.");
        }
        return pedidoRepository.salvar(pedido);
    }

    @Override
    public List<Pedido> listar() {
        return pedidoRepository.listarTodos();
    }
}