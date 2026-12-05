package br.uni9.rotasul.pedido.web;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import br.uni9.rotasul.pedido.domain.Pedido;
import br.uni9.rotasul.pedido.service.CalculoDeFreteService;
import br.uni9.rotasul.pedido.service.PedidoService;

@WebMvcTest(PedidoFormController.class)
class PedidoFormControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PedidoService pedidoService;

    @MockBean
    private CalculoDeFreteService calculoDeFreteService;

    @Test
    void semClienteDevolveOMesmoFormularioComErroSemRegistrar() throws Exception {
        mockMvc.perform(post("/pedidos/novo")
                        .param("descricao", "Sofa de dois lugares")
                        .param("regiao", "PRINCIPAL"))
                .andExpect(status().isOk())
                .andExpect(view().name("pedidos/formulario"));

        verify(pedidoService, never()).registrar(any());
    }

    @Test
    void comClientePreenchidoRegistraEDevolveAConfirmacao() throws Exception {
        Pedido registrado = new Pedido("Loja Boa Vista", "Sofa de dois lugares", "PRINCIPAL");
        when(pedidoService.registrar(any())).thenReturn(registrado);
        when(calculoDeFreteService.calcular(any())).thenReturn(new BigDecimal("15.00"));

        mockMvc.perform(post("/pedidos/novo")
                        .param("cliente", "Loja Boa Vista")
                        .param("descricao", "Sofa de dois lugares")
                        .param("regiao", "PRINCIPAL"))
                .andExpect(status().isOk())
                .andExpect(view().name("pedidos/confirmacao"));

        verify(pedidoService, times(1)).registrar(any());
    }
}