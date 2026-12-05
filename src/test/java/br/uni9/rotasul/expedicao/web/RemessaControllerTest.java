package br.uni9.rotasul.expedicao.web;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import br.uni9.rotasul.expedicao.domain.Remessa;
import br.uni9.rotasul.expedicao.service.RemessaService;

@WebMvcTest(RemessaController.class)
class RemessaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RemessaService remessaService;

    @MockBean
    private br.uni9.rotasul.parceiro.client.ParceiroClient parceiroClient;

    @Test
    void respondeEmJsonQuandoOAcceptPedeJson() throws Exception {
        verificar(MediaType.APPLICATION_JSON);
    }

    @Test
    void respondeEmXmlQuandoOAcceptPedeXml() throws Exception {
        verificar(MediaType.APPLICATION_XML);
    }

    private void verificar(MediaType tipo) throws Exception {
        when(remessaService.buscarPorId(1L))
                .thenReturn(new Remessa(1L, "RS-0001", LocalDate.of(2026, 8, 20), "EM_TRANSITO"));

        mockMvc.perform(get("/remessas/1").accept(tipo))
                .andExpect(status().isOk())
                .andExpect(content().contentType(tipo));
    }
}