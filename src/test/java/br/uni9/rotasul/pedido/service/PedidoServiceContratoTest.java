package br.uni9.rotasul.pedido.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

import br.uni9.rotasul.pedido.domain.Pedido;

abstract class PedidoServiceContratoTest {

    protected abstract PedidoService criarServico();

    @Test
    void registraPedidoValidoEApareceNaListagem() {
        PedidoService pedidoService = criarServico();
        Pedido pedido = new Pedido("Lojista Ana", "Duas caixas de peças automotivas", "PRINCIPAL");

        pedidoService.registrar(pedido);

        assertThat(pedidoService.listar())
                .hasSize(1)
                .first()
                .satisfies(registrado -> {
                    assertThat(registrado.getId()).isNotNull();
                    assertThat(registrado.getCliente()).isEqualTo("Lojista Ana");
                });
    }

    @Test
    void recusaPedidoSemClienteInformado() {
        PedidoService pedidoService = criarServico();
        Pedido pedido = new Pedido("", "Pedido sem cliente", "PRINCIPAL");

        assertThatThrownBy(() -> pedidoService.registrar(pedido))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Pedido sem cliente informado é recusado.");

        assertThat(pedidoService.listar()).isEmpty();
    }
}